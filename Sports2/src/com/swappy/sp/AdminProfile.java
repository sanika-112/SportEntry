package com.swappy.sp;

import java.awt.*;
import javax.swing.*;

public class AdminProfile extends JFrame {
    public AdminProfile() {
        setTitle("PROFILE");
        setSize(500, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // =============== Root Panel ===============
        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        root.setBackground(new Color(245, 245, 250));
        setContentPane(root);

        // =============== Top Bar ===============
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel title = new JLabel("Admin Profile", SwingConstants.LEFT);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(new Color(40, 40, 90));
        top.add(title, BorderLayout.WEST);

        JButton logoutBtn = new JButton("LOGOUT");
        logoutBtn.setBackground(new Color(255, 100, 100));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        logoutBtn.addActionListener(e -> {
            jdbchelper.logOut();
            dispose();
            new Update().setVisible(true);
        });
        top.add(logoutBtn, BorderLayout.EAST);
        root.add(top, BorderLayout.NORTH);

        // =============== User Info Section ===============
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        root.add(center, BorderLayout.CENTER);

        Font infoFont = new Font("SansSerif", Font.BOLD, 16);

        center.add(createInfoLabel("Name: " + getValue(jdbchelper.curUser != null ? jdbchelper.curUser.getName() : "-"), infoFont));
        center.add(createInfoLabel("PRN: " + getValue(jdbchelper.curUser != null ? jdbchelper.curUser.getPrn() : "-"), infoFont));
        center.add(createInfoLabel("Gender: " + getValue(jdbchelper.curUser != null ? jdbchelper.curUser.getGender() : "-"), infoFont));
        center.add(createInfoLabel("Department: " + getValue(jdbchelper.curUser != null ? jdbchelper.curUser.getDept() : "-"), infoFont));
        center.add(createInfoLabel("Email: " + getValue(jdbchelper.curUser != null ? jdbchelper.curUser.getEmail() : "-"), infoFont));

        center.add(Box.createVerticalStrut(30));

        // =============== Buttons Footer ===============
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 12));
        footer.setOpaque(false);

        JButton updateBtn = createAccentButton("UPDATE", e -> {
            new Update().setVisible(true);
            dispose();
        });
        JButton participationBtn = createAccentButton("PARTICIPATION", e -> {
            new Participation().setVisible(true);
            dispose();
        });
        JButton eventBtn = createAccentButton("EVENT", e -> {
            new EventAd().setVisible(true);
            dispose();
        });

        footer.add(updateBtn);
        footer.add(participationBtn);
        footer.add(eventBtn);
        root.add(footer, BorderLayout.SOUTH);
    }

    // ---------- Helper methods ----------
    private JLabel createInfoLabel(String text, Font f) {
        JLabel label = new JLabel(text);
        label.setFont(f);
        label.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        return label;
    }

    private JButton createAccentButton(String text, java.awt.event.ActionListener action) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(140, 42));
        btn.setBackground(new Color(200, 220, 255));
        btn.setOpaque(true);
        btn.addActionListener(action);
        return btn;
    }

    private String getValue(String val) {
        return (val == null || val.isEmpty()) ? "-" : val;
    }

    
}
