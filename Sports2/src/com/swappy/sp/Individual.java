package com.swappy.sp;

import java.awt.*;
import javax.swing.*;

public class Individual extends JFrame {
	public Individual() {
		setTitle("Individual Category");
		setSize(560, 720);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);

		JPanel root = new JPanel(new BorderLayout());
		root.setBackground(new Color(250, 245, 240));
		root.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
		setContentPane(root);

		JLabel title = new JLabel("Individual Events", SwingConstants.CENTER);
		title.setFont(new Font("SansSerif", Font.BOLD, 22));
		root.add(title, BorderLayout.NORTH);

		JPanel center = new JPanel();
		center.setBackground(new Color(250, 245, 240));
		center.setLayout(new GridLayout(6, 1, 12, 12));
		center.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
		root.add(center, BorderLayout.CENTER);

		center.add(makeEventButton("Running", e -> openRunning()));
		center.add(makeEventButton("High Jump", e -> openForm("high jump")));
		center.add(makeEventButton("Long Jump", e -> openForm("long jump")));
		center.add(makeEventButton("Shot Put", e -> openForm("shot put")));
		center.add(makeEventButton("Javeline", e -> openForm("javeline")));
		center.add(makeEventButton("Discus Throw", e -> openForm("discus throw")));

		JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
		JButton back = new JButton("Back");
		back.addActionListener(e -> {
			new Participation().setVisible(true);
			dispose();
		});
		bottom.add(back);
		root.add(bottom, BorderLayout.SOUTH);
	}

	private JButton makeEventButton(String title, java.awt.event.ActionListener action) {
		JButton b = new JButton(title);
		b.setFont(new Font("SansSerif", Font.BOLD, 16));
		b.setFocusPainted(false);
		b.setBackground(new Color(220, 240, 255));
		b.setOpaque(true);
		b.addActionListener(action);
		return b;
	}

	private void openRunning() {
		if (jdbchelper.curUser == null)
			new Login().setVisible(true);
		else {
			RunningForm rnf = new RunningForm();
			rnf.setModal(true);
			rnf.setVisible(true);
		}
	}

	private void openForm(String ev) {
		if (jdbchelper.curUser == null)
			new Login().setVisible(true);
		else if(jdbchelper.curUser.getName().equals("admin")) {
			new adminParti(ev).setVisible(true);
		}
		else {
			if (!jdbchelper.checkParti(ev)) {
				Form f = new Form(ev);
				f.setModal(true);
				f.setVisible(true);
			} else
				JOptionPane.showMessageDialog(this, "You have already participated in this event");
		}
	}
}
