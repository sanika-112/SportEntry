package com.swappy.sp;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Participation extends JFrame {
    public Participation() {
        setTitle("PARTICIPATION");
        setSize(560, 720);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        root.setBackground(new Color(250, 245, 240));
        setContentPane(root);

        JLabel title = new JLabel("Register for Events", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        root.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        root.add(center, BorderLayout.CENTER);

        center.add(Box.createVerticalStrut(12));
        center.add(createLargeButton("Individual Category", e -> {
            this.dispose();
        	new Individual().setVisible(true);
        }) );

        center.add(Box.createVerticalStrut(24));
        center.add(createLargeButton("Team Category", e -> {
        	if (jdbchelper.curUser == null) {
    			new Login().setVisible(true);
        	}
        	else {
        		this.dispose();
            new Team().setVisible(true);
            }
        }));

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 12));
        footer.setOpaque(false);
        footer.add(createAccentButton("UPDATE", e -> {new Update().setVisible(true); dispose(); }));
        footer.add(createAccentButton("EVENTS", e -> {
        
        	if (jdbchelper.curUser == null) {
        		this.dispose();
        		Event ev = new Event();
    			ev.setVisible(true);
    			
			}
        	else if(jdbchelper.curUser.getName().equals("admin")) {
        		this.dispose();
			EventAd ev = new EventAd();
			ev.setVisible(true);
			}
        	else {this.dispose();
        		Event ev = new Event();
    			ev.setVisible(true);
    			
        	}
        
		 }));
        
        
        footer.add(createAccentButton("PROFILE", e -> {
            if (jdbchelper.curUser == null) new Login().setVisible(true);
            else if(jdbchelper.curUser.getName().equals("admin")) {this.dispose(); new AdminProfile().setVisible(true);  }
            else {this.dispose(); new Profile().setVisible(true); }
        }));
        root.add(footer, BorderLayout.SOUTH);
    }

    private JButton createLargeButton(String text, java.awt.event.ActionListener action) {
        JButton b = new JButton(text);
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.setPreferredSize(new Dimension(380, 90));
        b.setMaximumSize(new Dimension(420, 90));
        b.setFont(new Font("SansSerif", Font.BOLD, 18));
        b.setFocusPainted(false);
        b.setBackground(new Color(235, 245, 255));
        b.setOpaque(true);
        if (action != null) b.addActionListener(action);
        return b;
    }

    private JButton createAccentButton(String text, java.awt.event.ActionListener action) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setPreferredSize(new Dimension(140, 44));
        b.setBackground(new Color(200, 230, 255));
        b.setOpaque(true);
        if (action != null) b.addActionListener(action);
        return b;
    }
}








