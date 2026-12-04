package com.swappy.sp;

import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Participants  extends JFrame{
	   private JLabel winnerLabel;
	    private DefaultTableModel tableModel;
	    private JTable winnerTable;
	    private JScrollPane winnerTableScrollPane;
	    private JButton closeButton;
	    
	public Participants(String ev_name,String gender) {
		 this.setTitle("Participants");
	        this.setSize(500, 350);
	        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
	        this.setLayout(null);
	        this.setLocationRelativeTo(null);
	        
	        winnerLabel = new JLabel("Participants :");
	        winnerLabel.setBounds(30, 20, 200, 30);
	        this.add(winnerLabel);
	        
	        Object[] columns = {"prn", "Name","Department"};
	        tableModel = new DefaultTableModel(columns, 0);
	        winnerTable = new JTable(tableModel);
	        
	       
	        tableModel.setRowCount(0);
	        List <String []> arr =jdbchelper.getAllparticipants(ev_name, gender);
	        int i = 1;
	        for (String [] EV_name : arr) {
	            Object[] row = {EV_name[0],EV_name[1],EV_name[2] };
	            tableModel.addRow(row);
	        }

	        winnerTableScrollPane = new JScrollPane(winnerTable);
	        winnerTableScrollPane.setBounds(30, 60, 420, 150);
	        this.add(winnerTableScrollPane);
	        
	        closeButton=new JButton("Close");
	        closeButton.setBounds(200, 230, 100, 30);
	        this.add(closeButton);
	        
	        closeButton.addActionListener(e-> this.dispose());
	
	
	
	}

}
