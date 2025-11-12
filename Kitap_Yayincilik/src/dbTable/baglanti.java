package dbTable;


import java.net.ConnectException;
import java.sql.*;  

public class baglanti {
	static Connection con;
	static Statement stat;
	
	static ResultSet yap()
	{
		ResultSet rs = null;
		try{  
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/kitap_yayincidb","root","karakartal254");
	 	stat = con.createStatement();
	 	rs = stat.executeQuery("Select * from kullanicilar");						
	}
		catch(Exception e){ 
	
		e.printStackTrace();
	}
		return rs;		
	}
	
	static ResultSet sorgula(String sorgu) {
		ResultSet rs = null;
		try {			 
			rs= stat.executeQuery(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 	
		return rs;
	}
	
	//        *********** KÝTAP ÝÞLEMLERÝ ***************
	static ResultSet kitapListele() {
		//Kitap Listele metodu veritabanýndaki kitaplar tablosunu çekmektedir.
		//Ayný zamanda baðlantýyý açma görevi vardýr
		ResultSet rs = null;
				try{  
			 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/kitap_yayincidb","root","karakartal254");
			 stat = con.createStatement();
			rs = stat.executeQuery("Select * from kitaplar");						
			}
		catch(Exception e){ 
			
				e.printStackTrace();
			}
		return rs;		
	}

    static void kitapEkle(String sorgu) {
    	//aþaðýda bulunan kitapEkle metodu veritabanýna kitap eklemek için kullanýlýr. sql sorgusu dýþarýdan parametre olarak alýr.
    	//Dýþarýdan parametre olarak gelen sorgu burada veritabanýna gönderilir.
		
		try {			 
			stat.executeUpdate(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 	
		
	}
		
    static void kitapGuncelle(String sorgu) {
    	//Bu metod dýarýdan gelen sorguyu veritabanýna gönderir, karþýladýðý sorgu güncelleme  sorgusudur.
    	
    	try {			 
			stat.executeUpdate(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 	
	}
  
    static void kitapSil(String sorgu) {
    	
    	//Bu metod dýþarýdan gelen silme sorgusunu veritabanýan gönderir.
    	try {			 
			stat.executeUpdate(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 	
    }
    //---------------------------------------------------------------------------------
    
    //       ************* KULLANICI ÝÞLEMLERÝ **************
	static ResultSet kullaniciListele() {
		//******** Aþaðýdaki metod veritabanýndaki kullanýcýlarý listelemeye yarar.
		ResultSet rs = null;
		try{  
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/kitap_yayincidb","root","karakartal254");
			stat = con.createStatement();
			rs = stat.executeQuery("Select * from kullanicilar");						
			}
		catch(Exception e){ 		
				e.printStackTrace();
			}
		return rs;		
	}
		
	static void kullaniciEkle(String sorgu) {
		//Bu metod veritabanýna dýþarýdan aldýðý parametre ile yeni kullanýcý eklemeye yarar.		
		try {			 
			stat.executeUpdate(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 			
	}
	
	static void kullaniciGuncelle(String sorgu) {
		//Bu metod dýþarýdan gelen güncelleme sorgusunu çalýþtýrýr.
		try {			 
			stat.executeUpdate(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 	
	}

	static void kullaniciSil(String sorgu) {
		try {			 
			stat.executeUpdate(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 	
	}
	//----------------------------------------------------------------------------------
	
	//       ************* ÜYE ÝÞLEMLERÝ ***********************
	static ResultSet uyeListele() {
		//Aþaðýdaki metod veritabanýnda kayýtlý olan tüm üyeleri tabloya listelemeye yarar.
		ResultSet rs = null;
		try{  
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/kitap_yayincidb","root","karakartal254");
			Statement stat = con.createStatement();
			rs = stat.executeQuery("Select * from uyeler");			
			}
		catch(Exception e){ 
			
				e.printStackTrace();
			}
		return rs;		
	}
	
	static void uyeEkle(String sorgu) {
		
		try {			 
			stat.executeUpdate(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 			
	}
	
	static void uyeGuncelle(String sorgu) {
		
		try {			 
			stat.executeUpdate(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 	
		
	}

	static void uyeSil(String sorgu) {
		try {			 
			stat.executeUpdate(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 	
	}
	//----------------------------------------------------------------------------------
	
	//       ***************** YAYIN EVÝ ÝÞLEMLERÝ ********************
	static ResultSet yayinEviListele() {
		
		ResultSet rs = null;
		try{  
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/kitap_yayincidb","root","karakartal254");
			Statement stat = con.createStatement();
			rs = stat.executeQuery("Select * from yayinevleri");			
			}
		catch(Exception e){ 
			
				e.printStackTrace();
			}
		return rs;		
		
	}
	
	static void yayinEviEkle(String sorgu) {
		
		try {			 
			stat.executeUpdate(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 			
	}
	
	static void yayinEviGuncelle(String sorgu) {
		try {			 
			stat.executeUpdate(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 		
	}
	
	static void yayinEviSil(String sorgu) {
		try {			 
			stat.executeUpdate(sorgu);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} 	
	}
	//-----------------------------------------------------------------------------------

	
	
}
