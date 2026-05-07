package DAO;
import java.util.*;
import java.io.*;
import java.nio.*;
import java.util.Properties;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SingletonConnection {
	private static String  url;
	private static String user;
	private static String password;
	Properties props=new Properties();
	private static Connection connect;
	
	private SingletonConnection() {
		initializeConnection();
	}

	private void initializeConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			File file = new File("conf.properties");
			if (!file.exists()) {
				file = new File("gestion_ecole/conf.properties");
			}
			
			if (file.exists()) {
				props.load(new FileInputStream(file));
				url = props.getProperty("jdbc.url");
				user = props.getProperty("jdbc.user");
				password = props.getProperty("jdbc.password");
				connect = DriverManager.getConnection(url, user, password);
				connect.setAutoCommit(true);
				System.out.println("Connection avec Succés");
			} else {
				System.err.println("Fichier conf.properties introuvable!");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Connection getInstence() {
		try {
			if (connect == null || connect.isClosed()) {
				new SingletonConnection();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return connect;
	}
}
