package com.swappy.sp;

import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class EventAd extends JFrame {
    private JLabel occured;
    private DefaultTableModel tableModel;
    private JTable ocuuredTable;
    private JScrollPane occuredTableScrollPane;
    
    private JLabel remaining;
    private DefaultTableModel tableModel2;
    private JTable remainingTable;
    private JScrollPane remainingTableScrollPane;
    private JButton updateBtn;
    private JButton participationBtn;
    private JButton profileBtn;
    private JButton winnerBtn;
    private JButton makeOcurredButton;


    public EventAd() {
        this.setTitle("EVENT");
        this.setSize(530, 700);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLayout(null);
		setLocationRelativeTo(null);

        occured = new JLabel("Occurred Events");
        occured.setBounds(30, 20, 200, 30);
        this.add(occured);

        Object[] columns = { "Sr", "Event Name" };
        tableModel = new DefaultTableModel(columns, 0);
        ocuuredTable = new JTable(tableModel);

        List<Evnt> list = jdbchelper.getEvents("ocurred");
        tableModel.setRowCount(0);
        int i = 1;
        for (Evnt EV_name : list) {
            Object[] row = { i++, EV_name.getName() };
            tableModel.addRow(row);
        }

        occuredTableScrollPane = new JScrollPane(ocuuredTable);
        occuredTableScrollPane.setBounds(30, 60, 460, 150);
        this.add(occuredTableScrollPane);
        
        winnerBtn=new JButton("See Winners");
        winnerBtn.setBounds(180, 260, 150, 50);
        this.add(winnerBtn);
        
        
        remaining = new JLabel("Upcoming Events");
        remaining.setBounds(30, 320, 200, 30); 
        this.add(remaining);

        Object[] columns1 = { "Event Name","Date","Time"  };
        tableModel2 = new DefaultTableModel(columns1, 0);
        remainingTable = new JTable(tableModel2);

        List<Evnt> list1 = jdbchelper.getEvents("remaining");
        tableModel2.setRowCount(0);

        for (Evnt EV_name : list1) {
            Object[] row = { EV_name.getName(),EV_name.getDate(),EV_name.getTime() };
            tableModel2.addRow(row);
        }

        remainingTableScrollPane = new JScrollPane(remainingTable);
        remainingTableScrollPane.setBounds(30, 350, 460, 150); 
        this.add(remainingTableScrollPane);

        makeOcurredButton = new JButton("Make Ocurred");
        makeOcurredButton.setBounds(180, 530, 150, 50);
        this.add(makeOcurredButton);
        
        updateBtn = new JButton("UPDATE");
        updateBtn.setBounds(30, 600, 150, 50);
        this.add(updateBtn);

        participationBtn = new JButton("PARTICIPATION");
        participationBtn.setBounds(190, 600, 150, 50);
        this.add(participationBtn);

        profileBtn = new JButton("PROFILE");
        profileBtn.setBounds(350, 600, 140, 50);
        this.add(profileBtn);

        updateBtn.addActionListener((e) -> {
            Update up = new Update();
            up.setVisible(true);
            this.dispose();
        });

        profileBtn.addActionListener((e) -> {
            if (jdbchelper.curUser == null) {
                Login lg = new Login();
                lg.setVisible(true);
            } else {
                AdminProfile pf = new AdminProfile();
                pf.setVisible(true);
                this.dispose();
            }
        });

        participationBtn.addActionListener((e) -> {
            Participation pt = new Participation();
            pt.setVisible(true);
            this.dispose();
        });
        
        winnerBtn.addActionListener((e) -> {
			int rowIndex = ocuuredTable.getSelectedRow();
			if(rowIndex == -1) {
				JOptionPane.showMessageDialog(this, "First select the event from table");
				return;
			}
			String ev_name = (String)tableModel.getValueAt(rowIndex, 1);
			Result result= new Result(jdbchelper.showWinner(ev_name)) ;
			result.setVisible(true);
		});
        
        makeOcurredButton.addActionListener((e) -> {
			int rowIndex = remainingTable.getSelectedRow();
			if(rowIndex == -1) {
				JOptionPane.showMessageDialog(this, "First select the event from table");
				return;
			}
			String ev_name = (String)tableModel2.getValueAt(rowIndex, 0);
			MakeOcurred mk = new MakeOcurred(ev_name);
			mk.setVisible(true);
			
		});

    }
}
