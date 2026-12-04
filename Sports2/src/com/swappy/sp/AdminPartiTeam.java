package com.swappy.sp;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class AdminPartiTeam extends JFrame {
    public AdminPartiTeam(String ev_name) {
        setTitle("PARTICIPANTS");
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

        center.add(Box.createVerticalStrut(50)); 

        center.add(createLargeButton("Male Participants", e -> {
            new ParticipantsTeam(ev_name,"male").setVisible(true);
        }));

        center.add(Box.createVerticalStrut(40)); 

        center.add(createLargeButton("Female Participants", e -> {
            new ParticipantsTeam(ev_name,"female").setVisible(true);
        }));

        center.add(Box.createVerticalGlue()); 

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        backButton.setBackground(new Color(255, 220, 220));
        backButton.setFocusPainted(false);
        backButton.addActionListener(e -> {
        
        	dispose();}); 
        bottom.add(backButton);
        root.add(bottom, BorderLayout.SOUTH);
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
}

//AdminPartiTeam