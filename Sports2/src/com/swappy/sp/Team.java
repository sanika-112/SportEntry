package com.swappy.sp;

import java.awt.*;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Team extends JFrame {
	public Team() {
		setTitle("Team Category");
		setSize(560, 720);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);

		JPanel root = new JPanel(new BorderLayout());
		root.setBackground(new Color(250, 245, 240));
		root.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
		setContentPane(root);

		JLabel title = new JLabel("Team Events", SwingConstants.CENTER);
		title.setFont(new Font("SansSerif", Font.BOLD, 22));
		root.add(title, BorderLayout.NORTH);

		JPanel center = new JPanel();
		center.setBackground(new Color(250, 245, 240));
		center.setLayout(new GridLayout(6, 1, 12, 12));
		center.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
		root.add(center, BorderLayout.CENTER);

		center.add(makeEventButton("Kabaddi 🤼",e -> {
			if(jdbchelper.curUser.getName().equals("admin"))   new AdminPartiTeam("KABADDI").setVisible(true);
			else {
			new KBRDialogueBox("KABADDI",this).setVisible(true);
			this.dispose();}
		}));
		center.add(makeEventButton("Cricket 🏏",e ->{
			if(jdbchelper.curUser.getName().equals("admin"))   new AdminPartiTeam("CRICKET").setVisible(true);
			else {
			new CricketForm("CRICKET",this).setVisible(true);
			this.dispose();}
		}));
		center.add(makeEventButton("Basketball 🏀",e -> {
			if(jdbchelper.curUser.getName().equals("admin"))   new AdminPartiTeam("BASKETBALL").setVisible(true);
			else {
			new KBRDialogueBox("BASKETBALL",this).setVisible(true);
			this.dispose();}
		}));
		center.add(makeEventButton("Football ⚽",e ->{
			if(jdbchelper.curUser.getName().equals("admin"))   new AdminPartiTeam("FOOTBALL").setVisible(true);

			new FootballForm("FOOTBALL",this).setVisible(true);
			this.dispose();
		}));
		center.add(makeEventButton("Badminton 🏸",e ->{
			if(jdbchelper.curUser.getName().equals("admin"))   new AdminPartiTeam("BADMINTON").setVisible(true);
			else {
			new BadmintonForm("BADMINTON",this).setVisible(true);
			this.dispose();}
		}));
		center.add(makeEventButton("Rugby 🏈",e -> {
			if(jdbchelper.curUser.getName().equals("admin"))   new AdminPartiTeam("RUGBY").setVisible(true);
			else {
			new KBRDialogueBox("RUGBY",this).setVisible(true);
			this.dispose();}
		}));

		JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
		JButton back = new JButton("Back");
		back.addActionListener(e -> {
			new Participation().setVisible(true);
			dispose();
		});
		bottom.add(back);
		root.add(bottom, BorderLayout.SOUTH);
	}

	private JButton makeEventButton(String title,ActionListener e) {
		JButton b = new JButton(title);
		b.setFont(new Font("SansSerif", Font.BOLD, 16));
		b.setFocusPainted(false);
		b.setBackground(new Color(220, 240, 255));
		b.setOpaque(true);
		b.addActionListener(e);
		return b;
	}


}

