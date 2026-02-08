package com.kodnest.Employeemanagement.JDBCjframe;


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Index extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Index frame = new Index();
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
	public Index() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setForeground(Color.BLUE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
		lblNewLabel.setForeground(Color.BLACK);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel.setBounds(96, 22, 268, 24);
		contentPane.add(lblNewLabel);
		
		JButton btnNewButton = new JButton("FETCH EMPLOYEE ");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Fetch f = new Fetch();
				f.setVisible(true);
			}
		});
		btnNewButton.setBackground(Color.GRAY);
		btnNewButton.setForeground(Color.GREEN);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton.setBounds(38, 71, 172, 31);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("FETCH ALL EMPLOYEES");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FetchAll fl = new FetchAll();
				fl.setVisible(true);
			}
		});
		btnNewButton_1.setBackground(Color.BLUE);
		btnNewButton_1.setForeground(Color.GREEN);
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton_1.setBounds(220, 71, 184, 31);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("ADD EMPLOYEE");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AddEmployee ae = new AddEmployee();
				ae.setVisible(true);
			}
		});
		btnNewButton_2.setBackground(Color.BLUE);
		btnNewButton_2.setForeground(Color.GREEN);
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton_2.setBounds(38, 145, 172, 31);
		contentPane.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("DELETE EMPLOYEE");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DeleteEmployee de = new DeleteEmployee();
				de.setVisible(true);
			}
		});
		btnNewButton_3.setBackground(Color.BLUE);
		btnNewButton_3.setForeground(Color.GREEN);
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton_3.setBounds(220, 145, 184, 31);
		contentPane.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("UPDATE EMPLOYEE");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UpdateEmployee ue = new UpdateEmployee();
				ue.setVisible(true);
			}
		});
		btnNewButton_4.setBackground(Color.BLUE);
		btnNewButton_4.setForeground(Color.GREEN);
		btnNewButton_4.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton_4.setBounds(137, 210, 165, 31);
		contentPane.add(btnNewButton_4);

	}
}