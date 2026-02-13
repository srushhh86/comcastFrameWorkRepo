package frame4febmockpractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class GetDatafromDatabase {
	
	public static void main(String[] args) throws SQLException {
		String exp="NH_PROJ_6359";
		boolean flag=false;
		Driver d=new Driver();
		DriverManager.registerDriver(d);
		
		Connection con = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm", "root@%", "root");
		Statement st = con.createStatement();
		ResultSet resob = st.executeQuery("Select * from project");
		
	//	System.out.println(resob.getString(1));
		while(resob.next())
		{
			//System.out.println(resob.getString(1));
			String value = resob.getString(1);
			
				if(value.equals(exp)) {
					flag=true;
					break;
			
				}
			
			
		}
		System.out.println(resob.getString(1));
		if(flag==true)
		{
			System.out.println(resob.getString(2)+"\t"+resob.getString(3));
		}
		else
		{
			System.out.println("not found");
		}
		
		
	}

}
