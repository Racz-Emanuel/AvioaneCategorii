package ro.emanuel.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import ro.emanuel.helper.DBHelper;
import ro.emanuel.pojo.Avioane;

public class AvioaneDao {
	
	public static Avioane getAvioaneById(int id) throws ClassNotFoundException, SQLException {
		
		Connection con = DBHelper.getConnection();
		
		String q = "select * from avioane where id = " + id;
		Statement s = con.createStatement();
		
		ResultSet rs = s.executeQuery(q);
		
		
		boolean exists = rs.next();
		
		if(exists == true) {
			return new Avioane(rs.getInt("id"), rs.getString("nume"), rs.getString("tip"));
		}
		
		return null;
		
	}
}
	