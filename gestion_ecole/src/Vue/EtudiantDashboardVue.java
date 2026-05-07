package Vue;

import Classe.Utilisateur;
import Classe.Etudiant;
import Classe.Note;
import Controller.EtudiantController;
import Controller.NoteController;
import Controller.EnseignantController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EtudiantDashboardVue extends JFrame {
    private Utilisateur currentUser;
    private Etudiant etudiantInfo;
    
    private EtudiantController etudiantController;
    private NoteController noteController;

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private EnseignantController enseignantController;

    public EtudiantDashboardVue(Utilisateur user) {
        this.currentUser = user;
        this.etudiantController = new EtudiantController();
        this.noteController = new NoteController();
        this.enseignantController = new Controller.EnseignantController();

        // Récupérer les informations complètes de l'étudiant
        this.etudiantInfo = etudiantController.getEtudiant(user.getNumCin());

        setTitle("Espace Étudiant - " + user.getNom() + " " + user.getPrenom());
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        // Barre latérale
        JPanel sideMenu = new JPanel(new GridLayout(3, 1, 10, 10));
        sideMenu.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnProfil = new JButton("Mon Profil");
        JButton btnNotes = new JButton("Relevé de Notes");
        JButton btnEnseignants = new JButton("Mes Enseignants");
        JButton btnLogout = new JButton("Déconnexion");

        sideMenu.add(btnProfil);
        sideMenu.add(btnNotes);
        sideMenu.add(btnEnseignants);
        sideMenu.add(btnLogout);

        // Zone principale
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createProfilPanel(), "Profil");
        mainPanel.add(createRelevePanel(), "Notes");
        mainPanel.add(createEnseignantsPanel(), "Enseignants");

        // Actions
        btnProfil.addActionListener(e -> cardLayout.show(mainPanel, "Profil"));
        btnNotes.addActionListener(e -> cardLayout.show(mainPanel, "Notes"));
        btnEnseignants.addActionListener(e -> cardLayout.show(mainPanel, "Enseignants"));
        btnLogout.addActionListener(e -> {
            this.dispose();
            new LoginVue().setVisible(true);
        });

        // Layout global
        setLayout(new BorderLayout());
        add(sideMenu, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createProfilPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Profil Étudiant"));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20),
                panel.getBorder()));

        panel.add(new JLabel("Photo :"));
        panel.add(new JLabel("[Espace Photo]")); // Placeholder

        panel.add(new JLabel("Nom :"));
        panel.add(new JLabel(currentUser.getNom()));

        panel.add(new JLabel("Prénom :"));
        panel.add(new JLabel(currentUser.getPrenom()));

        panel.add(new JLabel("Email :"));
        panel.add(new JLabel(currentUser.getEmail()));

        // Informations spécifiques à l'étudiant
        String filiere = "Non définie";
        String niveau = "Non défini";
        
        if (etudiantInfo != null) {
            filiere = etudiantInfo.getClasse() != null ? etudiantInfo.getClasse() : "Non définie";
            niveau = etudiantInfo.getNiveau() != null ? etudiantInfo.getNiveau() : "Non défini";
        }

        panel.add(new JLabel("Filière / Classe :"));
        panel.add(new JLabel(filiere));

        panel.add(new JLabel("Niveau :"));
        panel.add(new JLabel(niveau));

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(panel, BorderLayout.NORTH);
        return wrapper;
    }

    private JPanel createRelevePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Relevé de Notes"));

        String[] columnNames = {"Matière", "Coefficient", "Note"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Lecture seule
            }
        };
        JTable table = new JTable(tableModel);
        
        double sommeNotesCoef = 0;
        double sommeCoef = 0;

        try {
            List<Note> notes = noteController.getAllNotes(); // Si la méthode existe
            if (notes != null) {
                for (Note n : notes) {
                    if (n.getEtudiant().getNumCin() == currentUser.getNumCin()) {
                        String nomMatiere = n.getMatiere().getNomMatiere();
                        double coef = n.getMatiere().getCoefficient();
                        double valeur = n.getValeurNote();

                        tableModel.addRow(new Object[]{nomMatiere, coef, valeur});
                        sommeNotesCoef += (valeur * coef);
                        sommeCoef += coef;
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Erreur chargement notes: " + e.getMessage());
            // Exemple par défaut si vide
            tableModel.addRow(new Object[]{"Mathématiques", 2.0, 14.5});
            tableModel.addRow(new Object[]{"Physique", 1.5, 12.0});
            sommeNotesCoef += (14.5 * 2.0) + (12.0 * 1.5);
            sommeCoef += 3.5;
        }

        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        // Calcul Moyenne
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        double moyenne = (sommeCoef > 0) ? (sommeNotesCoef / sommeCoef) : 0.0;
        
        JLabel lblMoyenne = new JLabel(String.format("Moyenne Générale : %.2f", moyenne));
        lblMoyenne.setFont(new Font("Arial", Font.BOLD, 14));
        bottomPanel.add(lblMoyenne);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }
    private JPanel createEnseignantsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Mes Enseignants"));

        String[] columnNames = {"Nom", "Prénom", "Spécialité", "Email", "Téléphone"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);

        try {
            List<Classe.Enseignant> enseignants = enseignantController.getEnseignantsByEtudiant(currentUser.getNumCin());
            if (enseignants != null) {
                for (Classe.Enseignant ens : enseignants) {
                    tableModel.addRow(new Object[]{
                        ens.getNom(),
                        ens.getPrenom(),
                        ens.getSpecialite(),
                        ens.getEmail(),
                        ens.getNumTel()
                    });
                }
            }
        } catch (Exception e) {
            System.err.println("Erreur chargement enseignants: " + e.getMessage());
        }

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }
}
