package dbTable;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.border.MatteBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class frm_anaEkran extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frm_anaEkran frame = new frm_anaEkran();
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
	public frm_anaEkran() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 466, 432);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setLayout(null);
		panel_1.setBackground(Color.PINK);
		panel_1.setBounds(0, 0, 525, 48);
		contentPane.add(panel_1);
		
		JLabel lblKitapYaynclkOtomasyonu = new JLabel("Kitap Yay\u0131nc\u0131l\u0131k Otomasyonu - Ana Ekran");
		lblKitapYaynclkOtomasyonu.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblKitapYaynclkOtomasyonu.setBounds(10, 11, 335, 28);
		panel_1.add(lblKitapYaynclkOtomasyonu);
		
		JButton btnNewButton = new JButton("Kitaplar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//Burada yazan kodlar kitap ekranýna yönlendirme yapmak için kullanýlmaktadýr.
				dispose();
				frm_kitaplar frm = new frm_kitaplar();
				frm.setLocation(550,350);
				frm.setVisible(true);
				frm.setLocationRelativeTo(null); 
				frm.setDefaultCloseOperation(0);
				
				
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton.setBounds(41, 116, 137, 48);
		contentPane.add(btnNewButton);
		
		JButton btnyeler = new JButton("\u00DCyeler");
		btnyeler.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//Bu metoddaki kodlar üyeler ekranýna yönledirir ve bulunan formu kapatýr.
				dispose();
				frm_uyeler frm = new frm_uyeler();
				frm.setLocation(550,350);
				frm.setVisible(true);
				frm.setLocationRelativeTo(null);
				frm.setDefaultCloseOperation(0);
				
				
			}
		});
		btnyeler.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnyeler.setBounds(41, 195, 137, 48);
		contentPane.add(btnyeler);
		
		JButton btnKullanclar = new JButton("Kullan\u0131c\u0131lar");
		btnKullanclar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//Buradaki kodlar kullanýcýlar ekranýna yönlendirme yapmaktadýr.
				dispose();
				frm_kullanicilar frm = new frm_kullanicilar();
				frm.setLocation(550,350);
				frm.setVisible(true);
		     	frm.setLocationRelativeTo(null);
		     	frm.setDefaultCloseOperation(0);
				
			}
		});
		btnKullanclar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnKullanclar.setBounds(41, 277, 137, 48);
		contentPane.add(btnKullanclar);
		
		JButton btnYaynEvleri = new JButton("Yay\u0131n Evleri");
		btnYaynEvleri.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				dispose();
				frm_yayinEvleri frm  = new frm_yayinEvleri();
				frm.setLocation(550,350);
				frm.setVisible(true);		
			    frm.setLocationRelativeTo(null); 
			    frm.setDefaultCloseOperation(0);
			}
		});
		btnYaynEvleri.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnYaynEvleri.setBounds(243, 195, 137, 48);
		contentPane.add(btnYaynEvleri);
		
		JButton btnk = new JButton("\u00C7\u0131k\u0131\u015F");
		btnk.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnk.setBounds(243, 277, 137, 48);
		contentPane.add(btnk);
		
		JButton btnKitapYaynla = new JButton("Kitap Yay\u0131nla");
		btnKitapYaynla.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnKitapYaynla.setBounds(243, 116, 137, 48);
		contentPane.add(btnKitapYaynla);
	}
}
