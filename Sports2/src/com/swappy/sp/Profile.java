package com.swappy.sp;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Profile extends JFrame {
    public Profile() {
        setTitle("PROFILE");
        setSize(600, 760);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        root.setBackground(new Color(250,245,240));
        setContentPane(root);

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        JLabel title = new JLabel("Profile", SwingConstants.LEFT);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        top.add(title, BorderLayout.WEST);

        JButton logoutBtn = new JButton("LOGOUT");
        logoutBtn.addActionListener(e -> {
            jdbchelper.logOut();
            dispose();
            new Update().setVisible(true);
        });
        top.add(logoutBtn, BorderLayout.EAST);
        root.add(top, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        root.add(center, BorderLayout.CENTER);

        Font infoFont = new Font("SansSerif", Font.BOLD, 16);
        center.add(createInfoLabel("Name: " + (jdbchelper.curUser!=null?jdbchelper.curUser.getName():"-"), infoFont));
        center.add(createInfoLabel("PRN: " + (jdbchelper.curUser!=null?jdbchelper.curUser.getPrn():"-"), infoFont));
        center.add(createInfoLabel("Gender: " + (jdbchelper.curUser!=null?jdbchelper.curUser.getGender():"-"), infoFont));
        center.add(createInfoLabel("Department: " + (jdbchelper.curUser!=null?jdbchelper.curUser.getDept():"-"), infoFont));
        center.add(createInfoLabel("Email: " + (jdbchelper.curUser!=null?jdbchelper.curUser.getEmail():"-"), infoFont));

        center.add(Box.createVerticalStrut(10));
        center.add(sectionLabel("Events Participated:"));

        Object[] columns = { "Sr", "Event Name" };
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        JTable participationTable = new JTable(tableModel);
        participationTable.setRowHeight(24);

        List<String> list = jdbchelper.getAllEvents();
        int i = 1;
        for (String EV_name : list) tableModel.addRow(new Object[]{i++, EV_name});

        JScrollPane sp = new JScrollPane(participationTable);
        sp.setPreferredSize(new Dimension(540, 120));
        center.add(sp);

        center.add(Box.createVerticalStrut(12));
        center.add(sectionLabel("Events Won:"));

        Object[] wonColumns = { "Event Name", "Position" };
        DefaultTableModel wonModel = new DefaultTableModel(wonColumns, 0);
        JTable wonTable = new JTable(wonModel);

        List<String[]> wonList = jdbchelper.getAllEventsWon();
        for (String[] w : wonList) wonModel.addRow(new Object[]{w[0], w[1]});

        JScrollPane sp2 = new JScrollPane(wonTable);
        sp2.setPreferredSize(new Dimension(540, 120));
        center.add(sp2);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 12));
        footer.setOpaque(false);
        footer.add(createAccentButton("UPDATE", e -> {new Update().setVisible(true); dispose();}));
        footer.add(createAccentButton("PARTICIPATION", e -> { new Participation().setVisible(true); dispose(); }));
        footer.add(createAccentButton("EVENT", e -> { new Event().setVisible(true); dispose(); }));
        root.add(footer, BorderLayout.SOUTH);
    }

    private JLabel createInfoLabel(String text, Font f) {
        JLabel l = new JLabel(text);
        l.setFont(f);
        l.setBorder(BorderFactory.createEmptyBorder(6,0,6,0));
        return l;
    }

    private JLabel sectionLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 16));
        l.setBorder(BorderFactory.createEmptyBorder(8,0,8,0));
        return l;
    }

    private JButton createAccentButton(String text, java.awt.event.ActionListener action) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setPreferredSize(new Dimension(150, 44));
        b.setBackground(new Color(200, 230, 255));
        b.setOpaque(true);
        b.addActionListener(action);
        return b;
    }
}