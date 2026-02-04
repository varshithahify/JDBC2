package jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;



public class PreparedStatementCrud {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
//		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306","root","root");
//		PreparedStatement p=c.prepareStatement("create database hospital");
//		p.execute();
//		System.out.println("database is created");
		
//		CREATE TABLE
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital","root","root");
		PreparedStatement s=c.prepareStatement("create table doctors(name varchar(20) not null,id int primary key, phone bigint(15) not null unique)");
		s.execute();
		System.out.println("Table is created");
		
//		INSERT TABLE
		
		PreparedStatement s1=c.prepareStatement("insert into doctors values('varsha',101,1234567897)");
		s1.execute();
		PreparedStatement s2=c.prepareStatement("insert into doctors values('arsha',102, 1234569897)");
		s2.execute();
		PreparedStatement s3=c.prepareStatement("insert into doctors values('karsha',103, 1234545897)");
		s3.execute();
		System.out.println("values inserted");
		
//		FETCH row by row
		PreparedStatement s4=c.prepareStatement("select* from doctors where id in(101,102,103)");
		ResultSet r=s4.executeQuery();
		while(r.next()) {
		System.out.println("name:"+r.getString(1)+" "+"Id:"+r.getInt(2)+" "+"phone:"+r.getLong(3));
		}
		
//		UPDATE TABLE
		PreparedStatement s5=c.prepareStatement("update doctors set name='harsha' where id=101");
		s5.executeUpdate("update doctors set name='keshav' where id=102");
		System.out.println("values updated");
		
//		DELETE TABLE
		PreparedStatement s6=c.prepareStatement("delete from doctors where name='harsha'");
		s6.execute();
		System.out.println("table deleted");
	}

}


