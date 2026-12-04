package com.swappy.sp;

import javax.swing.*;

public class KBRDialogueBox extends JDialog {

    private JLabel teamNameLabel;
    private JTextField teamNameField;
    private JLabel teamDeptLabel;
    private JTextField teamDeptField;
    private JLabel genderLabel;
    private JRadioButton maleRadioButton, femaleRadioButton;
    private ButtonGroup genderButtonGroup;

    private JLabel prnLabel;
    private JTextField[] prnFields = new JTextField[12];

    private JButton submitButton;

    public KBRDialogueBox(String ev_name, JFrame parent) {

        this.setTitle("Team Registration Form");
        this.setSize(600, 500);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setLocationRelativeTo(null);

        JButton backButton = new JButton("Back");
        backButton.setBounds(480, 10, 90, 30);
        this.add(backButton);
        backButton.addActionListener(e -> {
            this.dispose();
            parent.setVisible(true);
        });

        teamNameLabel = new JLabel("Team Name:");
        teamNameLabel.setBounds(30, 30, 100, 25);
        this.add(teamNameLabel);

        teamNameField = new JTextField();
        teamNameField.setBounds(140, 30, 150, 25);
        this.add(teamNameField);

        teamDeptLabel = new JLabel("Department:");
        teamDeptLabel.setBounds(30, 65, 100, 25);
        this.add(teamDeptLabel);

        teamDeptField = new JTextField();
        teamDeptField.setBounds(140, 65, 150, 25);
        this.add(teamDeptField);

        genderLabel = new JLabel("Team Gender:");
        genderLabel.setBounds(30, 100, 100, 25);
        this.add(genderLabel);

        maleRadioButton = new JRadioButton("Male");
        maleRadioButton.setBounds(140, 100, 70, 25);
        this.add(maleRadioButton);

        femaleRadioButton = new JRadioButton("Female");
        femaleRadioButton.setBounds(220, 100, 80, 25);
        this.add(femaleRadioButton);

        genderButtonGroup = new ButtonGroup();
        genderButtonGroup.add(maleRadioButton);
        genderButtonGroup.add(femaleRadioButton);

        prnLabel = new JLabel("Enter PRNs:");
        prnLabel.setBounds(30, 140, 100, 25);
        this.add(prnLabel);

        int startX = 30;
        int startY = 170;
        int fieldWidth = 100;
        int fieldHeight = 25;
        int gapX = 150; 
        int gapY = 40;  

        for (int i = 0; i < 12; i++) {
            prnFields[i] = new JTextField();
            int col = i % 3; 
            int row = i / 3; 
            prnFields[i].setBounds(startX + col * gapX, startY + row * gapY, fieldWidth, fieldHeight);
            this.add(prnFields[i]);
        }

        submitButton = new JButton("SUBMIT");
        submitButton.setBounds(220, 350, 120, 35);
        this.add(submitButton);

        submitButton.addActionListener(e -> {
            String name = teamNameField.getText();
            String dept = teamDeptField.getText();
            String gender = maleRadioButton.isSelected() ? "male" : femaleRadioButton.isSelected() ? "female" : "";

            String[] prn = new String[12];
            for (int i = 0; i < 12; i++) {
                prn[i] = prnFields[i].getText();
            }

            Boolean status = jdbchelper.teamParticipation(prn, name, ev_name, dept, gender);
            if (status) {
                dispose();
                parent.setVisible(true);
            } else {
                this.setVisible(true);
            }
        });

    }
}
