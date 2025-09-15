import java.awt.EventQueue;
import java.util.Random;



import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EtchedBorder;
import java.awt.Color;
import java.awt.Component;

import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.border.LineBorder;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.ImageIcon;

public class DBOrnek {

	private JFrame frame;
	private JTextField textName;
	private JTextField texttEdition;
	private JTextField textPrice;
	private JTable table;
	private JTextField txtId;
	private JTextField textId;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DbConnection.connection();
					DBOrnek window = new DBOrnek();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	
	/**
	 * Initialize the contents of the frame.
	 */
	public DBOrnek() {
	    initialize();
	    // yeni eklenen kod
	}
	private void initialize() {
		
		// Tablo modeli oluştur
		DefaultTableModel model = new DefaultTableModel();
		//bir DefaultTableModel nesnesi oluşturulur. Bu nesne, bir JTable içinde kullanılmak üzere bir tablo modeli sağlar.
		Object[] coloumns = { "ID", "Name","Edition","Price" };
		//Object tipi, Java'da en genel tip olarak kullanılır. Bu nedenle, Object dizisi her türlü veri tipini içerebilir.
		model.setColumnIdentifiers(coloumns);
		
		//Veri tabanındaki tablonun içeriğini göster
		try {

			//executeQuery() metodu, bir SQL sorgusunu veritabanında yürütür ve sonuç kümesi olarak bir ResultSet nesnesi döndürür. 
			//Bu yöntem, yalnızca SELECT sorguları için kullanılabilir.
		    ResultSet rs = DbConnection.st.executeQuery("SELECT ID, Name, Edition, Price FROM book ");
            // ResultSet nesnesi, veritabanında bir sorgu yürütüldükten sonra elde edilen sonuç kümesidir.
			while (rs.next()) {
				
			  //next() yöntemi, sonraki satırın verilerine geçer ve true döndürür. Eğer sonraki satır yoksa, false döndürür ve döngü sona erer.
				model.addRow(new Object[]{rs.getString("ID"), rs.getString("Name"), rs.getString("Edition"), rs.getString("Price")});
			  //addRow(new Object[] {...}) bir kalıptır ve DefaultTableModel sınıfının bir yöntemidir. 
			  //Bu yöntem, DefaultTableModel nesnesine bir satır eklemek için kullanılır. 
			  //Yöntemin parametresi, Object türünde bir dizi olmalıdır ve dizi içindeki elemanlar, satırın sütun değerlerini temsil eder.
			  //Bu yöntem kullanılarak, JTable içindeki veriler kolayca değiştirilebilir veya güncellenebilir.
			  
			  //DefaultTableModel sınıfı, her sütunun veri tipini bilmek zorundadır. 
			  //Bu nedenle, addRow() yöntemine bir satır eklerken, sütunlardaki her değeri uygun veri tipine dönüştürmeniz gerekir. 
			  //Bu dönüştürme işlemi, ResultSet nesnesinden değerleri alırken yapılır.
			}
		} catch (SQLException e1) {

			e1.printStackTrace();
        ///DBCONNECTİON.CONNECTİON() YUKARIDA RUN KISMINA YAZILMALI SATIR 48!!
		}
		
		frame = new JFrame();
		frame.setBounds(100, 100, 867, 665);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Book Shop");
		lblNewLabel.setBounds(31, 32, 215, 35);
		lblNewLabel.setFont(new Font("Ink Free", Font.BOLD, 40));
		frame.getContentPane().add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBounds(31, 95, 413, 231);
		panel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "REGISTATION", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 255)));
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("BOOK NAME");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblNewLabel_1.setBounds(10, 38, 121, 28);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("EDITION");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblNewLabel_1_1.setBounds(10, 94, 121, 28);
		panel.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("PRICE");
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblNewLabel_1_1_1.setBounds(10, 151, 121, 28);
		panel.add(lblNewLabel_1_1_1);
		
		JPanel panel_1 = new JPanel();
		
		textId = new JTextField();
		textId.setColumns(10);
		textId.setBounds(164, 37, 212, 28);
		panel_1.add(textId);
		
		textName = new JTextField();
		textName.setBounds(157, 38, 212, 28);
		panel.add(textName);
		textName.setColumns(10);
		
		texttEdition = new JTextField();
		texttEdition.setColumns(10);
		texttEdition.setBounds(157, 94, 212, 28);
		panel.add(texttEdition);
		
		textPrice = new JTextField();
		textPrice.setColumns(10);
		textPrice.setBounds(157, 151, 212, 28);
		panel.add(textPrice);
		
		/*try {
			DbConnection.st.executeUpdate("INSERT INTO KULLANICI(KULLANICI_ID, KULLANICI_ISIM, CINSIYET, DOGUM_TARIHI, EPOSTA, SIFRE, BOLGE) VALUES ('"+id+"', '"+txtName.getText()+"', '"+txtCinsiyet.getText()+"', '"+txtDoumTarihi.getText()+"', '"+txtMail.getText()+"', '"+txtifre.getText()+"', '"+txtlke.getText()+"')");
		} catch (SQLException ex) {
			throw new RuntimeException(ex);
		}*/
		
		JButton btnNewButton = new JButton("SAVE");
		btnNewButton.setBounds(31, 371, 106, 50);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					//Bu şekilde veritabanına ekleniyor. Ama anında eklendiğini göremiyorsun tekrar çalıştırmak gerkiyor
					//ID sütununu sorgudan tamamen kaldırıyoruz ve veritabanı her yeni satıra benzersiz bir ID değeri atayacaktır.
					DbConnection.st.executeUpdate("INSERT INTO book(Name,Edition,Price) VALUES ('"+textName.getText()+"', '" +texttEdition.getText()+"', '"+textPrice.getText()+"' ) ");
				    //executeUpdate() metodu, DML sorguları (INSERT, UPDATE veya DELETE) için kullanılır ve sorgunun veritabanında kaç satır etkilediğini döndürür. 
			        //tekrar çalıştırmadan anında görebilmek için tabloyu tekrar al; 
					
					 model.setRowCount(0); // Eğer bu satırı eklemessen önceden hazır olan tabloyu tekrardan alıcak ve iki katı tablo oluşacak
					 //O yüzden yeni tabloyu göstermeden önce ilk tüm satırları sil. Sonra tüm tabloyu tekrar çağır. 
					 // tablonun satır sayısını sıfıra ayarlar ve böylece tüm satırları kaldırır.
					 ResultSet rs = DbConnection.st.executeQuery("SELECT * FROM book ");
					 while (rs.next()) {
							
							model.addRow(new Object[]{rs.getString("ID"), rs.getString("Name"), rs.getString("Edition"), rs.getString("Price")});

						}
					
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
			}
		});
		
		
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 16));
		frame.getContentPane().add(btnNewButton);
		
		JButton btnExt = new JButton("EXIT");
		btnExt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
				//Programın kapatılmasını sağlar.
				//0 burada çıkış durumunu ifade eder. 0 çıkış durumu, programın normal bir şekilde sonlandığını ve herhangi bir hata olmadığını gösterir.
				//Başka bir deyişle, programın sonlandırılması sırasında herhangi bir hata oluşmadığı anlamına gelir.
			}
		});
		btnExt.setBounds(183, 371, 106, 50);
		btnExt.setFont(new Font("Tahoma", Font.BOLD, 16));
		frame.getContentPane().add(btnExt);
		
		JButton btnNewButton_1_1 = new JButton("CLEAR");
		btnNewButton_1_1.setBounds(338, 371, 106, 50);
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					
					DbConnection.st.executeUpdate("DELETE FROM book");
					model.setRowCount(0);
					
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
			}
		});
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.BOLD, 16));
		frame.getContentPane().add(btnNewButton_1_1);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(470, 99, 349, 322);
		frame.getContentPane().add(scrollPane);
		
		
		
		
		panel_1.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "SEARCH", TitledBorder.LEADING, TitledBorder.TOP, null, Color.MAGENTA));
		panel_1.setBounds(31, 452, 413, 133);
		frame.getContentPane().add(panel_1);
		panel_1.setLayout(null);
		
		

		table = new JTable(model);
		scrollPane.setViewportView(table);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("BOOK ID");
		lblNewLabel_1_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblNewLabel_1_1_1_1.setBounds(10, 37, 121, 28);
		panel_1.add(lblNewLabel_1_1_1_1);
		
		
		JButton btnSearch = new JButton("Search");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					ResultSet rs = DbConnection.st.executeQuery("SELECT * FROM book WHERE ID = '"+textId.getText()+"' ");
					
					//Tablo sorgulama işlemi sonucunda oluşan ResultSet nesnesi, sonuç kümesinde birden fazla satır bulunabileceğinden, 
					//while döngüsü kullanılarak bu satırların tamamı tek tek okunabilir ve işlenebilir.
					//Herkesin eşsiz ID'si olduğu için bu döngü 1 kere çalıştırılacaktır.
					// O yüzde while yerine if(rs.next()) de yazabiliriz.
					while(rs.next())
					{
						textName.setText(rs.getString("Name"));
						//veritabanından gelen "Name" sütununun değerini bir String nesnesi olarak döndürür.
						texttEdition.setText(rs.getString("Edition"));
						textPrice.setText(rs.getString("Price"));
						
						
					}
					
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	               
				   
			}
		});
		btnSearch.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnSearch.setBounds(164, 79, 212, 28);
		panel_1.add(btnSearch);
		
		
	
		
		JButton btnUpdate = new JButton("UPDATE");
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					DbConnection.st.executeUpdate("UPDATE book SET Name = '"+textName.getText()+"', Edition ='"+texttEdition.getText()+"', Price= '"+textPrice.getText()+"' WHERE ID = '"+textId.getText()+"'  ");
			
					model.setRowCount(0);
					ResultSet rs = DbConnection.st.executeQuery("SELECT * FROM book");
					while(rs.next())
					{
						model.addRow(new Object[]{rs.getString("ID"), rs.getString("Name"), rs.getString("Edition"), rs.getString("Price")});
					}
					
					
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
		btnUpdate.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnUpdate.setBounds(512, 496, 106, 50);
		frame.getContentPane().add(btnUpdate);
		
		JButton btnDelete = new JButton("DELETE");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					
					DbConnection.st.executeUpdate("DELETE FROM book WHERE ID = '"+textId.getText()+"'");
					//Eğer delete from book deseydik, where koymasaydık, tüm tablo silinirdi.
					textId.setText("");
					textName.setText("");
					texttEdition.setText("");
					textPrice.setText("");
					
					//Sildikten sonra güncelleme yapmadan gözükmesi için;
					
					model.setRowCount(0);
					ResultSet rs = DbConnection.st.executeQuery("SELECT * FROM book");
					while(rs.next())
					{
						model.addRow(new Object[]{rs.getString("ID"), rs.getString("Name"), rs.getString("Edition"), rs.getString("Price")});
					}
					
				} catch (SQLException ex) {
					throw new RuntimeException(ex);
				}
			}
				
			
		});
		btnDelete.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnDelete.setBounds(649, 496, 106, 50);
		frame.getContentPane().add(btnDelete);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\yagmu\\OneDrive\\Masaüstü\\pig4.png"));
		lblNewLabel_2.setBounds(234, 17, 119, 68);
		frame.getContentPane().add(lblNewLabel_2);
		
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				//model.getValueAt(row, column)" yöntemi, belirtilen satır ve sütundaki hücrenin değerini döndürür.
				textId.setText(model.getValueAt(table.getSelectedRow(), 0).toString());
				textName.setText(model.getValueAt(table.getSelectedRow(), 1).toString());
				texttEdition.setText(model.getValueAt(table.getSelectedRow(), 2).toString());
				textPrice.setText(model.getValueAt(table.getSelectedRow(), 3).toString());
			
			
			}
			
		});
		
	}
}


// TIRNAK İŞARETLERİ
//ResultSet rs = DbConnection.st.executeQuery("SELECT * FROM book WHERE ID = '"+textId.getText()+"' ");
/* Sorgunun tamamlanabilmesi için textId.getText() metodu tarafından döndürülen değer,
 * sorgunun doğru çalışabilmesi için tırnak işaretleri arasında yer almalıdır.
 * Bu nedenle, kullanıcının girdiği değer, tek tırnak işaretleri arasına yerleştirilir. 
 * Ancak, kullanıcının girdiği değer içinde tek tırnak işareti olabilir ve bu durumda sorgu hatalı çalışabilir.
 * Örneğin, kullanıcının girdiği değer "John's book" olursa, sıkıntı yaşanabilir.
 * Bu nedenle tek tırnaktan önce çift tırnak yerleştiriyoruz
 * textId nesnesinin metni içinde tek tırnak işareti olsa bile, 
 *çift tırnak işaretleri SQL sorgusunu düzgün bir şekilde oluşturmak için kullanılabilir.
 
  
// ARTI İŞARETİ
 * DbConnection.st.executeUpdate("INSERT INTO book(Name,Edition,Price) VALUES ('"+textName.getText()+"', '" +texttEdition.getText()+"', '"+textPrice.getText()+"' ) "); 
 * Artı işaretleri String ifadeleri birleştirmek için kullanılır.
 * Burada 3 tane ayrı String var aslında, Name, Edition ve Price
 * Bunları tek bir stringe dönüştürmek için artı işaretini kullanıyoruz.
 * Sonuç olarak, String ifadeleri artı işareti ile birleştirilerek,
 * farklı değişkenlerden gelen String ifadeleri bir araya getirilir ve 
 * tek bir uzun String ifadesi oluşturulur. 
 * Bu String ifadesi, SQL sorgusunun doğru bir şekilde oluşturulmasını sağlar ve
  veritabanına yeni kayıtlar eklenmesine olanak tanır. */

//ÖNEMLİ!!!
/* executeQuery() metodu, bir SELECT sorgusunun sonucunu bir ResultSet nesnesi olarak döndürürken, 
 * executeUpdate() metodu ise, INSERT, UPDATE veya DELETE gibi bir değişiklik sorgusunun sonucunda 
 * etkilenen satır sayısını int türünde döndürür.
 * Yani executeUpdate kullandıktan sonra Resultset rs = ... diyemeyiz.
 */


