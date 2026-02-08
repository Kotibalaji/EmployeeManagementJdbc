package com.kodnest.Employeemanagement.JDBCjframe;


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
import java.awt.event.ActionEvent;

public class AddEmployee extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField n1;
	private JTextField n2;
	private JTextField n3;
	private JTextField n4;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Index ind = new Index();
					ind.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public AddEmployee() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		n1 = new JTextField();
		n1.setBounds(197, 43, 96, 18);
		contentPane.add(n1);
		n1.setColumns(10);
		
		n2 = new JTextField();
		n2.setBounds(197, 85, 96, 18);
		contentPane.add(n2);
		n2.setColumns(10);
		
		n3 = new JTextField();
		n3.setBounds(197, 120, 96, 18);
		contentPane.add(n3);
		n3.setColumns(10);
		
		n4 = new JTextField();
		n4.setBounds(197, 158, 96, 18);
		contentPane.add(n4);
		n4.setColumns(10);
		
		JButton btnNewButton = new JButton("Add Employee");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Connection con = null;
				PreparedStatement ps = null;
				Scanner sc = new Scanner(System.in);
				String dpath = "com.mysql.cj.jdbc.Driver";
				String url = "jdbc:mysql://localhost:3306/kodnest3";
				String user = "root";
				String password = "KotiBalaji@28";
				String sql = "insert into employee values(?,?,?,?)";
				try {
					Class.forName(dpath);
					con = DriverManager.getConnection(url, user, password);
					ps = con.prepareStatement(sql);
					String number1 = n1.getText();
					String name = n2.getText();
					String gender = n3.getText();
					String number4 = n4.getText();
			
					int id = Integer.parseInt(number1);
					int salary = Integer.parseInt(number4);
					
					ps.setInt(1, id);
					ps.setString(2, name);
					ps.setString(3, gender);
					ps.setInt(4, salary);
					
					int nora = ps.executeUpdate();
					
					JOptionPane.showMessageDialog(null, "Employee Added Successfully!");
//					Popup p = new Popup();
//					p.setVisible(true);
				} catch(Exception e1) {
					e1.printStackTrace();
				} finally {
					try {
						if (ps!=null) ps.close();
						if (con!=null) con.close();
						if (sc!=null) sc.close();
					} catch(Exception e1) {
						e1.printStackTrace();
					}
				}

			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnNewButton.setBackground(Color.GREEN);
		btnNewButton.setForeground(Color.BLACK);
		btnNewButton.setBounds(153, 205, 140, 20);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel = new JLabel("ADD EMPLOYEE");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel.setBackground(Color.BLUE);
		lblNewLabel.setBounds(134, 10, 132, 23);
		contentPane.add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("ENTER  ID");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_1.setBounds(59, 45, 103, 12);
		contentPane.add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("ENTER  NAME");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_2.setBounds(59, 85, 103, 12);
		contentPane.add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("ENTER  GENDER");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_3.setBounds(59, 123, 103, 12);
		contentPane.add(lblNewLabel_3);
		
		lblNewLabel_4 = new JLabel("ENTER  SALARY");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_4.setBounds(59, 161, 103, 12);
		contentPane.add(lblNewLabel_4);
		
		btnNewButton_1 = new JButton("BACK");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Index id = new Index();
				id.setVisible(true);
				dispose();
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton_1.setForeground(Color.BLACK);
		btnNewButton_1.setBackground(Color.CYAN);
		btnNewButton_1.setBounds(321, 233, 84, 20);
		contentPane.add(btnNewButton_1);

	}

}