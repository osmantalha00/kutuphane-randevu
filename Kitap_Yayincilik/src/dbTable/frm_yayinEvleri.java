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
import javax.swing.JRadioButton;
import javax.swing.JTextPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPopupMenu;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Enumeration;

import javax.swing.JRadioButtonMenuItem;
import javax.swing.KeyStroke;
import java.awt.event.KeyEvent;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EtchedBorder;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;

public class frm_yayinEvleri extends JFrame {

	private JPanel contentPane;
	private JTextField txt_adi;
	private JTextField txt_adresi;
	
	public String durum = "";
	private JTextField txt_telefon;
	private JTextField txt_email;
	private JTextField txt_fax;
	static JFrame f;
	public int secimID = -1;
	
	DefaultTableModel modelim = new DefaultTableModel();
	
	Object[] kolonlar = {"id","adi","adresi","durumu","telefon","email","fax"};	
	Object[] satirlar = new Object[7];
	private JTable table;
	private final ButtonGroup buttonGroup = new ButtonGroup();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frm_yayinEvleri frame = new frm_yayinEvleri();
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
	public frm_yayinEvleri() {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowActivated(WindowEvent e) {
				//form ilk açýldýðýnda veritabanýndaki tüm yayýnevlerini listeleyecek
				listele();
			}
		});
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 656, 508);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 640, 48);
		panel.setLayout(null);
		panel.setBackground(Color.PINK);
		contentPane.add(panel);
		
		JLabel lblYaynEviIlemleri = new JLabel("YAYIN EV\u0130 \u0130\u015ELEMLER\u0130");
		lblYaynEviIlemleri.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblYaynEviIlemleri.setBounds(10, 11, 198, 28);
		panel.add(lblYaynEviIlemleri);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(0, 48, 640, 167);
		panel_1.setBorder(new TitledBorder(null, "Yay\u0131n Evi Bilgileri", TitledBorder.LEADING, TitledBorder.TOP, null, Color.RED));
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Ad\u0131");
		lblNewLabel.setBounds(24, 23, 46, 14);
		panel_1.add(lblNewLabel);
		
		txt_adi = new JTextField();
		txt_adi.setBounds(67, 20, 158, 20);
		panel_1.add(txt_adi);
		txt_adi.setColumns(10);
		
		JLabel lblAdresi = new JLabel("Adresi");
		lblAdresi.setBounds(24, 64, 46, 14);
		panel_1.add(lblAdresi);
		
		txt_adresi = new JTextField();
		txt_adresi.setColumns(10);
		txt_adresi.setBounds(67, 51, 158, 40);
		panel_1.add(txt_adresi);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Durumu", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panel_2.setBounds(67, 108, 158, 48);
		panel_1.add(panel_2);
		panel_2.setLayout(null);
		
		JRadioButton rd_aktif = new JRadioButton("aktif");
		buttonGroup.add(rd_aktif);
		rd_aktif.setBounds(6, 18, 63, 23);
		panel_2.add(rd_aktif);
		JRadioButton rd_pasif = new JRadioButton("pasif");
		buttonGroup.add(rd_pasif);
		rd_pasif.setBounds(89, 18, 63, 23);
		panel_2.add(rd_pasif);
		
		JLabel lblTelefon = new JLabel("Telefon");
		lblTelefon.setBounds(302, 23, 58, 14);
		panel_1.add(lblTelefon);
		
		JLabel lblEmail = new JLabel("Email");
		lblEmail.setBounds(302, 64, 58, 14);
		panel_1.add(lblEmail);
		
		JLabel lblFax = new JLabel("Fax");
		lblFax.setBounds(302, 108, 58, 14);
		panel_1.add(lblFax);
		
		txt_telefon = new JTextField();
		txt_telefon.setColumns(10);
		txt_telefon.setBounds(357, 20, 158, 20);
		panel_1.add(txt_telefon);
		
		txt_email = new JTextField();
		txt_email.setColumns(10);
		txt_email.setBounds(357, 61, 158, 20);
		panel_1.add(txt_email);
		
		txt_fax = new JTextField();
		txt_fax.setColumns(10);
		txt_fax.setBounds(357, 105, 158, 20);
		panel_1.add(txt_fax);
		
		JButton btn_ekle = new JButton("Ekle");
		btn_ekle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//Ekleme butonu eventi
				ekle();
			}
		});
		btn_ekle.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_ekle.setBackground(new Color(154, 205, 50));
		btn_ekle.setBounds(525, 19, 104, 29);
		panel_1.add(btn_ekle);
		
		JButton btn_guncelle = new JButton("G\u00FCncelle");
		btn_guncelle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(secimID > 0) {	

					guncelle();
				}
				else {
				    JOptionPane.showMessageDialog(f,"Yayin Seçimi Yapýlmadý.","Hata !",JOptionPane.WARNING_MESSAGE);
				}				
			
				
			}
		});
		btn_guncelle.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_guncelle.setBackground(new Color(65, 105, 225));
		btn_guncelle.setBounds(525, 55, 104, 29);
		panel_1.add(btn_guncelle);
		
		JButton btnSil = new JButton("Sil");
		btnSil.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnSil.setBackground(new Color(255, 182, 193));
		btnSil.setBounds(525, 93, 104, 29);
		panel_1.add(btnSil);
		
		JButton btn_kapat = new JButton("Kapat");
		btn_kapat.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {	
				//Bu buton ilgili formu kapatýp ana forma dönme iþlevini yapar.
				
				dispose();
				frm_anaEkran frm = new frm_anaEkran();
				frm.setVisible(true);
				frm.setLocation(550,350);
			    frm.setLocationRelativeTo(null); 
			}
		});
		btn_kapat.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_kapat.setBounds(525, 127, 104, 29);
		panel_1.add(btn_kapat);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 226, 640, 243);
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
		rd_pasif.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		rd_aktif.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
		
				
			}
		});
		
	}
	
	void listele() {
		//Aþaðýdaki listele metodu veritabanýndaki tabloyu "jTable" nesnesine listeletmeye yarar.
		modelim.setRowCount(0);
		
		ResultSet rs = baglanti.yayinEviListele();
		try {
			while(rs.next()) {
				
				satirlar[0] = rs.getString("id");
				satirlar[1] = rs.getString("adi");
				satirlar[2] = rs.getString("adresi");						
				satirlar[3] = rs.getString("durumu");
				satirlar[4] = rs.getString("telefon");
				satirlar[5] = rs.getString("email");
				satirlar[6] = rs.getString("fax");
				
				modelim.addRow(satirlar);
			}								
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		table.setModel(modelim);
		
	}
	void ekle() {	
		//bu metod veritabanýna kayýt ekleme iþlemini yapar
		//baðlantý classýna ilgili sql sorgusunu gönderir ve ekleme iþlemi yapýlýr.
		try {
			Enumeration<AbstractButton> bg  = buttonGroup.getElements();	
			while(bg.hasMoreElements())
			{	
				JRadioButton jrd = (JRadioButton)bg.nextElement();
				if(jrd.isSelected()) {
					durum =jrd.getText();
				}			
			}
			
			String adi,adresi,durumu,telefon,email,fax,sorgu;
			adi = txt_adi.getText();
			adresi = txt_adresi.getText();
			durumu = durum;
			telefon = txt_telefon.getText();
			email = txt_email.getText();
			fax = txt_fax.getText();
			
			sorgu = "insert into yayinevleri(adi,adresi,durumu,telefon,email,fax) values ('" +adi+ "','" +adresi+ "','" +durum+ "','" +telefon+ "','" +email+ "','" +fax+ "')";
				
			baglanti.yayinEviEkle(sorgu);
			//System.out.println(sorgu);
			listele();
			JOptionPane.showMessageDialog(this,"Yayýn Evi Baþarýyla Eklenmiþtir!","Yayýn Evi Ekleme Ýþlemi",JOptionPane.INFORMATION_MESSAGE);	
			
		}
		catch(Exception e) {
			JOptionPane.showMessageDialog(this,e,"Ýþlem Hatasý",JOptionPane.INFORMATION_MESSAGE);
		}
		temizle();
			
	}
	void temizle() {
		//Tüm iþlemler bittikten sonra veri giriþi yazýlan textField larý temizlemek için  kullanýlan metoddur.
		secimID = -1;
		txt_adi.setText("");
		txt_adresi.setText("");
		txt_telefon.setText("");
		txt_email.setText("");
		txt_fax.setText("");
	}
	void sec() {
		//bu metod tablodan seçilen veriyi textlere doldurmaya yaramaktadýr.
		//Güncelleme ve silme iþlemlerisýrasýnda gerekmektedir.
		secimID = Integer.parseInt((String) modelim.getValueAt(table.getSelectedRow(), 0));
		txt_adi.setText((String) modelim.getValueAt(table.getSelectedRow(), 1));
		txt_adresi.setText((String) modelim.getValueAt(table.getSelectedRow(), 2));
		txt_telefon.setText((String) modelim.getValueAt(table.getSelectedRow(), 4));
		txt_email.setText((String) modelim.getValueAt(table.getSelectedRow(), 5));
		txt_fax.setText((String) modelim.getValueAt(table.getSelectedRow(), 6));
		
	}
	void guncelle() {
		//bu metod güncelleme sorgusunu baðlantý classýndaki ilgili yere göndermektedir.
				//Ýlgili tablodaki verileri tekrardan girilen verilere göre güncellemektedir.
		try {
			
			Enumeration<AbstractButton> bg  = buttonGroup.getElements();	
			while(bg.hasMoreElements())
			{	
				JRadioButton jrd = (JRadioButton)bg.nextElement();
				if(jrd.isSelected()) {
					durum =jrd.getText();
				}			
			}
			
			String adi,adresi,durumu,telefon,email,fax,sorgu;
			adi = txt_adi.getText();
			adresi = txt_adresi.getText();
			durumu = durum;
			telefon = txt_telefon.getText();
			email = txt_email.getText();
			fax = txt_fax.getText();
			
			  sorgu = "Update yayinevleri set adi='"+adi+"',"+
						 "adresi='" + adresi+ "',durumu='"+durumu+
						 "',telefon='"+ telefon +"',email='"+email+
						 "',fax='"+fax+"'Where id="+secimID;
			  
			 baglanti.yayinEviGuncelle(sorgu);
			listele();
			JOptionPane.showMessageDialog(this,"Yayýn Evi Baþarýyla Güncelllenmiþtir!","Yayýn Evi Güncelleme Ýþlemi",JOptionPane.INFORMATION_MESSAGE);	
			
		}
		catch(Exception e) {
			JOptionPane.showMessageDialog(this,e,"Ýþlem Hatasý",JOptionPane.INFORMATION_MESSAGE);
		}
		
	}
	void sil() {
		//bu metod silme metodur, sql cümleciðini baðlantý classýna parametre olarak gönderir ve silme iþlemi yapýlýr.
		String sorgu= "";
		sorgu = "Delete  FROM yayinEvleri where id="+ secimID;	
		baglanti.uyeSil(sorgu);
		listele();
		temizle();
	}
	
	
}
