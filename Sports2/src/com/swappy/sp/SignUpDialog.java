package com.swappy.sp;

import java.awt.*;
import javax.swing.*;

public class SignUpDialog extends JDialog {
	private JTextField nameTextField, prnTextField, deptTextField, emailTextField;
	private JPasswordField passwdTextField;
	private JRadioButton maleRadioButton, femaleRadioButton;

	public SignUpDialog(JFrame parent) {
		super(parent, "Sign Up", true);
		setSize(420, 520);
		setLocationRelativeTo(parent);

		JPanel p = new JPanel(new GridBagLayout());
		p.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
		add(p);

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		int row = 0;
		gbc.gridx = 0;
		gbc.gridy = row;
		p.add(new JLabel("Name"), gbc);
		gbc.gridx = 1;
		nameTextField = new JTextField();
		p.add(nameTextField, gbc);

		row++;
		gbc.gridx = 0;
		gbc.gridy = row;
		p.add(new JLabel("PRN"), gbc);
		gbc.gridx = 1;
		prnTextField = new JTextField();
		p.add(prnTextField, gbc);

		row++;
		gbc.gridx = 0;
		gbc.gridy = row;
		p.add(new JLabel("Gender"), gbc);
		JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		maleRadioButton = new JRadioButton("Male");
		femaleRadioButton = new JRadioButton("Female");
		ButtonGroup bg = new ButtonGroup();
		bg.add(maleRadioButton);
		bg.add(femaleRadioButton);
		genderPanel.add(maleRadioButton);
		genderPanel.add(femaleRadioButton);
		gbc.gridx = 1;
		p.add(genderPanel, gbc);

		row++;
		gbc.gridx = 0;
		gbc.gridy = row;
		p.add(new JLabel("Department"), gbc);
		gbc.gridx = 1;
		deptTextField = new JTextField();
		p.add(deptTextField, gbc);

		row++;
		gbc.gridx = 0;
		gbc.gridy = row;
		p.add(new JLabel("Email"), gbc);
		gbc.gridx = 1;
		emailTextField = new JTextField();
		p.add(emailTextField, gbc);

		row++;
		gbc.gridx = 0;
		gbc.gridy = row;
		p.add(new JLabel("Password"), gbc);
		gbc.gridx = 1;
		passwdTextField = new JPasswordField();
		p.add(passwdTextField, gbc);

		row++;
		gbc.gridx = 0;
		gbc.gridy = row;
		gbc.gridwidth = 2;
		JButton submitButton = new JButton("Sign Up");
		submitButton.addActionListener(e -> {
			String name = nameTextField.getText();
			String prn = prnTextField.getText();
			String dept = deptTextField.getText();
			String email = emailTextField.getText();
			String passwd = new String(passwdTextField.getPassword());
			String gender = maleRadioButton.isSelected() ? "male" : femaleRadioButton.isSelected() ? "female" : "";

			jdbchelper.signUp(name, prn, gender, dept, email, passwd);
			if (jdbchelper.curUser != null) {
				dispose();
				parent.dispose();
			}
		});
		p.add(submitButton, gbc);
	}
}