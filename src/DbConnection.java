import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DbConnection {

	static Statement st;
	static Connection db;
	
	static String url = "jdbc:mysql://localhost:3307/kitap";
	static String user = "root";
	static String password = "ya90so788A?";
	
	    
		static ResultSet connection() {

			ResultSet rs = null;

			try {

				db = DriverManager.getConnection(url, user, password);

				st = db.createStatement();


			} catch (Exception e) {

				e.printStackTrace();
			}

			return rs;

		}
}
