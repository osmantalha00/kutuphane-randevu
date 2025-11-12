package dbTable;
import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.SystemColor;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JDesktopPane;
import javax.swing.JDialog;

import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class frm_login extends JFrame {

	private JPanel contentPane;
	private JTextField txt_kad;
	static JFrame f;
	static String kad= "";
	static String sifre= "";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {			
				try {
					frm_login frame = new frm_login();
					frame.setLocation(750,350);
					frame.setVisible(true);
				    frame.setLocationRelativeTo(null); 
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	/**
	 * Create the frame.
	 */
	public frm_login() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 540, 366);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.activeCaption);
		panel.setBounds(0, 0, 241, 327);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Kitap Yay\u0131nc\u0131l\u0131\u011F\u0131");
		lblNewLabel.setFont(new Font("Bookman Old Style", Font.BOLD, 23));
		lblNewLabel.setBounds(21, 26, 210, 61);
		panel.add(lblNewLabel);
		
		JLabel lblOtomasyonu = new JLabel("Otomasyonu");
		lblOtomasyonu.setFont(new Font("Bookman Old Style", Font.BOLD, 23));
		lblOtomasyonu.setBounds(46, 71, 150, 37);
		panel.add(lblOtomasyonu);
		
		JLabel lblNewLabel_1 = new JLabel("Kullan\u0131c\u0131 Ad\u0131");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 11));
		lblNewLabel_1.setBounds(261, 123, 79, 19);
		contentPane.add(lblNewLabel_1);
		
		txt_kad = new JTextField();
		txt_kad.setBounds(332, 120, 167, 25);
		contentPane.add(txt_kad);
		txt_kad.setColumns(10);
		
		JLabel lblNewLabel_1_1 = new JLabel("\u015Eifre");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 11));
		lblNewLabel_1_1.setBounds(261, 173, 79, 19);
		contentPane.add(lblNewLabel_1_1);
		
		JPasswordField txt_sifre = new JPasswordField();
		txt_sifre.setBounds(332, 170, 167, 25);
		contentPane.add(txt_sifre);

		JButton btn_girisYap = new JButton("Giri\u015F Yap");
		btn_girisYap.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				
				kad = txt_kad.getText();
				sifre = new String(txt_sifre.getPassword());
				
				String sorgu = "select count(id) as giris from kullanicilar where kad='" + kad 	+ "'and sifre='"+ sifre+ "'";
				
				ResultSet rs  = baglanti.yap();
				
				rs = baglanti.sorgula(sorgu);
				
				try {
					while(rs.next())
					{
						if(rs.getInt("giris")== 1)
						{
							dispose();
							frm_anaEkran frame = new frm_anaEkran();
							frame.setLocation(550,350);
							frame.setVisible(true);
							frame.setLocationRelativeTo(null);
						}
						else {
							 JOptionPane.showMessageDialog(f,"Kullanýcý Adý yada Þifre Yanlýþ");
						}
					}
				} catch (SQLException e1) {
					e1.printStackTrace();
				}

				
				
			}
		});

		
		btn_girisYap.setFont(new Font("Tahoma", Font.BOLD, 12));
		btn_girisYap.setBackground(new Color(65, 105, 225));
		btn_girisYap.setBounds(332, 218, 167, 34);
		contentPane.add(btn_girisYap);
	
	}
}










