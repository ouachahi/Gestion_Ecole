package Vue;

import Classe.Utilisateur;
import Controller.EtudiantController;
import Controller.EnseignantController;
import Controller.MatiereController;
import Controller.UtilisateurController;
import Classe.Etudiant;
import Classe.Enseignant;
import Classe.Matiere;
import Classe.Note;
import Controller.NoteController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class AdminDashboardVue extends JFrame {
    private Utilisateur currentUser;
    private JPanel mainPanel;
    private CardLayout cardLayout;

    private UtilisateurController utilisateurController;
    private EtudiantController etudiantController;
    private EnseignantController enseignantController;
    private MatiereController matiereController;
    private NoteController noteController;
    
    private JTable etudiantsTable;
    private DefaultTableModel etudiantsModel;
    private JTable enseignantsTable;
    private DefaultTableModel enseignantsModel;
    private JTable matieresTable;
    private DefaultTableModel matieresModel;
    
    private JLabel lblEtudiantsCount;
    private JLabel lblEnseignantsCount;
    private JLabel lblMatieresCount;

    public AdminDashboardVue(Utilisateur user) {
        this.currentUser = user;
        this.utilisateurController = new UtilisateurController();
        this.etudiantController = new EtudiantController();
        this.enseignantController = new EnseignantController();
        this.matiereController = new MatiereController();
        this.noteController = new NoteController();

        setTitle("Tableau de bord - Administrateur");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        
        // Charger les données au démarrage
        refreshEtudiantsTable();
        refreshEnseignantsTable();
        refreshMatieresTable();
    }

    private void initUI() {
        // Barre de navigation (Menu latéral)
        JPanel sideMenu = new JPanel();
        sideMenu.setLayout(new GridLayout(7, 1, 10, 10));
        sideMenu.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnDashboard = new JButton("Tableau de bord");
        JButton btnEtudiants = new JButton("Gestion Étudiants");
        JButton btnEnseignants = new JButton("Gestion Enseignants");
        JButton btnMatieres = new JButton("Gestion Matières");
        JButton btnInscriptions = new JButton("Inscriptions");
        JButton btnProfile = new JButton("Mon Profil");
        JButton btnLogout = new JButton("Déconnexion");

        sideMenu.add(btnDashboard);
        sideMenu.add(btnEtudiants);
        sideMenu.add(btnEnseignants);
        sideMenu.add(btnMatieres);
        sideMenu.add(btnInscriptions);
        sideMenu.add(btnProfile);
        sideMenu.add(btnLogout);

        // Zone principale avec CardLayout
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createDashboardPanel(), "Dashboard");
        mainPanel.add(createEtudiantsPanel(), "Etudiants");
        mainPanel.add(createEnseignantsPanel(), "Enseignants");
        mainPanel.add(createMatieresPanel(), "Matieres");
        mainPanel.add(createInscriptionsPanel(), "Inscriptions");
        mainPanel.add(createProfilePanel(), "Profile");

        // Actions des boutons
        btnDashboard.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));
        btnEtudiants.addActionListener(e -> {
            refreshEtudiantsTable();
            cardLayout.show(mainPanel, "Etudiants");
        });
        btnEnseignants.addActionListener(e -> {
            refreshEnseignantsTable();
            cardLayout.show(mainPanel, "Enseignants");
        });
        btnMatieres.addActionListener(e -> {
            refreshMatieresTable();
            cardLayout.show(mainPanel, "Matieres");
        });
        btnInscriptions.addActionListener(e -> cardLayout.show(mainPanel, "Inscriptions"));
        btnProfile.addActionListener(e -> cardLayout.show(mainPanel, "Profile"));
        btnLogout.addActionListener(e -> {
            this.dispose();
            new LoginVue().setVisible(true);
        });

        // Assemblage
        setLayout(new BorderLayout());
        add(sideMenu, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Statistiques Globales"));

        lblEtudiantsCount = new JLabel("Nombre total d'étudiants : -", SwingConstants.CENTER);
        lblEnseignantsCount = new JLabel("Nombre total d'enseignants : -", SwingConstants.CENTER);
        lblMatieresCount = new JLabel("Nombre total de cours (matières) : -", SwingConstants.CENTER);

        panel.add(lblEtudiantsCount);
        panel.add(lblEnseignantsCount);
        panel.add(lblMatieresCount);

        return panel;
    }

    private void refreshDashboardStats() {
        int nbEtudiants = 0;
        int nbEnseignants = 0;
        int nbMatieres = 0;

        try {
            List<Etudiant> etudiants = etudiantController.getAllEtudiants();
            nbEtudiants = etudiants != null ? etudiants.size() : 0;
            
            List<Enseignant> enseignants = enseignantController.getAllEnseignants();
            nbEnseignants = enseignants != null ? enseignants.size() : 0;
            
            List<Matiere> matieres = matiereController.getAllMatieres();
            nbMatieres = matieres != null ? matieres.size() : 0;
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération des stats: " + e.getMessage());
        }

        if (lblEtudiantsCount != null) lblEtudiantsCount.setText("Nombre total d'étudiants : " + nbEtudiants);
        if (lblEnseignantsCount != null) lblEnseignantsCount.setText("Nombre total d'enseignants : " + nbEnseignants);
        if (lblMatieresCount != null) lblMatieresCount.setText("Nombre total de cours (matières) : " + nbMatieres);
    }

    private JPanel createEtudiantsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Gestion des Étudiants"));

        // Barre de recherche et Rafraîchissement
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtSearch = new JTextField(20);
        JButton btnRefresh = new JButton("Actualiser");
        topPanel.add(new JLabel("Rechercher (Nom/Prénom) : "));
        topPanel.add(txtSearch);
        topPanel.add(btnRefresh);
        panel.add(topPanel, BorderLayout.NORTH);

        String[] columnNames = {"Inscription", "CIN", "Nom", "Prénom", "Niveau", "Classe", "Département"};
        etudiantsModel = new DefaultTableModel(columnNames, 0);
        etudiantsTable = new JTable(etudiantsModel);
        panel.add(new JScrollPane(etudiantsTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Ajouter");
        JButton btnEdit = new JButton("Modifier");
        JButton btnDelete = new JButton("Supprimer");
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> showEtudiantDialog(null));
        btnEdit.addActionListener(e -> {
            int selectedRow = etudiantsTable.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) etudiantsModel.getValueAt(selectedRow, 0);
                Etudiant etudiant = etudiantController.getEtudiant(id);
                showEtudiantDialog(etudiant);
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner un étudiant.");
            }
        });
        btnDelete.addActionListener(e -> {
            int selectedRow = etudiantsTable.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) etudiantsModel.getValueAt(selectedRow, 0);
                Etudiant etudiant = etudiantController.getEtudiant(id);
                if (JOptionPane.showConfirmDialog(this, "Supprimer cet étudiant ?", "Confirmation", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    etudiantController.deleteEtudiant(etudiant);
                    refreshEtudiantsTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner un étudiant.");
            }
        });

        btnRefresh.addActionListener(e -> refreshEtudiantsTable());
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                String query = txtSearch.getText().toLowerCase();
                filterEtudiantsTable(query);
            }
        });

        return panel;
    }

    private void filterEtudiantsTable(String query) {
        etudiantsModel.setRowCount(0);
        List<Etudiant> etudiants = etudiantController.getAllEtudiants();
        if (etudiants != null) {
            for (Etudiant e : etudiants) {
                if (e.getNom().toLowerCase().contains(query) || e.getPrenom().toLowerCase().contains(query)) {
                    Object[] row = {e.getNumInsc(), e.getNumCin(), e.getNom(), e.getPrenom(), e.getNiveau(), e.getClasse(), e.getDepartement()};
                    etudiantsModel.addRow(row);
                }
            }
        }
    }

    private void refreshEtudiantsTable() {
        etudiantsModel.setRowCount(0);
        List<Etudiant> etudiants = etudiantController.getAllEtudiants();
        if (etudiants != null) {
            for (Etudiant e : etudiants) {
                Object[] row = {e.getNumInsc(), e.getNumCin(), e.getNom(), e.getPrenom(), e.getNiveau(), e.getClasse(), e.getDepartement()};
                etudiantsModel.addRow(row);
            }
        }
        refreshDashboardStats();
    }

    private void showEtudiantDialog(Etudiant etudiant) {
        JDialog dialog = new JDialog(this, etudiant == null ? "Ajouter Étudiant" : "Modifier Étudiant", true);
        dialog.setLayout(new GridLayout(11, 2, 5, 5));
        dialog.setSize(400, 500);

        JTextField txtCin = new JTextField(etudiant == null ? "" : String.valueOf(etudiant.getNumCin()));
        JTextField txtNom = new JTextField(etudiant == null ? "" : etudiant.getNom());
        JTextField txtPrenom = new JTextField(etudiant == null ? "" : etudiant.getPrenom());
        JTextField txtEmail = new JTextField(etudiant == null ? "" : etudiant.getEmail());
        JTextField txtTel = new JTextField(etudiant == null ? "" : String.valueOf(etudiant.getNumTel()));
        JPasswordField txtPass = new JPasswordField(etudiant == null ? "" : etudiant.getMdpSaisi());
        JTextField txtInsc = new JTextField(etudiant == null ? "" : String.valueOf(etudiant.getNumInsc()));
        JTextField txtNiveau = new JTextField(etudiant == null ? "" : etudiant.getNiveau());
        JTextField txtClasse = new JTextField(etudiant == null ? "" : etudiant.getClasse());
        JTextField txtDep = new JTextField(etudiant == null ? "" : etudiant.getDepartement());

        dialog.add(new JLabel("CIN:")); dialog.add(txtCin);
        dialog.add(new JLabel("Nom:")); dialog.add(txtNom);
        dialog.add(new JLabel("Prénom:")); dialog.add(txtPrenom);
        dialog.add(new JLabel("Email:")); dialog.add(txtEmail);
        dialog.add(new JLabel("Téléphone:")); dialog.add(txtTel);
        dialog.add(new JLabel("Mot de passe:")); dialog.add(txtPass);
        dialog.add(new JLabel("Num Inscription:")); dialog.add(txtInsc);
        dialog.add(new JLabel("Niveau:")); dialog.add(txtNiveau);
        dialog.add(new JLabel("Classe:")); dialog.add(txtClasse);
        dialog.add(new JLabel("Département:")); dialog.add(txtDep);

        JButton btnSave = new JButton("Enregistrer");
        btnSave.addActionListener(e -> {
            try {
                int cin = Integer.parseInt(txtCin.getText());
                String nom = txtNom.getText();
                String prenom = txtPrenom.getText();
                String email = txtEmail.getText();
                int tel = Integer.parseInt(txtTel.getText());
                String pass = new String(txtPass.getPassword());
                int insc = Integer.parseInt(txtInsc.getText());
                String niveau = txtNiveau.getText();
                String classe = txtClasse.getText();
                String dep = txtDep.getText();

                Etudiant newEtudiant = new Etudiant(cin, nom, prenom, "etudiant", email, tel, pass, insc, niveau, classe, dep);
                if (etudiant == null) {
                    etudiantController.insertEtudiant(newEtudiant);
                } else {
                    etudiantController.updateEtudiant(newEtudiant);
                }
                dialog.dispose();
                refreshEtudiantsTable();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Erreur: " + ex.getMessage());
            }
        });
        dialog.add(new JLabel(""));
        dialog.add(btnSave);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private JPanel createEnseignantsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Gestion des Enseignants"));

        // Barre de recherche et Rafraîchissement
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtSearch = new JTextField(20);
        JButton btnRefresh = new JButton("Actualiser");
        topPanel.add(new JLabel("Rechercher (Nom) : "));
        topPanel.add(txtSearch);
        topPanel.add(btnRefresh);
        panel.add(topPanel, BorderLayout.NORTH);

        String[] columnNames = {"ID", "CIN", "Nom", "Prénom", "Spécialité"};
        enseignantsModel = new DefaultTableModel(columnNames, 0);
        enseignantsTable = new JTable(enseignantsModel);
        panel.add(new JScrollPane(enseignantsTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Ajouter");
        JButton btnEdit = new JButton("Modifier");
        JButton btnDelete = new JButton("Supprimer");
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> showEnseignantDialog(null));
        btnEdit.addActionListener(e -> {
            int selectedRow = enseignantsTable.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) enseignantsModel.getValueAt(selectedRow, 0);
                Enseignant enseignant = enseignantController.getEnseignant(id);
                showEnseignantDialog(enseignant);
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner un enseignant.");
            }
        });
        btnDelete.addActionListener(e -> {
            int selectedRow = enseignantsTable.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) enseignantsModel.getValueAt(selectedRow, 0);
                Enseignant enseignant = enseignantController.getEnseignant(id);
                if (JOptionPane.showConfirmDialog(this, "Supprimer cet enseignant ?", "Confirmation", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    enseignantController.deleteEnseignant(enseignant);
                    refreshEnseignantsTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner un enseignant.");
            }
        });

        btnRefresh.addActionListener(e -> refreshEnseignantsTable());
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                String query = txtSearch.getText().toLowerCase();
                filterEnseignantsTable(query);
            }
        });

        return panel;
    }

    private void filterEnseignantsTable(String query) {
        enseignantsModel.setRowCount(0);
        List<Enseignant> enseignants = enseignantController.getAllEnseignants();
        if (enseignants != null) {
            for (Enseignant e : enseignants) {
                if (e.getNom().toLowerCase().contains(query) || e.getPrenom().toLowerCase().contains(query)) {
                    Object[] row = {e.getIdEns(), e.getNumCin(), e.getNom(), e.getPrenom(), e.getSpecialite()};
                    enseignantsModel.addRow(row);
                }
            }
        }
    }

    private void refreshEnseignantsTable() {
        enseignantsModel.setRowCount(0);
        List<Enseignant> enseignants = enseignantController.getAllEnseignants();
        if (enseignants != null) {
            for (Enseignant e : enseignants) {
                Object[] row = {e.getIdEns(), e.getNumCin(), e.getNom(), e.getPrenom(), e.getSpecialite()};
                enseignantsModel.addRow(row);
            }
        }
        refreshDashboardStats();
    }

    private void showEnseignantDialog(Enseignant enseignant) {
        JDialog dialog = new JDialog(this, enseignant == null ? "Ajouter Enseignant" : "Modifier Enseignant", true);
        dialog.setLayout(new GridLayout(10, 2, 5, 5));
        dialog.setSize(400, 450);

        JTextField txtCin = new JTextField(enseignant == null ? "" : String.valueOf(enseignant.getNumCin()));
        JTextField txtNom = new JTextField(enseignant == null ? "" : enseignant.getNom());
        JTextField txtPrenom = new JTextField(enseignant == null ? "" : enseignant.getPrenom());
        JTextField txtEmail = new JTextField(enseignant == null ? "" : enseignant.getEmail());
        JTextField txtTel = new JTextField(enseignant == null ? "" : String.valueOf(enseignant.getNumTel()));
        JPasswordField txtPass = new JPasswordField(enseignant == null ? "" : enseignant.getMdpSaisi());
        JTextField txtIdEns = new JTextField(enseignant == null ? "" : String.valueOf(enseignant.getIdEns()));
        JTextField txtSpec = new JTextField(enseignant == null ? "" : enseignant.getSpecialite());

        dialog.add(new JLabel("CIN:")); dialog.add(txtCin);
        dialog.add(new JLabel("Nom:")); dialog.add(txtNom);
        dialog.add(new JLabel("Prénom:")); dialog.add(txtPrenom);
        dialog.add(new JLabel("Email:")); dialog.add(txtEmail);
        dialog.add(new JLabel("Téléphone:")); dialog.add(txtTel);
        dialog.add(new JLabel("Mot de passe:")); dialog.add(txtPass);
        dialog.add(new JLabel("ID Enseignant:")); dialog.add(txtIdEns);
        dialog.add(new JLabel("Spécialité:")); dialog.add(txtSpec);

        JButton btnSave = new JButton("Enregistrer");
        btnSave.addActionListener(e -> {
            try {
                int cin = Integer.parseInt(txtCin.getText());
                String nom = txtNom.getText();
                String prenom = txtPrenom.getText();
                String email = txtEmail.getText();
                int tel = Integer.parseInt(txtTel.getText());
                String pass = new String(txtPass.getPassword());
                int idEns = Integer.parseInt(txtIdEns.getText());
                String spec = txtSpec.getText();

                Enseignant newEns = new Enseignant(cin, nom, prenom, "enseignant", email, tel, pass, idEns, spec);
                if (enseignant == null) {
                    enseignantController.insertEnseignant(newEns);
                } else {
                    enseignantController.updateEnseignant(newEns);
                }
                dialog.dispose();
                refreshEnseignantsTable();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Erreur: " + ex.getMessage());
            }
        });
        dialog.add(new JLabel(""));
        dialog.add(btnSave);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private JPanel createMatieresPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Gestion des Matières"));

        // Barre de recherche et Rafraîchissement
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtSearch = new JTextField(20);
        JButton btnRefresh = new JButton("Actualiser");
        topPanel.add(new JLabel("Rechercher (Matière) : "));
        topPanel.add(txtSearch);
        topPanel.add(btnRefresh);
        panel.add(topPanel, BorderLayout.NORTH);

        String[] columnNames = {"Code", "Nom", "Coefficient", "ID Enseignant"};
        matieresModel = new DefaultTableModel(columnNames, 0);
        matieresTable = new JTable(matieresModel);
        panel.add(new JScrollPane(matieresTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Ajouter");
        JButton btnEdit = new JButton("Modifier");
        JButton btnDelete = new JButton("Supprimer");
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> showMatiereDialog(null));
        btnEdit.addActionListener(e -> {
            int selectedRow = matieresTable.getSelectedRow();
            if (selectedRow >= 0) {
                int code = (int) matieresModel.getValueAt(selectedRow, 0);
                Matiere matiere = matiereController.getMatiere(code);
                showMatiereDialog(matiere);
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner une matière.");
            }
        });
        btnDelete.addActionListener(e -> {
            int selectedRow = matieresTable.getSelectedRow();
            if (selectedRow >= 0) {
                int code = (int) matieresModel.getValueAt(selectedRow, 0);
                Matiere matiere = matiereController.getMatiere(code);
                if (JOptionPane.showConfirmDialog(this, "Supprimer cette matière ?", "Confirmation", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    matiereController.deleteMatiere(matiere);
                    refreshMatieresTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner une matière.");
            }
        });

        btnRefresh.addActionListener(e -> refreshMatieresTable());
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                String query = txtSearch.getText().toLowerCase();
                filterMatieresTable(query);
            }
        });

        return panel;
    }

    private void filterMatieresTable(String query) {
        matieresModel.setRowCount(0);
        List<Matiere> matieres = matiereController.getAllMatieres();
        if (matieres != null) {
            for (Matiere m : matieres) {
                if (m.getNomMatiere().toLowerCase().contains(query)) {
                    Object[] row = {m.getCodeMatiere(), m.getNomMatiere(), m.getCoefficient(), m.getIdEns()};
                    matieresModel.addRow(row);
                }
            }
        }
    }

    private void refreshMatieresTable() {
        matieresModel.setRowCount(0);
        List<Matiere> matieres = matiereController.getAllMatieres();
        if (matieres != null) {
            for (Matiere m : matieres) {
                Object[] row = {m.getCodeMatiere(), m.getNomMatiere(), m.getCoefficient(), m.getIdEns()};
                matieresModel.addRow(row);
            }
        }
        refreshDashboardStats();
    }

    private void showMatiereDialog(Matiere matiere) {
        JDialog dialog = new JDialog(this, matiere == null ? "Ajouter Matière" : "Modifier Matière", true);
        dialog.setLayout(new GridLayout(5, 2, 5, 5));
        dialog.setSize(300, 250);

        JTextField txtCode = new JTextField(matiere == null ? "" : String.valueOf(matiere.getCodeMatiere()));
        JTextField txtNom = new JTextField(matiere == null ? "" : matiere.getNomMatiere());
        JTextField txtCoeff = new JTextField(matiere == null ? "" : String.valueOf(matiere.getCoefficient()));
        JTextField txtIdEns = new JTextField(matiere == null ? "" : String.valueOf(matiere.getIdEns()));

        dialog.add(new JLabel("Code:")); dialog.add(txtCode);
        dialog.add(new JLabel("Nom:")); dialog.add(txtNom);
        dialog.add(new JLabel("Coefficient:")); dialog.add(txtCoeff);
        dialog.add(new JLabel("ID Enseignant:")); dialog.add(txtIdEns);

        JButton btnSave = new JButton("Enregistrer");
        btnSave.addActionListener(e -> {
            try {
                int code = Integer.parseInt(txtCode.getText());
                String nom = txtNom.getText();
                double coeff = Double.parseDouble(txtCoeff.getText());
                int idEns = Integer.parseInt(txtIdEns.getText());

                Matiere newMatiere = new Matiere(code, nom, coeff, idEns);
                if (matiere == null) {
                    matiereController.insertMatiere(newMatiere);
                } else {
                    matiereController.updateMatiere(newMatiere);
                }
                dialog.dispose();
                refreshMatieresTable();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Erreur: " + ex.getMessage());
            }
        });
        dialog.add(new JLabel(""));
        dialog.add(btnSave);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private JPanel createProfilePanel() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Mon Profil"));

        panel.add(new JLabel("CIN:"));
        panel.add(new JLabel(String.valueOf(currentUser.getNumCin())));
        panel.add(new JLabel("Nom:"));
        panel.add(new JLabel(currentUser.getNom()));
        panel.add(new JLabel("Prénom:"));
        panel.add(new JLabel(currentUser.getPrenom()));
        panel.add(new JLabel("Rôle:"));
        panel.add(new JLabel(currentUser.getRole()));
        panel.add(new JLabel("Email:"));
        panel.add(new JLabel(currentUser.getEmail()));
        panel.add(new JLabel("Téléphone:"));
        panel.add(new JLabel(String.valueOf(currentUser.getNumTel())));

        return panel;
    }
    private JPanel createInscriptionsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Gestion des Inscriptions (Affectation aux matières)"));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JComboBox<Etudiant> comboEtudiants = new JComboBox<>();
        List<Etudiant> etudiants = etudiantController.getAllEtudiants();
        if (etudiants != null) {
            for (Etudiant e : etudiants) comboEtudiants.addItem(e);
        }

        JComboBox<Matiere> comboMatieres = new JComboBox<>();
        List<Matiere> matieres = matiereController.getAllMatieres();
        if (matieres != null) {
            for (Matiere m : matieres) comboMatieres.addItem(m);
        }

        formPanel.add(new JLabel("Étudiant :"));
        formPanel.add(comboEtudiants);
        formPanel.add(new JLabel("Matière :"));
        formPanel.add(comboMatieres);

        JButton btnInscrire = new JButton("Inscrire l'étudiant à cette matière");
        formPanel.add(new JLabel(""));
        formPanel.add(btnInscrire);

        btnInscrire.addActionListener(e -> {
            Etudiant selectedEtudiant = (Etudiant) comboEtudiants.getSelectedItem();
            Matiere selectedMatiere = (Matiere) comboMatieres.getSelectedItem();
            if (selectedEtudiant != null && selectedMatiere != null) {
                Note newNote = new Note(selectedEtudiant, selectedMatiere, 0.0);
                int res = noteController.insertNote(newNote);
                if (res > 0) {
                    JOptionPane.showMessageDialog(this, "Inscription réussie !");
                } else {
                    JOptionPane.showMessageDialog(this, "L'étudiant est peut-être déjà inscrit à cette matière.");
                }
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        
        // Liste des inscriptions actuelles
        String[] columns = {"Étudiant", "Matière", "Note actuelle"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnRefresh = new JButton("Actualiser la liste");
        btnRefresh.addActionListener(ev -> {
            model.setRowCount(0);
            List<Note> notes = noteController.getAllNotes();
            if (notes != null) {
                for (Note n : notes) {
                    model.addRow(new Object[]{
                        n.getEtudiant().getNom() + " " + n.getEtudiant().getPrenom(),
                        n.getMatiere().getNomMatiere(),
                        n.getValeurNote()
                    });
                }
            }
        });
        panel.add(btnRefresh, BorderLayout.SOUTH);

        return panel;
    }
}
