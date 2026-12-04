package com.swappy.sp;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Login extends JFrame {
    public Login() {
        setTitle("Account");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(520, 480);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(new EmptyBorder(16, 16, 16, 16));
        root.setBackground(new Color(255, 250, 240));
        setContentPane(root);

        JLabel title = new JLabel("Welcome", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setBorder(new EmptyBorder(8, 8, 16, 8));
        root.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        root.add(center, BorderLayout.CENTER);

        center.add(createBigButton("Log In", e -> {
            LoginDialog lgd = new LoginDialog(this);
            lgd.setModal(true);
            lgd.setVisible(true);
        }));

        center.add(Box.createVerticalStrut(20));

        center.add(createBigButton("Sign Up", e -> {
            SignUpDialog sgd = new SignUpDialog(this);
            sgd.setModal(true);
            sgd.setVisible(true);
        }));

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.setOpaque(false);
        JButton back = new JButton("Back");
        back.addActionListener(e -> dispose());
        bottom.add(back);
        root.add(bottom, BorderLayout.SOUTH);
    }

    private JButton createBigButton(String text, java.awt.event.ActionListener action) {
        JButton b = new JButton(text);
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.setPreferredSize(new Dimension(360, 110));
        b.setMaximumSize(new Dimension(360, 110));
        b.setFont(new Font("SansSerif", Font.BOLD, 18));
        b.setFocusPainted(false);
        b.setBackground(new Color(220, 240, 255));
        b.setOpaque(true);
        b.addActionListener(action);
        return b;
    }
}
