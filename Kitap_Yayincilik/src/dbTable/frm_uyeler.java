package dbTable;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.border.TitledBorder;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class frm_uyeler extends JFrame {

	private JPanel contentPane;
	private JTextField txt_ad;
	private JTextField txt_soyad;
	private JTextField txt_telefon;
	private JTextField txt_email;
	private JTextField txt_tc;
	private JTable table;
	static JFrame f;
	public int secimID = -1;
	
	DefaultTableModel modelim = new DefaultTableModel();	
	Object[] kolonlar = {"id","ad","soyad","telefon","email","tc"};	
	Object[] satirlar = new Object[6];


	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frm_uyeler frame = new frm_uyeler();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}


	public frm_uyeler() {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowActivated(WindowEvent e) {
				
				listele();
			}
		});
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 632, 454);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(Color.PINK);
		panel.setBounds(0, 0, 618, 48);
		contentPane.add(panel);
		
		JLabel lblyeIlemleri = new JLabel("\u00DCYE \u0130\u015ELEMLER\u0130");
		lblyeIlemleri.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblyeIlemleri.setBounds(10, 11, 146, 28);
		panel.add(lblyeIlemleri);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(null, "\u00DCye Bilgileri", TitledBorder.CENTER, TitledBorder.TOP, null, Color.RED));
		panel_1.setBounds(0, 46, 618, 169);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("\u00DCye Ad\u0131 ");
		lblNewLabel.setBounds(21, 36, 46, 14);
		panel_1.add(lblNewLabel);
		
		JLabel lblyeSoyad = new JLabel("\u00DCye Soyad\u0131");
		lblyeSoyad.setBounds(21, 80, 65, 14);
		panel_1.add(lblyeSoyad);
		
		JLabel lblTelefon = new JLabel("Telefon");
		lblTelefon.setBounds(21, 128, 65, 14);
		panel_1.add(lblTelefon);
		
		txt_ad = new JTextField();
		txt_ad.setBounds(94, 33, 125, 20);
		panel_1.add(txt_ad);
		txt_ad.setColumns(10);
		
		txt_soyad = new JTextField();
		txt_soyad.setColumns(10);
		txt_soyad.setBounds(94, 77, 125, 20);
		panel_1.add(txt_soyad);
		
		txt_telefon = new JTextField();
		txt_telefon.setColumns(10);
		txt_telefon.setBounds(94, 125, 125, 20);
		panel_1.add(txt_telefon);
		
		JLabel lblEmail = new JLabel("E-Mail");
		lblEmail.setBounds(285, 36, 65, 14);
		panel_1.add(lblEmail);
		
		txt_email = new JTextField();
		txt_email.setColumns(10);
		txt_email.setBounds(356, 33, 125, 20);
		panel_1.add(txt_email);
		
		JLabel lblyeTc = new JLabel("\u00DCye Tc");
		lblyeTc.setBounds(285, 80, 65, 14);
		panel_1.add(lblyeTc);
		
		txt_tc = new JTextField();
		txt_tc.setColumns(10);
		txt_tc.setBounds(356, 77, 125, 20);
		panel_1.add(txt_tc);
		
		JButton btn_ekle = new JButton("Ekle");
		btn_ekle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				ekle();
			}
		});
		btn_ekle.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_ekle.setBackground(new Color(154, 205, 50));
		btn_ekle.setBounds(504, 11, 104, 29);
		panel_1.add(btn_ekle);
		
		JButton btn_guncelle = new JButton("G\u00FCncelle");
		btn_guncelle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//Güncelleme butonu				
				if(secimID > 0) {	

					guncelle();
				}
				else {
				    JOptionPane.showMessageDialog(f,"Üye Seçimi Yapýlmadý.","Hata !",JOptionPane.WARNING_MESSAGE);
				}
				
			}
		});
		btn_guncelle.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_guncelle.setBackground(new Color(65, 105, 225));
		btn_guncelle.setBounds(504, 51, 104, 29);
		panel_1.add(btn_guncelle);
		
		JButton btnSil = new JButton("Sil");
		btnSil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(secimID > 0) {	

					sil();
				}
				else {
				    JOptionPane.showMessageDialog(f,"Üye Seçimi Yapýlmadý.","Hata !",JOptionPane.WARNING_MESSAGE);
				}
				
			}
		});
		btnSil.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnSil.setBackground(new Color(255, 182, 193));
		btnSil.setBounds(504, 92, 104, 29);
		panel_1.add(btnSil);
		
		JButton btn_kapat = new JButton("Kapat");
		btn_kapat.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				dispose();
				frm_anaEkran frm = new frm_anaEkran();
				frm.setVisible(true);
				frm.setLocation(550,350);
			    //frm.setLocationRelativeTo(null); 
			}
		});
		btn_kapat.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_kapat.setBounds(504, 132, 104, 29);
		panel_1.add(btn_kapat);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 238, 618, 177);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				sec();
				
			}
		});
		
		modelim.setColumnIdentifiers(kolonlar);		
		scrollPane.setViewportView(table);	
		
		JLabel lblNewLabel_2 = new JLabel("\u00DCye Listesi");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 12));
		lblNewLabel_2.setBounds(0, 224, 136, 14);
		contentPane.add(lblNewLabel_2);
	}
	void listele() {
		//Aþaðýdaki listele metodu veritabanýndaki tabloyu "jTable" nesnesine listeletmeye yarar.
		modelim.setRowCount(0);
		
		ResultSet rs = baglanti.uyeListele();
		try {
			while(rs.next()) {
				satirlar[0] = rs.getString("id");
				satirlar[1] = rs.getString("ad");
				satirlar[2] = rs.getString("soyad");						
				satirlar[3] = rs.getString("telefon");
				satirlar[4] = rs.getString("email");
				satirlar[5] = rs.getString("tc");
				modelim.addRow(satirlar);
			}								
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		table.setModel(modelim);
	}

	void ekle() {
		//bu metod veritabanýna kayýt ekleme iþlemini yapar
		//baðlantý classýna ilgili sql sorgusunu gönderir ve ekleme iþlemi yapýlýr.
		try {
			  String ad,soyad,telefon,email,tc,sorgu ="";
			  ad= txt_ad.getText();
			  soyad = txt_soyad.getText();
			  telefon = txt_telefon.getText();
			  email = txt_email.getText();
			  tc = txt_tc.getText();
			  
			  sorgu = "insert into uyeler(ad,soyad,telefon,email,tc) values ('" +ad+ "','" +soyad+ "','" +telefon+ "','" +email+ "','" +tc+"')";	  
			  baglanti.uyeEkle(sorgu);
			  listele();	
			  JOptionPane.showMessageDialog(this,"Üye Baþarýyla Eklenmiþtir!","Üye Ekleme Ýþlemi",JOptionPane.INFORMATION_MESSAGE);
		}
		catch(Exception e) {
			JOptionPane.showMessageDialog(this,e,"Ýþlem Hatasý",JOptionPane.INFORMATION_MESSAGE);
			
		}
		temizle();		  
	}
	
	void temizle() {
		//Tüm iþlemler bittikten sonra veri giriþi yazýlan textField larý temizlemek için  kullanýlan metoddur.
		txt_ad.setText("");
		txt_soyad.setText("");
		txt_telefon.setText("");
		txt_email.setText("");
		txt_tc.setText("");
	}
	
	void sec() {
		//bu metod tablodan seçilen veriyi textlere doldurmaya yaramaktadýr.
		secimID = Integer.parseInt((String) modelim.getValueAt(table.getSelectedRow(), 0));
		
		txt_ad.setText((String) modelim.getValueAt(table.getSelectedRow(), 1));
		txt_soyad.setText((String) modelim.getValueAt(table.getSelectedRow(), 2));
		txt_telefon.setText((String) modelim.getValueAt(table.getSelectedRow(), 3));
		txt_email.setText((String) modelim.getValueAt(table.getSelectedRow(), 4));
		txt_tc.setText((String) modelim.getValueAt(table.getSelectedRow(), 5));		
		
	}
	void guncelle() {		
		try {
			String ad,soyad,telefon,email,tc,sorgu= "";
			  ad= txt_ad.getText();
			  soyad = txt_soyad.getText();
			  telefon = txt_telefon.getText();
			  email = txt_email.getText();
			  tc = txt_tc.getText();
			  
			  sorgu = "Update uyeler set ad='"+ad+"',"+
						 "soyad='" + soyad+ "',telefon='"+telefon+
						 "',email='"+ email +"',tc='"+tc+"'Where id="+secimID;
			  
			  baglanti.uyeGuncelle(sorgu);

			listele();
			JOptionPane.showMessageDialog(this,"Üye Baþarýyla Güncelllenmiþtir!","Üye Güncelleme Ýþlemi",JOptionPane.INFORMATION_MESSAGE);	
		}
		catch(Exception e) {
			JOptionPane.showMessageDialog(this,e,"Ýþlem Hatasý",JOptionPane.INFORMATION_MESSAGE);
		}
		
	}

	void sil() {
		//bu metod silme metodur, sql cümleciðini baðlantý classýna parametre olarak gönderir ve silme iþlemi yapýlýr.
		String sorgu= "";
		sorgu = "Delete  FROM uyeler where id="+ secimID;	
		baglanti.uyeSil(sorgu);
		listele();
		temizle();
	}
}




