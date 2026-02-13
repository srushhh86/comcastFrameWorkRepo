package frame4febmockpractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class writedataindatabase {
	public static void main(String[] args) throws SQLException {
		
		Driver d=new Driver();
		DriverManager.registerDriver(d);
		
		Connection con = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm", "root@%", "root");
		Statement st = con.createStatement();
	int resobj = st.executeUpdate("insert into project values('NH_PROJ_6359','salman','5/02/2026','titan','created',5)");
	
	System.out.println(resobj);
	}

}
