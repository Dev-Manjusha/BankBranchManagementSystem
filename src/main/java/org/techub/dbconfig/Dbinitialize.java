package org.techub.dbconfig;
import java.sql.*;
import java.util.Properties;
import java.io.*;
import org.techub.Model.*;
public class Dbinitialize {
	protected Connection conn;
	protected PreparedStatement stmt;
	protected ResultSet rs;
	private FileInputStream fin;
    public Dbinitialize()
    {
    	try
    	{
    		 File f=new File("");
    		 String rootPath=f.getAbsolutePath()+"\\src\\main\\resources\\db.property";
    		 FileInputStream fin=new FileInputStream(rootPath);
    		 Properties p=new Properties();
    		 p.load(fin);
    		String username= p.getProperty("username");
    		String password=p.getProperty("password");
    		String url=p.getProperty("url");
    		String driverClass=p.getProperty("driver");
    	     Class.forName(driverClass);
    	     conn=DriverManager.getConnection(url,username,password);
    	    /*if(conn!=null)
    	     {
    	    	 System.out.println("Database is connected");
    	     }
    	     else
    	     {
    	    	 System.out.println("Database is not connected");
    	     }*/
        }
    	catch(Exception ex)
    	{
    		System.out.println("Error ex:"+ex);
    	}
    }
    public static void main(String args[])
    {
    	new Dbinitialize();
    }
}
