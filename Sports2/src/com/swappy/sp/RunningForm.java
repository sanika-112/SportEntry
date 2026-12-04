package com.swappy.sp;

import java.awt.*;
import javax.swing.*;

public class RunningForm extends JDialog {
    public RunningForm() {
        setTitle("Running Registration");
        setSize(420, 220);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel center = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 20));
        add(center, BorderLayout.CENTER);

        center.add(new JLabel("Category:"));
        JComboBox<String> combo = new JComboBox<>(new String[] { "100m", "200m", "500m" });
        center.add(combo);

        JButton submit = new JButton("Submit");
        submit.addActionListener(e -> {
        	 
        	 
            String selectedCategory = (String) combo.getSelectedItem();
            String eventName = "Running-" + selectedCategory;
            if(jdbchelper.curUser.getName().equals("admin")) {
    			new adminParti(eventName).setVisible(true);
    			this.dispose();
    		}else {
            if (!jdbchelper.checkParti(eventName)) {
                jdbchelper.addPartiInd(eventName, jdbchelper.curUser.getGender());
            } else {
                JOptionPane.showMessageDialog(this, "You have already participated in this event");
            }
            dispose();
        }});
        add(submit, BorderLayout.SOUTH);
    }
}
