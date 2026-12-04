package com.swappy.sp;

import java.awt.Component;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.*;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class jdbchelper {
	private static final Component SignUpDialog = null;
	private static final Component LoginDialog = null;
	private static final Component Individual = null;
	private static final Component Event = null;
	private static final Component KBRDialogueBox = null;
	static User curUser = null;

	public static void signIn(String email, String passwd) {
		try (Connection con = DbUtil.getConnection()) {
			String sql = "SELECT * FROM user WHERE email=? AND password=?";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {
				stmt.setString(1, email);
				stmt.setString(2, passwd);
				try (ResultSet rs = stmt.executeQuery()) {
					if (rs.next()) {
						String name = rs.getString("name");
						String prn = rs.getString("prn");
						String gender = rs.getString("gender");
						String dept = rs.getString("dept");
						int count = rs.getInt("count");
						curUser = new User(email, passwd, prn, name, gender, dept, count);
						JOptionPane.showMessageDialog(LoginDialog, "Login Succesfull ");

					} else {
						JOptionPane.showMessageDialog(LoginDialog, "No user found");
						curUser = null;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static boolean checkParti(String EV_name) {
		try (Connection con = DbUtil.getConnection()) {
			String sql = "SELECT * FROM participationind WHERE prn=? AND EV_name=?";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {
				stmt.setString(1, curUser.getPrn());
				stmt.setString(2, EV_name);
				try (ResultSet rs = stmt.executeQuery()) {
					if (rs.next()) {
						return true;

					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public static void signUp(String name, String prn, String gender, String dept, String email, String passwd) {

		try (Connection con = DbUtil.getConnection()) {
			String sql = "SELECT * FROM yd_member WHERE prn=?";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {
				stmt.setString(1, prn.toUpperCase());

				try (ResultSet rs = stmt.executeQuery()) {
					if (rs.next()) {
						JOptionPane.showMessageDialog(Individual, "Clear the YD first");
						return;
					}

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		try (Connection con = DbUtil.getConnection()) {
			String sql = "SELECT * FROM user WHERE prn=?";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {
				stmt.setString(1, prn.toUpperCase());

				try (ResultSet rs = stmt.executeQuery()) {
					if (rs.next()) {
						JOptionPane.showMessageDialog(SignUpDialog, "This prn is already used");
						return;
					}

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		try (Connection con = DbUtil.getConnection()) {

			String sql = "INSERT INTO user VALUES(?,?,?,?,?,?,0)";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {

				stmt.setString(1, name);
				stmt.setString(2, prn.toUpperCase());
				stmt.setString(3, email);
				stmt.setString(4, passwd);
				stmt.setString(5, dept);
				stmt.setString(6, gender);

				int count = stmt.executeUpdate();

//				System.out.println("User registered " + count);
				curUser = new User(email, passwd, prn.toUpperCase(), name, gender, dept, 0);
				JOptionPane.showMessageDialog(Individual, "Registration succesful"); // OK button

			}

		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

	}

	public static void addPartiInd(String name, String gender) {
		if (jdbchelper.curUser.getCount() >= 3) {
			JOptionPane.showMessageDialog(Individual, "You cant register anymore"); // OK button
			return;
		} else {
			try (Connection con = DbUtil.getConnection()) {

				String sql = "INSERT INTO participationind VALUES(?,?,?)";
				try (PreparedStatement stmt = con.prepareStatement(sql)) {

					stmt.setString(1, name);
					stmt.setString(2, curUser.getPrn());
					stmt.setString(3, gender);

					jdbchelper.curUser.setCount();
					int count = stmt.executeUpdate();
					JOptionPane.showMessageDialog(Individual, "Registration succesful");
				}

			} catch (SQLException e) {
				e.printStackTrace();
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			try (Connection con = DbUtil.getConnection()) {

				String sql = "UPDATE user SET count=? WHERE prn=?";
				try (PreparedStatement stmt = con.prepareStatement(sql)) {

					stmt.setInt(1, jdbchelper.curUser.getCount());
					stmt.setString(2, jdbchelper.curUser.getPrn());
					int updated = stmt.executeUpdate();

				}

			} catch (SQLException e) {
				e.printStackTrace();
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}

	}

	public static List<String> getAllEvents() {
		List<String> list = new ArrayList<>();
		try (Connection con = DbUtil.getConnection()) {
			String sql = "SELECT * FROM  participationind WHERE prn=? ";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {
				stmt.setString(1, curUser.getPrn());

				try (ResultSet rs = stmt.executeQuery()) {
					while (rs.next()) {
						String name = rs.getString("EV_name");

						list.add(name);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public static List<Evnt> getEvents(String status) {
		List<Evnt> list = new ArrayList<>();
		Evnt evnt;
		try (Connection con = DbUtil.getConnection()) {
			String sql = "SELECT * FROM  event WHERE status=? ";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {
				stmt.setString(1, status);

				try (ResultSet rs = stmt.executeQuery()) {
					while (rs.next()) {
						String name = rs.getString("EV_name");
						String date = rs.getDate("Date").toLocalDate().format(DateTimeFormatter.ofPattern("d-MMM"));
						String time = rs.getTime("Time").toLocalTime().format(DateTimeFormatter.ofPattern("hh:mm a"));

						evnt = new Evnt(name, date, time);

						list.add(evnt);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public static List<String[]> showWinner(String EV_name) {
		List<String[]> list = new ArrayList<>();

		String data[];
		int i = 0;
		try (Connection con = DbUtil.getConnection()) {
			String sql = "select u.name,u.dept,r.rank_position " + "from result r JOIN user u ON r.prn=u.prn"
					+ " WHERE r.EV_name=? ORDER BY r.rank_position; ";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {
				stmt.setString(1, EV_name);

				try (ResultSet rs = stmt.executeQuery()) {
					while (rs.next()) {
						data = new String[3];
						data[0] = rs.getString("name");
						data[1] = rs.getString("dept");
						data[2] = "" + rs.getInt("rank_position");
						list.add(data);
					}

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}

	public static void logOut() {
		curUser = null;
		return;

	}

	public static List<String[]> getAllEventsWon() {
		List<String[]> list = new ArrayList<>();
		String[] arr;
		try (Connection con = DbUtil.getConnection()) {
			String sql = "SELECT * FROM  result WHERE prn=? ";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {
				stmt.setString(1, curUser.getPrn());
				try (ResultSet rs = stmt.executeQuery()) {
					while (rs.next()) {
						arr = new String[2];

						arr[0] = rs.getString("EV_name");
						arr[1] = "" + rs.getInt("rank_position");

						list.add(arr);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	
	
	public static boolean teamParticipation(String prn[], String teamName, String sportName, String dept, String gender) {
	    boolean status = false;

	    try (Connection con = DbUtil.getConnection()) {

	        // 1️⃣ Check if team already registered for the same event
	        String checkTeam = "SELECT * FROM participationteam WHERE EV_name=? AND teamName=?";
	        try (PreparedStatement pst = con.prepareStatement(checkTeam)) {
	            pst.setString(1, sportName);
	            pst.setString(2, teamName);
	            try (ResultSet rs = pst.executeQuery()) {
	                if (rs.next()) {
	                    JOptionPane.showMessageDialog(null, "This team is already registered for this event!");
	                    return false;
	                }
	            }
	        }

	        // 2️⃣ Check if any player has already participated in this event
	        // Build dynamic IN clause based on number of players
	        StringBuilder sb = new StringBuilder(
	            "SELECT tm.prn " +
	            "FROM team_mem tm " +
	            "JOIN participationteam pt ON tm.teamName = pt.teamName " +
	            "WHERE pt.EV_name = ? AND tm.prn IN ("
	        );

	        for (int i = 0; i < prn.length; i++) {
	            sb.append("?");
	            if (i < prn.length - 1) sb.append(",");
	        }
	        sb.append(")");

	        try (PreparedStatement pst = con.prepareStatement(sb.toString())) {
	            pst.setString(1, sportName);
	            for (int i = 0; i < prn.length; i++) {
	                pst.setString(i + 2, prn[i]);
	            }

	            try (ResultSet rs = pst.executeQuery()) {
	                if (rs.next()) {
	                    JOptionPane.showMessageDialog(null, "Some players are already registered for this event!");
	                    return false;
	                }
	            }
	        }

	        // 3️⃣ Register team in `team`
	        String insertTeam = "INSERT INTO team (teamName, dept, gender) VALUES (?, ?, ?)";
	        try (PreparedStatement pst = con.prepareStatement(insertTeam)) {
	            pst.setString(1, teamName);
	            pst.setString(2, dept);
	            pst.setString(3, gender);
	            pst.executeUpdate();
	        }

	        // 4️⃣ Register members in `team_mem`
	        String insertMember = "INSERT INTO team_mem (teamName, prn) VALUES (?, ?)";
	        try (PreparedStatement pst = con.prepareStatement(insertMember)) {
	            for (String p : prn) {
	                pst.setString(1, teamName);
	                pst.setString(2, p);
	                pst.addBatch();
	            }
	            pst.executeBatch();
	        }

	        // 5️⃣ Register participation in `participationteam`
	        String insertParticipation = "INSERT INTO participationteam (EV_name, teamName) VALUES (?, ?)";
	        try (PreparedStatement pst = con.prepareStatement(insertParticipation)) {
	            pst.setString(1, sportName);
	            pst.setString(2, teamName);
	            pst.executeUpdate();
	        }

	        JOptionPane.showMessageDialog(null, "Team registered successfully!");

	    } catch (Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(null, "Error occurred: " + e.getMessage());
	    }
	    
	    return true;
	}
	
	public static List<String> getUpdates() {
		List<String> list = new ArrayList<>();
		try (Connection con = DbUtil.getConnection()) {
			String sql = "SELECT * FROM  updates"; 
			try (PreparedStatement stmt = con.prepareStatement(sql)) {

				try (ResultSet rs = stmt.executeQuery()) {
					while (rs.next()) {
						String notification = rs.getString("notification");

						list.add(notification);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public static String [] getParticipants(String ev_name) {
		String list []=new String [20];
		try (Connection con = DbUtil.getConnection()) {
			String sql = "SELECT * FROM  participationind where EV_name=?"; 
			try (PreparedStatement stmt = con.prepareStatement(sql)) {
				stmt.setString(1, ev_name);
				try (ResultSet rs = stmt.executeQuery()) {
					int i=0;
					while (rs.next()) {
						String prn = rs.getString("prn");
						list[i++]=prn;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	public static void setWinner(String ev_name, String prn,String rank) {

	
		try (Connection con = DbUtil.getConnection()) {

			String sql = "INSERT INTO result VALUES(?,?,?)";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {

				stmt.setString(1, ev_name);
				stmt.setString(2, prn);
				stmt.setString(3, rank);

				int count = stmt.executeUpdate();
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		try (Connection con = DbUtil.getConnection()) {

			String sql = "UPDATE event SET status=? WHERE EV_name=?";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {

				stmt.setString(1, "ocurred");
				stmt.setString(2, ev_name);
				int updated = stmt.executeUpdate();

			}

		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		
	}


}
	
	public static List<String[]> getAllparticipants(String ev_name,String gender) {
		List<String[]> list = new ArrayList<>();
		String[] arr;
		try (Connection con = DbUtil.getConnection()) {
			String sql = "SELECT * FROM USER WHERE prn IN (SELECT prn FROM  participationind WHERE EV_name=? and gender=?) ";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {
				stmt.setString(1, ev_name);
				stmt.setString(2, gender);
				
				try (ResultSet rs = stmt.executeQuery()) {
					while (rs.next()) {
						arr = new String[3];

						arr[0] = rs.getString("prn");
						arr[1] =  rs.getString("name");
						arr[2] =  rs.getString("dept");
						

						list.add(arr);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	public static List<String[]> getAllTeamparticipants(String ev_name,String gender) {
		List<String[]> list = new ArrayList<>();
		String[] arr;
		try (Connection con = DbUtil.getConnection()) {
			String sql = "SELECT p.teamName, t.dept\r\n"
					+ "FROM participationteam p\r\n"
					+ "JOIN team t ON p.teamName = t.teamName\r\n"
					+ "WHERE p.EV_name =? \r\n"
					+ "  AND t.gender =? ;\r\n"
					+ " ";
			try (PreparedStatement stmt = con.prepareStatement(sql)) {
				stmt.setString(1, ev_name);
				stmt.setString(2, gender);
				
				try (ResultSet rs = stmt.executeQuery()) {
					while (rs.next()) {
						arr = new String[2];

						arr[0] =  rs.getString("teamName");
						arr[1] =  rs.getString("dept");
						

						list.add(arr);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	

public static List<String[]> getAllTeamMembers(String teamName) {
	List<String[]> list = new ArrayList<>();
	String[] arr;
	try (Connection con = DbUtil.getConnection()) {
		String sql = "SELECT s.name, s.prn\r\n"
				+ "FROM team_mem tm\r\n"
				+ "JOIN user s ON tm.prn = s.prn\r\n"
				+ "WHERE tm.teamName = ?; ";
		try (PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1,teamName);
			
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					arr = new String[3];

					arr[0] = rs.getString("prn");
					arr[1] =  rs.getString("name");
					

					list.add(arr);
				}
			}
		}
	} catch (Exception e) {
		e.printStackTrace();
	}
	return list;
}
}