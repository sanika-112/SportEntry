package com.swappy.sp;

import java.awt.*;
import javax.swing.*;

public class Form extends JDialog {
    public Form(String ev_name) {
        setTitle("Registration");
        setSize(420, 220);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel info = new JLabel("Register for: " + ev_name, SwingConstants.CENTER);
        info.setFont(new Font("SansSerif", Font.BOLD, 16));
        info.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        add(info, BorderLayout.NORTH);

        JButton submit = new JButton("Submit");
        submit.addActionListener(e -> {
            jdbchelper.addPartiInd(ev_name, jdbchelper.curUser.getGender());
            dispose();
        });

        JPanel p = new JPanel();
        p.add(submit);
        add(p, BorderLayout.CENTER);
    }
}
