package com.kodnest.Employeemanagement.JDBCjframe;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;

public class UpdateEmployee extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField n;
	private JTextField n1;
	private JTextField n2;
	private JTextField n3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateEmployee frame = new UpdateEmployee();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public UpdateEmployee() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("UPDATE EMPLOYEE ");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel.setBounds(148, 10, 151, 29);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("ENTER ID: ");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_1.setBounds(79, 50, 81, 19);
		contentPane.add(lblNewLabel_1);
		
		n = new JTextField();
		n.setBounds(234, 49, 96, 20);
		contentPane.add(n);
		n.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("NEW NAME: ");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_2.setBounds(22, 91, 88, 19);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("NEW GENDER: ");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_3.setBounds(22, 138, 96, 19);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("NEW SALARY: ");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_4.setBounds(21, 186, 97, 19);
		contentPane.add(lblNewLabel_4);
		
		n1 = new JTextField();
		n1.setBounds(112, 92, 108, 19);
		contentPane.add(n1);
		n1.setColumns(10);
		
		n2 = new JTextField();
		n2.setBounds(112, 139, 108, 18);
		contentPane.add(n2);
		n2.setColumns(10);
		
		n3 = new JTextField();
		n3.setBounds(112, 187, 108, 18);
		contentPane.add(n3);
		n3.setColumns(10);
		
		JButton btnNewButton = new JButton("Update Name");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Connection con = null;
				PreparedStatement ps= null;
				String dpath = "com.mysql.cj.jdbc.Driver";
				String url = "jdbc:mysql://localhost:3306/kodnest3?user=root&password=KotiBalaji@28";
				String sql = "update employee set name=? where id=?";
				try {
					Class.forName(dpath);
					con = DriverManager.getConnection(url);
					ps = con.prepareStatement(sql);
					
					String name = n1.getText();
					String number = n.getText();
					int id = Integer.parseInt(number);
					ps.setString(1, name);
					ps.setInt(2, id);
					
					int nora = ps.executeUpdate();
					
					JOptionPane.showMessageDialog(null, "Employee Updated Successfully!");
					
				}
				catch(Exception e1) {
					e1.printStackTrace();
				} finally {
					try {
						if(con!=null) con.close();
						if(ps!=null) ps.close();
						
					}catch(Exception e1) {
						e1.printStackTrace();
					}
				}
			}
		});
		btnNewButton.setBackground(Color.PINK);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton.setBounds(261, 86, 126, 29);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Update Gender");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Connection con = null;
				PreparedStatement ps= null;
				String dpath = "com.mysql.cj.jdbc.Driver";
				String url = "jdbc:mysql://localhost:3306/kodnest3?user=root&password=KotiBalaji@28";
				String sql = "update employee set gender=? where id=?";
				try {
					Class.forName(dpath);
					con = DriverManager.getConnection(url);
					ps = con.prepareStatement(sql);
					
					String gender = n2.getText();
					String number = n.getText();
					int id = Integer.parseInt(number);
					ps.setString(1, gender);
					ps.setInt(2, id);
					
					int nora = ps.executeUpdate();
					
					JOptionPane.showMessageDialog(null, "Employee Updated Successfully!");					
				}
				catch(Exception e1) {
					e1.printStackTrace();
				} finally {
					try {
						if(con!=null) con.close();
						if(ps!=null) ps.close();
						
					}catch(Exception e1) {
						e1.printStackTrace();
					}
				}
			}
		});
		btnNewButton_1.setBackground(Color.ORANGE);
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton_1.setBounds(261, 133, 126, 29);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Update Salary");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Connection con = null;
				PreparedStatement ps= null;
				String dpath = "com.mysql.cj.jdbc.Driver";
				String url = "jdbc:mysql://localhost:3306/kodnest3?user=root&password=KotiBalaji@28";
				String sql = "update employee set salary=? where id=?";
				try {
					Class.forName(dpath);
					con = DriverManager.getConnection(url);
					ps = con.prepareStatement(sql);
					
					String number1 = n3.getText();
					String number2 = n.getText();
					int salary = Integer.parseInt(number1);
					int id = Integer.parseInt(number2);
					ps.setInt(1, salary);
					ps.setInt(2, id);
					
					int nora = ps.executeUpdate();
					JOptionPane.showMessageDialog(null, "Employee Updated Successfully!");
//					Popup2 p = new Popup2();
//					p.setVisible(true);
//					dispose();
					
				}
				catch(Exception e1) {
					e1.printStackTrace();
				} finally {
					try {
						if(con!=null) con.close();
						if(ps!=null) ps.close();
						
					}catch(Exception e1) {
						e1.printStackTrace();
					}
				}
			}
		});
		btnNewButton_2.setBackground(Color.YELLOW);
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton_2.setBounds(261, 186, 126, 29);
		contentPane.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("BACK");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Index i = new Index();
				i.setVisible(true);
				dispose();
			}
		});
		btnNewButton_3.setBackground(Color.CYAN);
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton_3.setBounds(342, 233, 84, 20);
		contentPane.add(btnNewButton_3);

	}

}