package dbTable;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JTextPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.border.TitledBorder;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class frm_kullanicilar extends JFrame {

	private JPanel contentPane;
	private JTextField txt_adi;
	private JTextField txt_soyadi;
	private JTextField txt_kad;
	private JTextField txt_sifre;
	private JTable table;
	static JFrame f;
	public int secimID = -1;
	
	DefaultTableModel modelim = new DefaultTableModel();	
	Object[] kolonlar = {"id","adi","soyadi","unvani","cinsiyeti","kad","sifre"};	
	Object[] satirlar = new Object[7];

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frm_kullanicilar frame = new frm_kullanicilar();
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
	public frm_kullanicilar() {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowActivated(WindowEvent e) {
				//Frame in load olduðu event.
				//Aþaðýda çaðrýlan metodda ise tüm kullanýcýlar açýlýþta listeleniyor.
				listele();
			}
		});
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 638, 441);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(Color.PINK);
		panel.setBounds(0, 0, 618, 48);
		contentPane.add(panel);
		
		JLabel lblKullancIlemleri = new JLabel("KULLANICI \u0130\u015ELEMLER\u0130");
		lblKullancIlemleri.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblKullancIlemleri.setBounds(10, 11, 216, 28);
		panel.add(lblKullancIlemleri);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(null, "Kullan\u0131c\u0131 Listesi", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel_1.setBounds(0, 48, 618, 152);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Ad\u0131");
		lblNewLabel.setBounds(10, 29, 36, 14);
		panel_1.add(lblNewLabel);
		
		txt_adi = new JTextField();
		txt_adi.setBounds(87, 26, 146, 20);
		panel_1.add(txt_adi);
		txt_adi.setColumns(10);
		
		JLabel lblSoyad = new JLabel("Soyad\u0131");
		lblSoyad.setBounds(10, 70, 58, 14);
		panel_1.add(lblSoyad);
		
		txt_soyadi = new JTextField();
		txt_soyadi.setColumns(10);
		txt_soyadi.setBounds(87, 67, 146, 20);
		panel_1.add(txt_soyadi);
		
		JLabel lblUnvan = new JLabel("Unvan\u0131");
		lblUnvan.setBounds(10, 114, 58, 14);
		panel_1.add(lblUnvan);
		
		JComboBox cmb_unvani = new JComboBox();
		cmb_unvani.setModel(new DefaultComboBoxModel(new String[] {"personel", "y\u00F6netici", "yazar", "edit\u00F6r"}));
		cmb_unvani.setBounds(87, 110, 146, 22);
		panel_1.add(cmb_unvani);
		
		JLabel lblCinsiyeti = new JLabel("Cinsiyeti");
		lblCinsiyeti.setBounds(243, 29, 58, 14);
		panel_1.add(lblCinsiyeti);
		
		JComboBox cmb_cinsiyet = new JComboBox();
		cmb_cinsiyet.setModel(new DefaultComboBoxModel(new String[] {"kad\u0131n", "erkek"}));
		cmb_cinsiyet.setBounds(329, 25, 146, 22);
		panel_1.add(cmb_cinsiyet);
		
		JLabel lblKullancAd = new JLabel("Kullan\u0131c\u0131 Ad\u0131");
		lblKullancAd.setBounds(243, 70, 76, 14);
		panel_1.add(lblKullancAd);
		
		txt_kad = new JTextField();
		txt_kad.setColumns(10);
		txt_kad.setBounds(329, 67, 146, 20);
		panel_1.add(txt_kad);
		
		JLabel lblifre = new JLabel("\u015Eifre");
		lblifre.setBounds(243, 114, 58, 14);
		panel_1.add(lblifre);
		
		txt_sifre = new JTextField();
		txt_sifre.setColumns(10);
		txt_sifre.setBounds(329, 111, 146, 20);
		panel_1.add(txt_sifre);
		
		JButton btn_ekle = new JButton("Ekle");
		btn_ekle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String unvan = cmb_unvani.getSelectedItem().toString();
				String cinsiyet = cmb_cinsiyet.getSelectedItem().toString();
				ekle(unvan,cinsiyet);
			}
		});
		btn_ekle.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_ekle.setBackground(new Color(154, 205, 50));
		btn_ekle.setBounds(504, 11, 104, 29);
		panel_1.add(btn_ekle);
		
		JButton btn_guncelle = new JButton("G\u00FCncelle");
		btn_guncelle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(secimID > 0) {	
					String unvan = cmb_unvani.getSelectedItem().toString();
					String cinsiyet = cmb_cinsiyet.getSelectedItem().toString();
					guncelle(unvan,cinsiyet);
				}
				else {
				    JOptionPane.showMessageDialog(f,"Kullanýcý Seçimi Yapýlmadý.","Hata !",JOptionPane.WARNING_MESSAGE);
				}
						
			}
		});
		btn_guncelle.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_guncelle.setBackground(new Color(65, 105, 225));
		btn_guncelle.setBounds(504, 40, 104, 29);
		panel_1.add(btn_guncelle);
		
		JButton btn_sil = new JButton("Sil");
		btn_sil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(secimID > 0) {	

					sil();
				}
				else {
				    JOptionPane.showMessageDialog(f,"Kullanýcý Seçimi Yapýlmadý.","Hata !",JOptionPane.WARNING_MESSAGE);
				}
				
			}
		});
		btn_sil.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_sil.setBackground(new Color(255, 182, 193));
		btn_sil.setBounds(504, 72, 104, 29);
		panel_1.add(btn_sil);
		
		JButton btnKapat = new JButton("Kapat");
		btnKapat.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				dispose();
				frm_anaEkran frm = new frm_anaEkran();
				frm.setVisible(true);
				frm.setLocation(550,350); 
				frm.setLocationRelativeTo(null); 
			}
		});
		btnKapat.setBounds(504, 105, 104, 29);
		panel_1.add(btnKapat);
		btnKapat.setFont(new Font("Tahoma", Font.BOLD, 14));
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 211, 618, 191);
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
	}
	void listele() {
		//Aþaðýdaki listele metodu veritabanýndaki tabloyu "jTable" nesnesine listeletmeye yarar.
		modelim.setRowCount(0);
		ResultSet rs = baglanti.kullaniciListele();
		try {
			while(rs.next()) {
				satirlar[0] = rs.getString("id");
				satirlar[1] = rs.getString("adi");
				satirlar[2] = rs.getString("soyadi");						
				satirlar[3] = rs.getString("unvani");
				satirlar[4] = rs.getString("cinsiyeti");
				satirlar[5] = rs.getString("kad");
				satirlar[6] = rs.getString("sifre");
				modelim.addRow(satirlar);
			}					
			
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		table.setModel(modelim);
	}
	
	void ekle(String Unvan,String Cinsiyet) {
		//bu metod veritabanýna kayýt ekleme iþlemini yapar
				//baðlantý classýna ilgili sql sorgusunu gönderir ve ekleme iþlemi yapýlýr.
		
		try {
			String adi,soyadi,unvani,cinsiyeti,kad,sifre,sorgu= "";		
			adi = txt_adi.getText();
			soyadi = txt_soyadi.getText();
			unvani = Unvan;
			cinsiyeti = Cinsiyet;
			kad = txt_kad.getText();;
			sifre = txt_sifre.getText();
			
	sorgu = "insert into kullanicilar(adi,soyadi,unvani,cinsiyeti,kad,sifre) values ('" +adi+ "','" +soyadi+ "','" +unvani+ "','" +cinsiyeti+ "','" +kad+ "','" +sifre+ "')";
				
			baglanti.kullaniciEkle(sorgu);
			listele();
			JOptionPane.showMessageDialog(this,"Kullanýcý Baþarýyla Eklenmiþtir!","Kullanýcý Ekleme Ýþlemi",JOptionPane.INFORMATION_MESSAGE);
			
		}
		catch(Exception e) {		
			JOptionPane.showMessageDialog(this,e,"Ýþlem Hatasý",JOptionPane.ERROR_MESSAGE);			
		}
		temizle();
	}
	
	void temizle() {
		//Tüm iþlemler bittikten sonra veri giriþi yazýlan textField larý temizlemek için  kullanýlan metoddur.
		txt_adi.setText("");
		txt_soyadi.setText("");
		txt_kad.setText("");
		txt_sifre.setText("");				
	}
	
	void sec() {
		//bu metod tablodan seçilen veriyi textlere doldurmaya yaramaktadýr.
		secimID = Integer.parseInt((String) modelim.getValueAt(table.getSelectedRow(), 0));
		txt_adi.setText((String) modelim.getValueAt(table.getSelectedRow(), 1));
		txt_soyadi.setText((String) modelim.getValueAt(table.getSelectedRow(), 2));
		txt_kad.setText((String) modelim.getValueAt(table.getSelectedRow(), 5));
		txt_sifre.setText((String) modelim.getValueAt(table.getSelectedRow(), 6));	
	}
	
	void guncelle(String Unvan,String Cinsiyet) {
		//bu metod güncelleme sorgusunu baðlantý classýndaki ilgili yere göndermektedir.
		//Ýlgili tablodaki verileri tekrardan girilen verilere göre güncellemektedir.
		try	{
			String adi,soyadi,unvani,cinsiyeti,kad,sifre,sorgu = "";
			adi = txt_adi.getText();
			soyadi = txt_soyadi.getText();
			unvani = Unvan;
			cinsiyeti = Cinsiyet;
			kad = txt_kad.getText();;
			sifre = txt_sifre.getText();
			
			sorgu = "Update kullanicilar set adi='"+adi+"',"+
					 "soyadi='" + soyadi+ "',unvani='"+unvani+
					 "',cinsiyeti='"+ cinsiyeti +"',kad='"+kad+
					 "',sifre='"+ sifre + "'Where id="+secimID;	
			
			baglanti.kullaniciGuncelle(sorgu);
			listele();
			JOptionPane.showMessageDialog(this,"Kullanýcý Baþarýyla Güncelllenmiþtir!","Kullanýcý Güncelleme Ýþlemi",JOptionPane.INFORMATION_MESSAGE);	
		}
		catch(Exception e) {
			
			JOptionPane.showMessageDialog(this,e,"Ýþlem Hatasý",JOptionPane.ERROR_MESSAGE);	
		}
		temizle();
	}
	
	void sil() {
		//bu metod silme metodur, sql cümleciðini baðlantý classýna parametre olarak gönderir ve silme iþlemi yapýlýr.
		String sorgu= "";
		sorgu = "Delete  FROM kullanicilar where id="+ secimID;	
		baglanti.kullaniciSil(sorgu);
		listele();
		temizle();
	}
	
}



