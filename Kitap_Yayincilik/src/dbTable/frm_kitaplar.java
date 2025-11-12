package dbTable;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTabbedPane;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import java.awt.SystemColor;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Frame;
import java.awt.Window.Type;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.border.TitledBorder;
import javax.swing.border.EtchedBorder;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class frm_kitaplar extends JFrame {

	private JPanel contentPane;
	private JTextField txt_kitapAdi;
	private JTextField txt_barkod;
	private JTextField txt_yazar;
	private JTextField txt_stok;
	private JTextField txt_sayfa;
	private JTable table;
	static JFrame f;
	public int secimID = -1;
	
	//Veritabanýndan gelecek veriler için jTable componenti set edilmiþtir.
	
	DefaultTableModel modelim = new DefaultTableModel();	
	Object[] kolonlar = {"id","Barkod","Kitap Adý","Yazar","Yayýn Evi","Stok","Sayfa Sayýsý","Kitap Türü"};
	Object[] satirlar = new Object[8];

	public static void main(String[] args) {	
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frm_login frame = new frm_login();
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
	public frm_kitaplar() {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent e) {	
				
				listele();
			}
		});
		setType(Type.POPUP);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 635, 467);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(245, 245, 245));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 175, 175));
		panel.setBounds(0, 0, 628, 48);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("K\u0130TAP \u0130\u015ELEMLER\u0130");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel.setBounds(10, 11, 146, 28);
		panel.add(lblNewLabel);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)), "Kitap Bilgileri", TitledBorder.CENTER, TitledBorder.TOP, null, Color.DARK_GRAY));
		panel_1.setBounds(0, 47, 628, 157);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Kitap Ad\u0131");
		lblNewLabel_1.setBounds(10, 26, 50, 14);
		panel_1.add(lblNewLabel_1);
		
		txt_kitapAdi = new JTextField();
		txt_kitapAdi.setBounds(91, 23, 111, 20);
		panel_1.add(txt_kitapAdi);
		txt_kitapAdi.setColumns(10);
		
		JLabel lblNewLabel_1_1 = new JLabel("Barkod");
		lblNewLabel_1_1.setBounds(10, 60, 46, 14);
		panel_1.add(lblNewLabel_1_1);
		
		txt_barkod = new JTextField();
		txt_barkod.setColumns(10);
		txt_barkod.setBounds(91, 57, 111, 20);
		panel_1.add(txt_barkod);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Yazar\u0131");
		lblNewLabel_1_1_1.setBounds(10, 96, 46, 14);
		panel_1.add(lblNewLabel_1_1_1);
		
		txt_yazar = new JTextField();
		txt_yazar.setColumns(10);
		txt_yazar.setBounds(91, 93, 111, 20);
		panel_1.add(txt_yazar);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Yay\u0131n Evi");
		lblNewLabel_1_1_1_1.setBounds(10, 128, 61, 14);
		panel_1.add(lblNewLabel_1_1_1_1);
		
		JComboBox cmb_yayinEvi = new JComboBox();
		cmb_yayinEvi.setModel(new DefaultComboBoxModel(new String[] {"\u0130stanbul", "Ak\u00E7a", "Bursa Yay\u0131nlar\u0131"}));
		cmb_yayinEvi.setBounds(91, 124, 111, 22);
		panel_1.add(cmb_yayinEvi);
		
		JLabel lblNewLabel_1_2 = new JLabel("Kitap Stok");
		lblNewLabel_1_2.setBounds(230, 26, 79, 14);
		panel_1.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_2_1 = new JLabel("Sayfa Say\u0131s\u0131");
		lblNewLabel_1_2_1.setBounds(230, 60, 79, 14);
		panel_1.add(lblNewLabel_1_2_1);
		
		JLabel lblNewLabel_1_2_1_1 = new JLabel("Kitap T\u00FCr\u00FC");
		lblNewLabel_1_2_1_1.setBounds(230, 96, 79, 14);
		panel_1.add(lblNewLabel_1_2_1_1);
		
		txt_stok = new JTextField();
		txt_stok.setColumns(10);
		txt_stok.setBounds(319, 23, 111, 20);
		panel_1.add(txt_stok);
		
		txt_sayfa = new JTextField();
		txt_sayfa.setColumns(10);
		txt_sayfa.setBounds(319, 57, 111, 20);
		panel_1.add(txt_sayfa);
		
		JComboBox cmb_tur = new JComboBox();
		cmb_tur.setModel(new DefaultComboBoxModel(new String[] {"Hikaye", "Roman", "Masal", "\u00C7izgi Roman"}));
		cmb_tur.setBounds(319, 92, 111, 22);
		panel_1.add(cmb_tur);
		
		
		JButton btn_ekle = new JButton("Ekle");
		btn_ekle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String yayinEvi = cmb_yayinEvi.getSelectedItem().toString();
				String tur =  cmb_tur.getSelectedItem().toString();				
				ekle(yayinEvi,tur);				
				
			}
		});
		btn_ekle.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_ekle.setBackground(new Color(154, 205, 50));
		btn_ekle.setBounds(464, 11, 104, 29);
		panel_1.add(btn_ekle);
		
		JButton btn_guncelle = new JButton("G\u00FCncelle");
		btn_guncelle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//Guncelleme Butonu
				
				if(secimID > 0) {
					String yayinEvi = cmb_yayinEvi.getSelectedItem().toString();
					String tur =  cmb_tur.getSelectedItem().toString();				
					guncelle(yayinEvi,tur);	
				}
				else {
				    JOptionPane.showMessageDialog(f,"Kitap Seçimi Yapýlmadý.","Hata !",JOptionPane.WARNING_MESSAGE);
				}
				
				
			}
		});
		btn_guncelle.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_guncelle.setBackground(new Color(65, 105, 225));
		btn_guncelle.setBounds(464, 45, 104, 29);
		panel_1.add(btn_guncelle);
		
		JButton btnSil = new JButton("Sil");
		btnSil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(secimID > 0) {		
					sil();
				}
				else {
				    JOptionPane.showMessageDialog(f,"Kitap Seçimi Yapýlmadý.","Hata !",JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		btnSil.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnSil.setBackground(new Color(255, 182, 193));
		btnSil.setBounds(464, 81, 104, 29);
		panel_1.add(btnSil);
		
		JButton btnKapat = new JButton("Kapat");
		btnKapat.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnKapat.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				dispose();
				frm_anaEkran frm = new frm_anaEkran();
				frm.setVisible(true);
				frm.setLocation(550,350);
				frm.setLocationRelativeTo(null); 
				 frm.setLocationRelativeTo(null); 
			}
		});
		btnKapat.setBounds(464, 117, 104, 29);
		panel_1.add(btnKapat);
		
		modelim.setColumnIdentifiers(kolonlar);	
		
		JPanel panel_2 = new JPanel();
		panel_2.setBounds(0, 204, 628, 234);
		contentPane.add(panel_2);
		panel_2.setLayout(null);
		
				
		//******** TABLO ÝÞLEMLERÝNÝN YAPILDIÐI YER ***********************
		
		JScrollPane scrollPane = new JScrollPane();		
		scrollPane.setBounds(0, 11, 628, 223);
		panel_2.add(scrollPane);
		
		table = new JTable();	
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				sec();
			}
		});
		scrollPane.setViewportView(table);
		
	}
	void listele() {
		//Aþaðýdaki listele metodu veritabanýndaki tabloyu "jTable" nesnesine listeletmeye yarar.
		modelim.setRowCount(0);
		
		ResultSet rs = baglanti.kitapListele();
		try {
			while(rs.next()) {
				satirlar[0] = rs.getString("id");
				satirlar[1] = rs.getString("barkod");
				satirlar[2] = rs.getString("kitapAdi");						
				satirlar[3] = rs.getString("yazar");
				satirlar[4] = rs.getString("yayinEvi");
				satirlar[5] = rs.getString("stok");
				satirlar[6] = rs.getString("sayfaS");
				satirlar[7] = rs.getString("tur");
				modelim.addRow(satirlar);
				
			}					
			
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		table.setModel(modelim);
	}
	void ekle(String yayinE,String tur_) {
		//bu metod veritabanýna kayýt ekleme iþlemini yapar
		//baðlantý classýna ilgili sql sorgusunu gönderir ve ekleme iþlemi yapýlýr.
		
		try {
			String barkod,kitapAdi,yazar,yayinEvi,stok,sayfaS,tur,sorgu;	
			barkod = txt_barkod.getText();
			kitapAdi = txt_kitapAdi.getText();
			yazar = txt_yazar.getText();
			yayinEvi = yayinE;
			stok = txt_stok.getText();
			sayfaS = txt_sayfa.getText();
			tur = tur_;		
			
	sorgu = "insert into kitaplar(barkod,kitapAdi,yazar,yayinEvi,stok,sayfaS,tur) values ('" +barkod+ "','" +kitapAdi+ "','" +yazar+ "','" +yayinEvi+ "','" +stok+ "','" +sayfaS+ "','" +tur+ "')";
				
			baglanti.kitapEkle(sorgu);
			listele();
			JOptionPane.showMessageDialog(this,"Kitap Baþarýyla Eklenmiþtir!","Kitap Ekleme Ýþlemi",JOptionPane.INFORMATION_MESSAGE);	
		}
		catch(Exception e) {
			JOptionPane.showMessageDialog(this,e,"Ýþlem Hatasý",JOptionPane.INFORMATION_MESSAGE);
		}
		temizle();
	}
	
	void temizle() {
		//Tüm iþlemler bittikten sonra veri giriþi yazýlan textField larý temizlemek için  kullanýlan metoddur.
		txt_barkod.setText("");
		txt_kitapAdi.setText("");
		txt_yazar.setText("");
		txt_stok.setText("");
		txt_sayfa.setText("");	
	}
	
	void sec() {
		//Bu metod Jtable'dan veri seçip textlere yazdýrma iþlemini yapar.
		secimID = Integer.parseInt((String) modelim.getValueAt(table.getSelectedRow(), 0));
		txt_barkod.setText((String) modelim.getValueAt(table.getSelectedRow(), 1));
		txt_kitapAdi.setText((String) modelim.getValueAt(table.getSelectedRow(), 2));
		txt_yazar.setText((String) modelim.getValueAt(table.getSelectedRow(), 3));
		txt_stok.setText((String) modelim.getValueAt(table.getSelectedRow(), 5));
		txt_sayfa.setText((String) modelim.getValueAt(table.getSelectedRow(), 6));		
	}
	
	void guncelle(String yayinE,String tur_) {
		//bu metod güncelleme sorgusunu baðlantý classýndaki ilgili yere göndermektedir.
		
		try {
			String barkod,kitapAdi,yazar,yayinEvi,stok,sayfaS,tur,sorgu="";	
			barkod = txt_barkod.getText();
			kitapAdi = txt_kitapAdi.getText();
			yazar = txt_yazar.getText();
			yayinEvi = yayinE;
			stok = txt_stok.getText();
			sayfaS = txt_sayfa.getText();
			tur = tur_;	
			
			sorgu = "Update kitaplar set barkod='"+barkod+"',"+
			 "kitapAdi='" + kitapAdi+ "',yazar='"+yazar+
			 "',yayinEvi='"+ yayinEvi +"',stok='"+stok+
			 "',sayfaS='"+ sayfaS +"',tur='"+tur_+ "'Where id="+secimID;
			
			baglanti.kitapGuncelle(sorgu);
			listele();
			JOptionPane.showMessageDialog(this,"Kitap Baþarýyla Güncelllenmiþtir!","Kitap Güncelleme Ýþlemi",JOptionPane.INFORMATION_MESSAGE);		
		}
		catch(Exception e) {
			JOptionPane.showMessageDialog(this,e,"Ýþlem Hatasý",JOptionPane.ERROR_MESSAGE);
		}
		temizle();	
	}

	void sil() {
		//bu metod silme metodur, sql cümleciðini baðlantý classýna parametre olarak gönderir ve silme iþlemi yapýlýr.
		String sorgu= "";
		sorgu = "Delete  FROM kitaplar where id="+ secimID;	
		baglanti.kitapSil(sorgu);
		listele();
		temizle();
	}
}







