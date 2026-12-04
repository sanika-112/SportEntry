package com.swappy.sp;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Update extends JFrame {

    public Update() {
        setTitle("UPDATES");
        setSize(500, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(255, 245, 230));
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("UPDATES", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        add(title, BorderLayout.NORTH);

        JPanel updatesPanel = new JPanel();
        updatesPanel.setLayout(new BoxLayout(updatesPanel, BoxLayout.Y_AXIS));
        updatesPanel.setBackground(new Color(255, 245, 230));

        List<String>updates =jdbchelper.getUpdates();

        if (updates.isEmpty()) {
            JLabel noData = new JLabel("No updates available.", SwingConstants.CENTER);
            noData.setFont(new Font("Arial", Font.PLAIN, 16));
            updatesPanel.add(noData);
        } else {
            for (String text : updates) {
                JPanel card = createUpdateCard(text);
                updatesPanel.add(card);
            }
        }

        JScrollPane scrollPane = new JScrollPane(updatesPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);

        JPanel navPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        navPanel.setBackground(new Color(255, 245, 230));
        navPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JButton participationBtn = new JButton("PARTICIPATION");
        participationBtn.setBackground(new Color(173, 216, 230));
        participationBtn.setFont(new Font("Arial", Font.BOLD, 12));

        JButton eventsBtn = new JButton("EVENTS");
        eventsBtn.setBackground(new Color(255, 182, 193));
        eventsBtn.setFont(new Font("Arial", Font.BOLD, 12));

        JButton profileBtn = new JButton("PROFILE");
        profileBtn.setBackground(new Color(144, 238, 144));
        profileBtn.setFont(new Font("Arial", Font.BOLD, 12));

        navPanel.add(participationBtn);
        navPanel.add(eventsBtn);
        navPanel.add(profileBtn);

        add(navPanel, BorderLayout.SOUTH);
        participationBtn.addActionListener((e) -> {
			Participation pt = new Participation();
			pt.setVisible(true);
			dispose();
		});

        eventsBtn.addActionListener((e) -> {
        	if (jdbchelper.curUser == null) {
        		Event ev = new Event();
    			ev.setVisible(true);
    			dispose();
			}
        	else if(jdbchelper.curUser.getName().equals("admin")) {
			EventAd ev = new EventAd();
			ev.setVisible(true);
			dispose();}
        	else {
        		Event ev = new Event();
    			ev.setVisible(true);
    			dispose();
        	}
		});

        profileBtn.addActionListener((e) -> {
			if (jdbchelper.curUser == null) {
				Login lg = new Login();
				lg.setVisible(true);
			} else if(jdbchelper.curUser.getName().equals("admin")){
				AdminProfile pf = new AdminProfile();
				pf.setVisible(true);
				dispose();
			}
			 else {new Profile().setVisible(true); this.dispose();}
		});
        participationBtn.addActionListener((e) -> {
			Participation pt = new Participation();
			pt.setVisible(true);
			dispose();
		});    }



    private JPanel createUpdateCard(String text) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel label = new JLabel("<html>" + text + "</html>");
        label.setFont(new Font("Arial", Font.PLAIN, 15));
        label.setForeground(Color.DARK_GRAY);
        card.add(label, BorderLayout.CENTER);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBackground(new Color(240, 248, 255));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBackground(Color.WHITE);
            }
        });

        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        return card;
    }

//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(Update::new);
//    }
}