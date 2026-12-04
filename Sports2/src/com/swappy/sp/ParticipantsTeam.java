package com.swappy.sp;

import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ParticipantsTeam extends JFrame {
    private JLabel winnerLabel;
    private DefaultTableModel tableModel;
    private JTable winnerTable;
    private JScrollPane winnerTableScrollPane;
    private JButton closeButton;
    private JButton viewMembersButton;

    public ParticipantsTeam(String ev_name, String gender) {
        this.setTitle("Participants");
        this.setSize(500, 350);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setLocationRelativeTo(null);

        winnerLabel = new JLabel("Participants :");
        winnerLabel.setBounds(30, 20, 200, 30);
        this.add(winnerLabel);

        Object[] columns = {"Name", "Department"};
        tableModel = new DefaultTableModel(columns, 0);
        winnerTable = new JTable(tableModel);

        tableModel.setRowCount(0);
        List<String[]> arr = jdbchelper.getAllTeamparticipants(ev_name, gender);
        for (String[] EV_name : arr) {
            Object[] row = {EV_name[0], EV_name[1]};
            tableModel.addRow(row);
        }

        winnerTableScrollPane = new JScrollPane(winnerTable);
        winnerTableScrollPane.setBounds(30, 60, 420, 150);
        this.add(winnerTableScrollPane);

        // New button: View Members
        viewMembersButton = new JButton("See Members");
        viewMembersButton.setBounds(120, 230, 120, 30);
        this.add(viewMembersButton);

        // Close button position changed
        closeButton = new JButton("Close");
        closeButton.setBounds(260, 230, 100, 30);
        this.add(closeButton);

        closeButton.addActionListener(e -> this.dispose());
        viewMembersButton.addActionListener(e->{
        	int rowIndex = winnerTable.getSelectedRow();
			if(rowIndex == -1) {
				JOptionPane.showMessageDialog(this, "First select the Team from table");
				return;
			}
			String teamName = (String)tableModel.getValueAt(rowIndex, 0);
			new TeamMembers(teamName).setVisible(true);
			       });
    }
}