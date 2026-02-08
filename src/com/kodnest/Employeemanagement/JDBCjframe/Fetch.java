package com.kodnest.Employeemanagement.JDBCjframe;


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import java.awt.Insets;

public class Fetch extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField n;
	private JTextArea result;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Fetch frame = new Fetch();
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
	public Fetch() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setForeground(Color.PINK);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("FETCH EMPLOYEE");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel.setForeground(Color.BLACK);
		lblNewLabel.setBounds(134, 10, 158, 33);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("ENTER ID:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_1.setForeground(Color.DARK_GRAY);
		lblNewLabel_1.setBounds(103, 53, 67, 27);
		contentPane.add(lblNewLabel_1);
		
		n = new JTextField();
		n.setBounds(196, 58, 96, 18);
		contentPane.add(n);
		n.setColumns(10);
		
		JButton btnNewButton = new JButton("Fetch");
		btnNewButton.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				Connection con = null;
				PreparedStatement ps = null;
				ResultSet rs = null;
				String dpath = "com.mysql.cj.jdbc.Driver";
				String url = "jdbc:mysql://localhost:3306/kodnest3";
				String user = "root";
				String password = "KotiBalaji@28";
				String sql = "Select * from employee where id = ?";
				try {
					Class.forName(dpath);
					con = DriverManager.getConnection(url, user, password);
					ps = con.prepareStatement(sql);
					String number = n.getText();
					int uid = Integer.parseInt(number);
					ps.setInt(1, uid);
					rs = ps.executeQuery();

					result.setText("");   // clear old text

					if (rs.next()) {
					    result.append("ID: " + rs.getInt(1) + "\n");
					    result.append("Name: " + rs.getString(2) + "\n");
					    result.append("Gender: " + rs.getString(3) + "\n");
					    result.append("Salary: " + rs.getInt(4));
					    result.setCaretPosition(0); // keeps text at top
					} else {
					    result.setText("No record found for ID: "+uid);
					}


				} catch(Exception e1) {
					e1.printStackTrace();
				} finally {
					try {
						if (rs!=null) rs.close();
						if (ps!=null) ps.close();
						if (con!=null) con.close();
					} catch(Exception e1) {
						e1.printStackTrace();
					}
				}
			}
		});
		btnNewButton.setBackground(Color.BLACK);
		btnNewButton.setForeground(Color.CYAN);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton.setBounds(156, 90, 84, 20);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("BACK");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Index i = new Index();
				i.setVisible(true);
				dispose();
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton_1.setForeground(Color.BLACK);
		btnNewButton_1.setBackground(Color.CYAN);
		btnNewButton_1.setBounds(342, 231, 84, 20);
		contentPane.add(btnNewButton_1);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(42, 115, 329, 106);
		contentPane.add(scrollPane);
		
		result = new JTextArea();
		result.setBounds(42, 115, 327, 104);
		contentPane.add(result);
		result.setWrapStyleWord(true);
		result.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		result.setMargin(new Insets(5, 5, 5, 5));
		result.setLineWrap(true);
		result.setEditable(false);

	}
}