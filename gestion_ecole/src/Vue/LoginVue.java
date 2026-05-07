package Vue;

import Controller.UtilisateurController;
import Classe.Utilisateur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class LoginVue extends JFrame {
    private JTextField identifiantField;
    private JPasswordField mdpField;
    private JLabel errorLabel;
    private JButton loginButton;

    private UtilisateurController utilisateurController;

    public LoginVue() {
        utilisateurController = new UtilisateurController();

        setTitle("Connexion");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel idPanel = new JPanel(new BorderLayout());
        idPanel.add(new JLabel("Identifiant (CIN) : "), BorderLayout.WEST);
        identifiantField = new JTextField();
        idPanel.add(identifiantField, BorderLayout.CENTER);

        JPanel mdpPanel = new JPanel(new BorderLayout());
        mdpPanel.add(new JLabel("Mot de passe : "), BorderLayout.WEST);
        mdpField = new JPasswordField();
        mdpPanel.add(mdpField, BorderLayout.CENTER);

        loginButton = new JButton("Se connecter");
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                verifierConnexion();
            }
        });

        errorLabel = new JLabel("Identifiants incorrects", SwingConstants.CENTER);
        errorLabel.setForeground(Color.RED);
        errorLabel.setVisible(false);

        panel.add(idPanel);
        panel.add(mdpPanel);
        panel.add(loginButton);
        panel.add(errorLabel);

        add(panel);
    }

    private void verifierConnexion() {
        String identifiantStr = identifiantField.getText().trim();
        String mdpStr = new String(mdpField.getPassword());

        if (identifiantStr.isEmpty() || mdpStr.isEmpty()) {
            errorLabel.setText("Veuillez remplir tous les champs");
            errorLabel.setVisible(true);
            return;
        }

        try {
            int cin = Integer.parseInt(identifiantStr);
            List<Utilisateur> utilisateurs = utilisateurController.getAllUtilisateurs();
            boolean found = false;

            for (Utilisateur u : utilisateurs) {
                if (u.connecter(cin, mdpStr)) {
                    found = true;
                    // Connexion réussie
                    this.dispose(); // Fermer la fenêtre de login
                    ouvrirDashboard(u);
                    break;
                }
            }

            if (!found) {
                errorLabel.setText("Identifiants incorrects");
                errorLabel.setVisible(true);
            }

        } catch (NumberFormatException ex) {
            errorLabel.setText("L'identifiant doit être un nombre (CIN)");
            errorLabel.setVisible(true);
        }
    }

    private void ouvrirDashboard(Utilisateur utilisateur) {
        String role = utilisateur.getRole();
        if (role == null)
            role = "";

        if (role.equalsIgnoreCase("admin") || role.equalsIgnoreCase("administrateur")) {
            new AdminDashboardVue(utilisateur).setVisible(true);
        } else if (role.equalsIgnoreCase("enseignant")) {
            new EnseignantDashboardVue(utilisateur).setVisible(true);
        } else if (role.equalsIgnoreCase("etudiant")) {
            new EtudiantDashboardVue(utilisateur).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Rôle non reconnu: " + role);
            new LoginVue().setVisible(true);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginVue().setVisible(true);
        });
    }
}
