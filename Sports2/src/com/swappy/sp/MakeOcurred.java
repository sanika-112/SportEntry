package com.swappy.sp;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class MakeOcurred extends JDialog {
	private JLabel firstJLabel;
	private JLabel secondJLabel;
	private JLabel thirdJLabel;
	private JButton submitButton;
	
	public MakeOcurred(String ev_name) {
		 this.setTitle("Make Ocurred");
	        this.setSize(500, 350);
	        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
	        this.setLayout(null);
	        this.setLocationRelativeTo(null);
	        String list []=new String [20];
	       if(ev_name.equals("KABADDI") || ev_name.equals("CRICKET")||ev_name.equals("BASKETBALL")
	    		   ||ev_name.equals("FOOTBALL")||ev_name.equals("BADMINTON")||ev_name.equals("RUGBY")) {
	    	List<String []>   list1=jdbchelper.getAllTeamparticipants(ev_name, "male");
	    	int i=0;
	    	for(String [] list2:list1) {
	    		list[i++]=list2[0];
	    	}
	       }
	       else list =jdbchelper.getParticipants(ev_name);
	        
	        firstJLabel=new JLabel("1st Rank : ");
	        firstJLabel.setBounds(30, 30, 100, 30);
	        this.add(firstJLabel);
	        
	        JComboBox<String> participantComboBox = new JComboBox<>(list);
	        participantComboBox.setBounds(150, 30, 180, 30);
	        this.add(participantComboBox);
	        
	        secondJLabel=new JLabel("2nd Rank : ");
	        secondJLabel.setBounds(30, 80, 100, 30);
	        this.add(secondJLabel);
	        
	        JComboBox<String> participantComboBox2 = new JComboBox<>(list);
	        participantComboBox2.setBounds(150, 80, 180, 30);
	        this.add(participantComboBox2);
	        
	        thirdJLabel=new JLabel("3rd Rank : ");
	        thirdJLabel.setBounds(30, 130, 100, 30);
	        this.add(thirdJLabel);
	        
	        JComboBox<String> participantComboBox3 = new JComboBox<>(list);
	        participantComboBox3.setBounds(150, 130, 180, 30);
	        this.add(participantComboBox3);
	        
	        
	        submitButton=new JButton("Submit");
	        submitButton.setBounds(200, 190, 100, 50);
	        this.add(submitButton);
	        
	        
	        submitButton.addActionListener(e ->{
	            String selectedPrn = (String) participantComboBox.getSelectedItem();
	            jdbchelper.setWinner(ev_name, selectedPrn, "1");
	            
	            String selectedPrn1 = (String) participantComboBox2.getSelectedItem();
	            jdbchelper.setWinner(ev_name, selectedPrn1, "2");
	            
	            String selectedPrn2 = (String) participantComboBox3.getSelectedItem();
	            jdbchelper.setWinner(ev_name, selectedPrn2, "3");
	            
				JOptionPane.showMessageDialog(this, "Succesful");
				
				dispose();
				EventAd ev =new EventAd();
				ev.setVisible(true);

	        });
	        
	
	}

}
