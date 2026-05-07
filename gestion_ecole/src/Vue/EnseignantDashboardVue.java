package Vue;

import Classe.Utilisateur;
import Classe.Enseignant;
import Classe.Matiere;
import Classe.Etudiant;
import Classe.Note;
import Controller.MatiereController;
import Controller.EtudiantController;
import Controller.NoteController;
import Controller.EnseignantController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EnseignantDashboardVue extends JFrame {
    private Utilisateur currentUser;
    private MatiereController matiereController;
    private EtudiantController etudiantController;
    private NoteController noteController;
    private Enseignant enseignantInfo;

    private CardLayout cardLayout;
    private JPanel mainPanel;

    public EnseignantDashboardVue(Utilisateur user) {
        this.currentUser = user;
        this.matiereController = new MatiereController();
        this.etudiantController = new EtudiantController();
        this.noteController = new NoteController();
        
        EnseignantController ec = new EnseignantController();
        this.enseignantInfo = ec.getEnseignantByCin(user.getNumCin());

        setTitle("Espace Enseignant - " + user.getNom() + " " + user.getPrenom());
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        // Barre latérale
        JPanel sideMenu = new JPanel(new GridLayout(3, 1, 10, 10));
        sideMenu.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnCours = new JButton("Mes Cours");
        JButton btnNotes = new JButton("Gestion des Notes");
        JButton btnLogout = new JButton("Déconnexion");

        sideMenu.add(btnCours);
        sideMenu.add(btnNotes);
        sideMenu.add(btnLogout);

        // Zone principale
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createCoursPanel(), "Cours");
        mainPanel.add(createNotesPanel(), "Notes");

        // Actions
        btnCours.addActionListener(e -> cardLayout.show(mainPanel, "Cours"));
        btnNotes.addActionListener(e -> cardLayout.show(mainPanel, "Notes"));
        btnLogout.addActionListener(e -> {
            this.dispose();
            new LoginVue().setVisible(true);
        });

        // Layout global
        setLayout(new BorderLayout());
        add(sideMenu, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createCoursPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Liste de mes Cours / Modules"));

        DefaultListModel<String> listModel = new DefaultListModel<>();
        JList<String> listCours = new JList<>(listModel);

        try {
            List<Matiere> matieres = matiereController.getAllMatieres();
            if (matieres != null && enseignantInfo != null) {
                for (Matiere m : matieres) {
                    if (m.getIdEns() == enseignantInfo.getIdEns()) {
                        listModel.addElement(m.getNomMatiere() + " (Coef: " + m.getCoefficient() + ")");
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Erreur chargement cours: " + e.getMessage());
        }

        panel.add(new JScrollPane(listCours), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createNotesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Saisie des Notes"));

        // Zone de sélection
        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        selectionPanel.add(new JLabel("Matière : "));
        JComboBox<Matiere> comboMatiere = new JComboBox<>();
        try {
            List<Matiere> matieres = matiereController.getAllMatieres();
            if (matieres != null && enseignantInfo != null) {
                for (Matiere m : matieres) {
                    if (m.getIdEns() == enseignantInfo.getIdEns()) {
                        comboMatiere.addItem(m);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        selectionPanel.add(comboMatiere);

        JButton btnCharger = new JButton("Charger Étudiants");
        selectionPanel.add(btnCharger);

        JTextField txtSearch = new JTextField(15);
        selectionPanel.add(new JLabel("Filtrer :"));
        selectionPanel.add(txtSearch);

        panel.add(selectionPanel, BorderLayout.NORTH);

        // Tableau des notes
        String[] columnNames = {"CIN Étudiant", "Nom", "Prénom", "Note", "numInsc"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3;
            }
        };
        JTable table = new JTable(tableModel);
        table.getColumnModel().getColumn(4).setMinWidth(0);
        table.getColumnModel().getColumn(4).setMaxWidth(0);
        table.getColumnModel().getColumn(4).setPreferredWidth(0);
        
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        // Bouton enregistrer
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSave = new JButton("Enregistrer les notes");
        bottomPanel.add(btnSave);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        // Action de chargement
        btnCharger.addActionListener(e -> {
            Matiere selected = (Matiere) comboMatiere.getSelectedItem();
            chargerEtudiants(tableModel, selected);
        });

        // Filtrage
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                String query = txtSearch.getText().toLowerCase();
                Matiere selected = (Matiere) comboMatiere.getSelectedItem();
                filterTable(tableModel, query, selected);
            }
        });

        // Action d'enregistrement
        btnSave.addActionListener(e -> {
            if (table.isEditing()) {
                table.getCellEditor().stopCellEditing();
            }

            Matiere selectedMatiere = (Matiere) comboMatiere.getSelectedItem();
            if (selectedMatiere == null) {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner une matière.");
                return;
            }

            int rowCount = tableModel.getRowCount();
            int successCount = 0;
            int failCount = 0;

            for (int i = 0; i < rowCount; i++) {
                Object noteVal = tableModel.getValueAt(i, 3);
                if (noteVal != null && !noteVal.toString().isEmpty()) {
                    try {
                        double noteDouble = Double.parseDouble(noteVal.toString());
                        int numInsc = (int) tableModel.getValueAt(i, 4);
                        
                        Etudiant dummyEtudiant = new Etudiant(0, "", "", "", "", 0, "", numInsc, "", "", "");
                        Note note = new Note(dummyEtudiant, selectedMatiere, noteDouble);
                        
                        int result = noteController.updateNote(note);
                        if (result > 0) {
                            successCount++;
                        } else {
                            failCount++;
                        }
                    } catch (NumberFormatException ex) {
                        failCount++;
                    }
                }
            }
            JOptionPane.showMessageDialog(this, successCount + " notes enregistrées. " + (failCount > 0 ? failCount + " erreurs." : ""));
        });

        return panel;
    }

    private void chargerEtudiants(DefaultTableModel tableModel, Matiere selectedMatiere) {
        tableModel.setRowCount(0);
        if (enseignantInfo == null || selectedMatiere == null) return;
        
        try {
            List<Etudiant> etudiants = etudiantController.getEtudiantsByEnseignant(enseignantInfo.getIdEns());
            List<Note> allNotes = noteController.getAllNotes();
            
            if (etudiants != null) {
                for (Etudiant et : etudiants) {
                    double existingNote = -1;
                    if (allNotes != null) {
                        for (Note n : allNotes) {
                            if (n.getEtudiant().getNumInsc() == et.getNumInsc() && n.getMatiere().getCodeMatiere() == selectedMatiere.getCodeMatiere()) {
                                existingNote = n.getValeurNote();
                                break;
                            }
                        }
                    }
                    
                    // Si existingNote est -1, cela signifie que l'étudiant n'est pas inscrit à cette matière précise
                    // Mais getEtudiantsByEnseignant renvoie les étudiants liés à l'enseignant via n'importe quelle matière
                    // Donc on ne doit afficher que ceux qui sont inscrits à selectedMatiere
                    if (existingNote != -1) {
                        tableModel.addRow(new Object[]{et.getNumCin(), et.getNom(), et.getPrenom(), existingNote, et.getNumInsc()});
                    }
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void filterTable(DefaultTableModel tableModel, String query, Matiere selectedMatiere) {
        tableModel.setRowCount(0);
        if (enseignantInfo == null || selectedMatiere == null) return;
        
        try {
            List<Etudiant> etudiants = etudiantController.getEtudiantsByEnseignant(enseignantInfo.getIdEns());
            List<Note> allNotes = noteController.getAllNotes();
            
            if (etudiants != null) {
                for (Etudiant et : etudiants) {
                    if (et.getNom().toLowerCase().contains(query) || et.getPrenom().toLowerCase().contains(query)) {
                        double existingNote = -1;
                        if (allNotes != null) {
                            for (Note n : allNotes) {
                                if (n.getEtudiant().getNumInsc() == et.getNumInsc() && n.getMatiere().getCodeMatiere() == selectedMatiere.getCodeMatiere()) {
                                    existingNote = n.getValeurNote();
                                    break;
                                }
                            }
                        }
                        if (existingNote != -1) {
                            tableModel.addRow(new Object[]{et.getNumCin(), et.getNom(), et.getPrenom(), existingNote, et.getNumInsc()});
                        }
                    }
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
