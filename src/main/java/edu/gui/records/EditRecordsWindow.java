
package edu.gui.records;

import edu.model.CriminalRecord;
import edu.service.CriminalRecordService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Optional;
import java.util.logging.Logger;

public class EditRecordsWindow extends JFrame {

    private static final Logger LOGGER =
            Logger.getLogger(EditRecordsWindow.class.getName());

    private final CriminalRecordService service;
    private final JFrame parentFrame;

    private CriminalRecord loadedRecord;

    private JTextField recordIdField;
    private JTextField nameField;
    private JTextField crimeField;
    private JTextField sentenceField;
    private JComboBox<String> genderComboBox;
    private JTextField nationalityField;
    private JTextField bailStatusField;
    private JTextField jailTermField;

    public EditRecordsWindow(JFrame parentFrame) {
        this.parentFrame = parentFrame;
        this.service = new CriminalRecordService();

        setTitle("CRMS - Edit Criminal Record");
        setSize(550, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parentFrame);
        setResizable(false);

        initComponents();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if (EditRecordsWindow.this.parentFrame != null) {
                    EditRecordsWindow.this.parentFrame.setEnabled(true);
                    EditRecordsWindow.this.parentFrame.toFront();
                }
            }
        });
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        searchPanel.add(new JLabel("Record ID:"));

        recordIdField = new JTextField(15);
        searchPanel.add(recordIdField);

        JButton searchButton = new JButton("Search");
        searchPanel.add(searchButton);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(7, 8, 7, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        nameField = new JTextField(20);
        formPanel.add(nameField, gbc);

        // Crime
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Crime:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        crimeField = new JTextField(20);
        formPanel.add(crimeField, gbc);

        // Sentence
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Sentence (Years):"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        sentenceField = new JTextField(20);
        formPanel.add(sentenceField, gbc);

        // Gender
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Gender:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        genderComboBox = new JComboBox<>(
                new String[]{"Male", "Female", "Other", "Unknown"}
        );
        formPanel.add(genderComboBox, gbc);

        // Nationality
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Nationality:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        nationalityField = new JTextField(20);
        formPanel.add(nationalityField, gbc);

        // Bail Status
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Bail Status:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        bailStatusField = new JTextField(20);
        formPanel.add(bailStatusField, gbc);

        // Jail Term
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Jail Term:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        jailTermField = new JTextField(20);
        formPanel.add(jailTermField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
        );

        JButton updateButton = new JButton("Update Record");
        JButton deleteButton = new JButton("Delete Record");
        JButton clearButton = new JButton("Clear Form");
        JButton exitButton = new JButton("Exit");

        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);

        mainPanel.add(searchPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        searchButton.addActionListener(e -> searchRecord());
        updateButton.addActionListener(e -> updateRecord());
        deleteButton.addActionListener(e -> deleteRecord());
        clearButton.addActionListener(e -> clearForm());
        exitButton.addActionListener(e -> dispose());
    }

    private void searchRecord() {
        String recordId = recordIdField.getText().trim();

        if (recordId.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a Record ID.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Optional<CriminalRecord> result =
                service.findRecordByAppId(recordId);

        if (result.isPresent()) {
            loadedRecord = result.get();

            nameField.setText(loadedRecord.getName());
            crimeField.setText(loadedRecord.getCrime());
            sentenceField.setText(
                    String.valueOf(loadedRecord.getSentenceYears())
            );
            genderComboBox.setSelectedItem(loadedRecord.getGender());
            nationalityField.setText(loadedRecord.getNationality());
            bailStatusField.setText(loadedRecord.getBailStatus());
            jailTermField.setText(loadedRecord.getJailTerm());

            JOptionPane.showMessageDialog(this,
                    "Record found successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } else {
            loadedRecord = null;
            clearDataFields();

            JOptionPane.showMessageDialog(this,
                    "No record found with ID: " + recordId,
                    "Search Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateRecord() {
        if (loadedRecord == null) {
            JOptionPane.showMessageDialog(this,
                    "Please search for a record first.",
                    "Update Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String name = nameField.getText().trim();
        String crime = crimeField.getText().trim();
        String sentenceStr = sentenceField.getText().trim();
        String nationality = nationalityField.getText().trim();

        if (name.isEmpty() || crime.isEmpty()
                || sentenceStr.isEmpty() || nationality.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Name, Crime, Sentence and Nationality are required.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int sentenceYears;

        try {
            sentenceYears = Integer.parseInt(sentenceStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Sentence (Years) must be a valid number.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        loadedRecord.setName(name);
        loadedRecord.setCrime(crime);
        loadedRecord.setSentenceYears(sentenceYears);
        loadedRecord.setGender(genderComboBox.getSelectedItem().toString());
        loadedRecord.setNationality(nationality);
        loadedRecord.setBailStatus(bailStatusField.getText().trim());
        loadedRecord.setJailTerm(jailTermField.getText().trim());

        try {
            boolean success = service.updateRecord(loadedRecord);

            if (success) {
                JOptionPane.showMessageDialog(this,
                        "Record updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                LOGGER.info("Record updated: " + loadedRecord.getRecordId());
            } else {
                JOptionPane.showMessageDialog(this,
                        "Record could not be updated.",
                        "Update Error",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            LOGGER.severe("Error updating record: " + ex.getMessage());
            JOptionPane.showMessageDialog(this,
                    "Database error: " + ex.getMessage(),
                    "Update Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteRecord() {
        if (loadedRecord == null) {
            JOptionPane.showMessageDialog(this,
                    "Please search for a record first.",
                    "Delete Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete record "
                        + loadedRecord.getRecordId() + "?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                boolean success =
                        service.deleteRecord(loadedRecord.getId());

                if (success) {
                    JOptionPane.showMessageDialog(this,
                            "Record deleted successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                    LOGGER.info("Record deleted: "
                            + loadedRecord.getRecordId());

                    loadedRecord = null;
                    clearForm();

                } else {
                    JOptionPane.showMessageDialog(this,
                            "Record could not be deleted.",
                            "Delete Error",
                            JOptionPane.ERROR_MESSAGE);
                }

            } catch (Exception ex) {
                LOGGER.severe("Error deleting record: " + ex.getMessage());
                JOptionPane.showMessageDialog(this,
                        "Database error: " + ex.getMessage(),
                        "Delete Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearDataFields() {
        nameField.setText("");
        crimeField.setText("");
        sentenceField.setText("");
        genderComboBox.setSelectedIndex(0);
        nationalityField.setText("");
        bailStatusField.setText("");
        jailTermField.setText("");
    }

    private void clearForm() {
        recordIdField.setText("");
        loadedRecord = null;
        clearDataFields();
        recordIdField.requestFocus();
    }
}
