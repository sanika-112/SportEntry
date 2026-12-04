package com.swappy.sp;

import javax.swing.*;
import java.awt.*;

public class BadmintonForm  extends JDialog{
    private JLabel teamNameLabel;
    private JTextField teamNameField;
    private JLabel teamDeptLabel;
    private JTextField teamDeptField;

    private JLabel genderLabel;
    private JRadioButton maleRadioButton, femaleRadioButton;
    private ButtonGroup genderButtonGroup;

    private JLabel prnLabel;
    private JTextField prnField1, prnField2;

    private JButton submitButton;

    public BadmintonForm(String ev_name, JFrame parent) {

        this.setTitle("Two Person Registration Form");
        this.setSize(500, 300);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setLocationRelativeTo(null);

        JButton backButton = new JButton("Back");
        backButton.setBounds(380, 10, 90, 30);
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
        prnLabel.setBounds(30, 135, 100, 25);
        this.add(prnLabel);

        prnField1 = new JTextField();
        prnField1.setBounds(140, 135, 150, 25);
        this.add(prnField1);

        prnField2 = new JTextField();
        prnField2.setBounds(140, 170, 150, 25);
        this.add(prnField2);

        submitButton = new JButton("SUBMIT");
        submitButton.setBounds(160, 210, 120, 35);
        this.add(submitButton);

        submitButton.addActionListener(e -> {
            String name = teamNameField.getText();
            String dept = teamDeptField.getText();
            String gender = maleRadioButton.isSelected() ? "male" : femaleRadioButton.isSelected() ? "female" : "";

            String[] prn = {prnField1.getText(), prnField2.getText()};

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
