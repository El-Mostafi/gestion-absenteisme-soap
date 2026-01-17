package org.example.client;

import org.example.client.generated.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Interface graphique pour le client du service d'absentéisme
 * Style simplifié et professionnel avec Look and Feel natif
 */
public class ClientUI extends JFrame {

    private AbsenteismeService service;
    private JTabbedPane tabbedPane;

    // Table pour la liste des étudiants
    private JTable tableListe;
    private DefaultTableModel listeModel;

    // Champs pour Ajouter
    private JTextField txtAddNom, txtAddPrenom, txtAddCNE, txtAddNiveau, txtAddHeures;

    // Champs pour Consulter
    private JTextField txtReadCNE;
    private JLabel lblTauxResult;

    // Champs pour Modifier
    private JTextField txtUpdateCNE, txtUpdateNom, txtUpdatePrenom, txtUpdateNiveau, txtUpdateHeures;

    // Champs pour Supprimer
    private JTextField txtDeleteCNE;

    // Champs pour Liste Noire
    private JTextField txtBlackListSeuil;
    private JTable tableBlackList;
    private DefaultTableModel blackListModel;

    // Couleurs simples et sobres
    private static final Color PRIMARY_COLOR = new Color(70, 130, 180);
    private static final Color SUCCESS_COLOR = new Color(60, 179, 113);
    private static final Color DANGER_COLOR = new Color(205, 92, 92);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);

    public ClientUI() {
        setLookAndFeel();
        initializeService();
        initializeUI();
    }

    /**
     * Configurer le Look and Feel du système
     */
    private void setLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Impossible d'appliquer le Look and Feel du système");
        }
    }

    private void initializeService() {
        try {
            AbsenteismeServiceImplService serviceFactory = new AbsenteismeServiceImplService();
            service = serviceFactory.getAbsenteismeServicePort();
            System.out.println("✓ Connexion au service web établie");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Erreur de connexion au service web!\nAssurez-vous que le serveur est démarré.\n" + e.getMessage(),
                "Erreur", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void initializeUI() {
        setTitle("Système de Gestion d'Absentéisme - TP3 JAX-WS");
        setSize(950, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        mainPanel.add(createHeader(), BorderLayout.NORTH);

        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("SansSerif", Font.PLAIN, 12));

        tabbedPane.addTab("Liste Étudiants", createListePanel());
        tabbedPane.addTab("Ajouter", createAddPanel());
        tabbedPane.addTab("Consulter", createReadPanel());
        tabbedPane.addTab("Modifier", createUpdatePanel());
        tabbedPane.addTab("Supprimer", createDeletePanel());
        tabbedPane.addTab("Liste Noire", createBlackListPanel());

        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        add(mainPanel);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JLabel title = new JLabel("Système de Gestion d'Absentéisme");
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(new Color(50, 50, 50));

        JLabel subtitle = new JLabel("TP3 - Web Services JAX-WS");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setForeground(Color.GRAY);

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setBackground(Color.WHITE);
        titlePanel.add(title);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);
        return header;
    }

    // ========== ONGLET LISTE ÉTUDIANTS ==========
    private JPanel createListePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel lblTitle = new JLabel("Liste de Tous les Étudiants");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTitle.setForeground(new Color(50, 50, 50));

        JButton btnRefresh = createButton("Actualiser", SUCCESS_COLOR);
        btnRefresh.addActionListener(e -> refreshListeEtudiants());

        topPanel.add(lblTitle, BorderLayout.WEST);
        topPanel.add(btnRefresh, BorderLayout.EAST);
        panel.add(topPanel, BorderLayout.NORTH);

        String[] columns = {"CNE", "Nom", "Prénom", "Niveau", "Heures Absence", "Taux %"};
        listeModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableListe = new JTable(listeModel);
        tableListe.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tableListe.setRowHeight(25);
        tableListe.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tableListe.setGridColor(Color.LIGHT_GRAY);
        tableListe.setShowGrid(true);

        JScrollPane scrollPane = new JScrollPane(tableListe);
        panel.add(scrollPane, BorderLayout.CENTER);

        SwingUtilities.invokeLater(() -> refreshListeEtudiants());
        return panel;
    }

    // ========== ONGLET AJOUTER ==========
    private JPanel createAddPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints formGbc = new GridBagConstraints();
        formGbc.insets = new Insets(8, 8, 8, 8);
        formGbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Ajouter un Étudiant");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titleLabel.setForeground(new Color(50, 50, 50));
        formGbc.gridx = 0; formGbc.gridy = 0; formGbc.gridwidth = 2;
        formPanel.add(titleLabel, formGbc);
        formGbc.gridwidth = 1;

        txtAddNom = new JTextField(20);
        txtAddPrenom = new JTextField(20);
        txtAddCNE = new JTextField(20);
        txtAddNiveau = new JTextField(20);
        txtAddHeures = new JTextField(20);

        addFormField(formPanel, formGbc, "Nom:", txtAddNom, 1);
        addFormField(formPanel, formGbc, "Prénom:", txtAddPrenom, 2);
        addFormField(formPanel, formGbc, "CNE:", txtAddCNE, 3);
        addFormField(formPanel, formGbc, "Niveau (L1, L2, M1...):", txtAddNiveau, 4);
        addFormField(formPanel, formGbc, "Heures d'absence:", txtAddHeures, 5);

        formGbc.gridy = 6; formGbc.gridx = 0; formGbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Color.WHITE);

        JButton btnAdd = createButton("Ajouter", SUCCESS_COLOR);
        JButton btnClear = createButton("Effacer", Color.GRAY);

        btnAdd.addActionListener(e -> addStudent());
        btnClear.addActionListener(e -> clearAddForm());

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnClear);
        formPanel.add(buttonPanel, formGbc);

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(formPanel, gbc);
        return panel;
    }

    // ========== ONGLET CONSULTER ==========
    private JPanel createReadPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints formGbc = new GridBagConstraints();
        formGbc.insets = new Insets(8, 8, 8, 8);
        formGbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Consulter le Taux d'Absence");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titleLabel.setForeground(new Color(50, 50, 50));
        formGbc.gridx = 0; formGbc.gridy = 0; formGbc.gridwidth = 2;
        formPanel.add(titleLabel, formGbc);
        formGbc.gridwidth = 1;

        txtReadCNE = new JTextField(20);
        addFormField(formPanel, formGbc, "CNE de l'étudiant:", txtReadCNE, 1);

        formGbc.gridy = 2; formGbc.gridx = 0;
        formPanel.add(new JLabel("Taux d'absence:"), formGbc);

        lblTauxResult = new JLabel("---%");
        lblTauxResult.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTauxResult.setForeground(DANGER_COLOR);
        formGbc.gridx = 1;
        formPanel.add(lblTauxResult, formGbc);

        formGbc.gridy = 3; formGbc.gridx = 0; formGbc.gridwidth = 2;
        JButton btnRead = createButton("Consulter", PRIMARY_COLOR);
        btnRead.addActionListener(e -> readTaux());
        formPanel.add(btnRead, formGbc);

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(formPanel, gbc);
        return panel;
    }

    // ========== ONGLET MODIFIER ==========
    private JPanel createUpdatePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints formGbc = new GridBagConstraints();
        formGbc.insets = new Insets(8, 8, 8, 8);
        formGbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Modifier un Étudiant");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titleLabel.setForeground(new Color(50, 50, 50));
        formGbc.gridx = 0; formGbc.gridy = 0; formGbc.gridwidth = 2;
        formPanel.add(titleLabel, formGbc);
        formGbc.gridwidth = 1;

        JLabel infoLabel = new JLabel("(Laisser vide pour ne pas modifier)");
        infoLabel.setFont(new Font("SansSerif", Font.ITALIC, 11));
        formGbc.gridy = 1;
        formPanel.add(infoLabel, formGbc);

        txtUpdateCNE = new JTextField(20);
        txtUpdateNom = new JTextField(20);
        txtUpdatePrenom = new JTextField(20);
        txtUpdateNiveau = new JTextField(20);
        txtUpdateHeures = new JTextField(20);

        addFormField(formPanel, formGbc, "CNE (requis):", txtUpdateCNE, 2);
        addFormField(formPanel, formGbc, "Nouveau Nom:", txtUpdateNom, 3);
        addFormField(formPanel, formGbc, "Nouveau Prénom:", txtUpdatePrenom, 4);
        addFormField(formPanel, formGbc, "Nouveau Niveau:", txtUpdateNiveau, 5);
        addFormField(formPanel, formGbc, "Nouvelles Heures:", txtUpdateHeures, 6);

        formGbc.gridy = 7; formGbc.gridx = 0; formGbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Color.WHITE);

        JButton btnUpdate = createButton("Mettre à Jour", SUCCESS_COLOR);
        JButton btnClear = createButton("Effacer", Color.GRAY);

        btnUpdate.addActionListener(e -> updateStudent());
        btnClear.addActionListener(e -> clearUpdateForm());

        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnClear);
        formPanel.add(buttonPanel, formGbc);

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(formPanel, gbc);
        return panel;
    }

    // ========== ONGLET SUPPRIMER ==========
    private JPanel createDeletePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints formGbc = new GridBagConstraints();
        formGbc.insets = new Insets(8, 8, 8, 8);
        formGbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Supprimer un Étudiant");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titleLabel.setForeground(new Color(50, 50, 50));
        formGbc.gridx = 0; formGbc.gridy = 0; formGbc.gridwidth = 2;
        formPanel.add(titleLabel, formGbc);
        formGbc.gridwidth = 1;

        JLabel warningLabel = new JLabel("Attention: Cette action est irréversible!");
        warningLabel.setFont(new Font("SansSerif", Font.ITALIC, 11));
        warningLabel.setForeground(DANGER_COLOR);
        formGbc.gridy = 1;
        formPanel.add(warningLabel, formGbc);

        txtDeleteCNE = new JTextField(20);
        addFormField(formPanel, formGbc, "CNE de l'étudiant:", txtDeleteCNE, 2);

        formGbc.gridy = 3; formGbc.gridx = 0; formGbc.gridwidth = 2;
        JButton btnDelete = createButton("Supprimer", DANGER_COLOR);
        btnDelete.addActionListener(e -> deleteStudent());
        formPanel.add(btnDelete, formGbc);

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(formPanel, gbc);
        return panel;
    }

    // ========== ONGLET LISTE NOIRE ==========
    private JPanel createBlackListPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel lblTitle = new JLabel("Liste Noire des Étudiants Non-Assidus");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTitle.setForeground(new Color(50, 50, 50));
        topPanel.add(lblTitle);

        topPanel.add(Box.createHorizontalStrut(20));
        topPanel.add(new JLabel("Seuil (%):"));

        txtBlackListSeuil = new JTextField("50.0", 10);
        topPanel.add(txtBlackListSeuil);

        JButton btnGenerate = createButton("Générer Liste", DANGER_COLOR);
        btnGenerate.addActionListener(e -> generateBlackList());
        topPanel.add(btnGenerate);

        panel.add(topPanel, BorderLayout.NORTH);

        String[] columns = {"CNE", "Nom", "Prénom", "Niveau", "Heures Absence", "Taux %"};
        blackListModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableBlackList = new JTable(blackListModel);
        tableBlackList.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tableBlackList.setRowHeight(25);
        tableBlackList.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tableBlackList.setGridColor(Color.LIGHT_GRAY);
        tableBlackList.setShowGrid(true);

        JScrollPane scrollPane = new JScrollPane(tableBlackList);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    // ========== MÉTHODES D'ACTION ==========

    private void refreshListeEtudiants() {
        try {
            Student[] students = service.blackListCreate(0.0);
            listeModel.setRowCount(0);
            for (Student student : students) {
                Object[] row = {
                    student.getCne(),
                    student.getNom(),
                    student.getPrenom(),
                    student.getNiveau(),
                    String.format("%.1f", student.getHeuresAbsence()),
                    String.format("%.2f", student.getTauxAbsence())
                };
                listeModel.addRow(row);
            }
            System.out.println("✓ Liste actualisée: " + students.length + " étudiants");
        } catch (Exception e) {
            showError("Erreur lors du chargement de la liste: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void addStudent() {
        try {
            String nom = txtAddNom.getText().trim();
            String prenom = txtAddPrenom.getText().trim();
            String cne = txtAddCNE.getText().trim();
            String niveau = txtAddNiveau.getText().trim();
            String heuresStr = txtAddHeures.getText().trim();

            if (nom.isEmpty() || prenom.isEmpty() || cne.isEmpty() || niveau.isEmpty() || heuresStr.isEmpty()) {
                showWarning("Veuillez remplir tous les champs!");
                return;
            }

            double heures = Double.parseDouble(heuresStr);
            boolean result = service.add(nom, prenom, cne, niveau, heures);

            if (result) {
                showSuccess("Étudiant ajouté avec succès!\nCNE: " + cne);
                clearAddForm();
                refreshListeEtudiants();
            } else {
                showError("Erreur lors de l'ajout (CNE existe peut-être déjà)");
            }
        } catch (NumberFormatException e) {
            showWarning("Les heures doivent être un nombre!");
        } catch (Exception e) {
            showError("Erreur: " + e.getMessage());
        }
    }

    private void readTaux() {
        try {
            String cne = txtReadCNE.getText().trim();
            if (cne.isEmpty()) {
                showWarning("Veuillez entrer un CNE!");
                return;
            }

            double taux = service.read(cne);
            if (taux < 0) {
                showError("Étudiant non trouvé avec CNE: " + cne);
                lblTauxResult.setText("---%");
            } else {
                lblTauxResult.setText(String.format("%.2f%%", taux));
                if (taux >= 50) {
                    lblTauxResult.setForeground(DANGER_COLOR);
                } else if (taux >= 30) {
                    lblTauxResult.setForeground(new Color(230, 126, 34));
                } else {
                    lblTauxResult.setForeground(SUCCESS_COLOR);
                }
            }
        } catch (Exception e) {
            showError("Erreur: " + e.getMessage());
        }
    }

    private void updateStudent() {
        try {
            String cne = txtUpdateCNE.getText().trim();
            if (cne.isEmpty()) {
                showWarning("Le CNE est requis!");
                return;
            }

            String nom = txtUpdateNom.getText().trim();
            String prenom = txtUpdatePrenom.getText().trim();
            String niveau = txtUpdateNiveau.getText().trim();
            String heuresStr = txtUpdateHeures.getText().trim();

            if (nom.isEmpty()) nom = null;
            if (prenom.isEmpty()) prenom = null;
            if (niveau.isEmpty()) niveau = null;
            double heures = heuresStr.isEmpty() ? -1 : Double.parseDouble(heuresStr);

            boolean result = service.update(cne, nom, prenom, niveau, heures);

            if (result) {
                showSuccess("Étudiant mis à jour avec succès!");
                clearUpdateForm();
                refreshListeEtudiants();
            } else {
                showError("Étudiant non trouvé avec CNE: " + cne);
            }
        } catch (NumberFormatException e) {
            showWarning("Les heures doivent être un nombre!");
        } catch (Exception e) {
            showError("Erreur: " + e.getMessage());
        }
    }

    private void deleteStudent() {
        try {
            String cne = txtDeleteCNE.getText().trim();
            if (cne.isEmpty()) {
                showWarning("Veuillez entrer un CNE!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                "Êtes-vous sûr de vouloir supprimer l'étudiant avec CNE: " + cne + "?",
                "Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                boolean result = service.delete(cne);
                if (result) {
                    showSuccess("Étudiant supprimé avec succès!");
                    txtDeleteCNE.setText("");
                    refreshListeEtudiants();
                } else {
                    showError("Étudiant non trouvé avec CNE: " + cne);
                }
            }
        } catch (Exception e) {
            showError("Erreur: " + e.getMessage());
        }
    }

    private void generateBlackList() {
        try {
            String seuilStr = txtBlackListSeuil.getText().trim();
            if (seuilStr.isEmpty()) {
                showWarning("Veuillez entrer un seuil!");
                return;
            }

            double seuil = Double.parseDouble(seuilStr);
            Student[] blackList = service.blackListCreate(seuil);

            blackListModel.setRowCount(0);
            for (Student student : blackList) {
                Object[] row = {
                    student.getCne(),
                    student.getNom(),
                    student.getPrenom(),
                    student.getNiveau(),
                    String.format("%.1f", student.getHeuresAbsence()),
                    String.format("%.2f", student.getTauxAbsence())
                };
                blackListModel.addRow(row);
            }

            if (blackList.length == 0) {
                showInfo("Aucun étudiant avec un taux >= " + seuil + "%");
            } else {
                showSuccess(blackList.length + " étudiant(s) dans la liste noire\n(Triés par heures décroissant)");
            }
        } catch (NumberFormatException e) {
            showWarning("Le seuil doit être un nombre!");
        } catch (Exception e) {
            showError("Erreur: " + e.getMessage());
        }
    }

    // ========== MÉTHODES UTILITAIRES ==========

    private void addFormField(JPanel panel, GridBagConstraints gbc, String label, JTextField field, int row) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.weightx = 0.3;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        field.setFont(new Font("SansSerif", Font.PLAIN, 12));
        panel.add(field, gbc);
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        // Utiliser le style par défaut du système, pas de couleur personnalisée
        return button;
    }

    private void clearAddForm() {
        txtAddNom.setText("");
        txtAddPrenom.setText("");
        txtAddCNE.setText("");
        txtAddNiveau.setText("");
        txtAddHeures.setText("");
    }

    private void clearUpdateForm() {
        txtUpdateCNE.setText("");
        txtUpdateNom.setText("");
        txtUpdatePrenom.setText("");
        txtUpdateNiveau.setText("");
        txtUpdateHeures.setText("");
    }

    private void showSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "Succès", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    private void showWarning(String message) {
        JOptionPane.showMessageDialog(this, message, "Attention", JOptionPane.WARNING_MESSAGE);
    }

    private void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                ClientUI client = new ClientUI();
                client.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                    "Erreur lors du démarrage:\n" + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}

