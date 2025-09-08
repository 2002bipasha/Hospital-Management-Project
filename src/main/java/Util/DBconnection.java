package Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


	public class DBconnection {

			private static final String URL = "jdbc:mysql://localhost:3306/LakeviewInn";
		    private static final String USER = "root";
		    private static final String PASSWORD = "Khalifa@1223";

		    public static Connection getConnection() throws SQLException {
		        return DriverManager.getConnection(URL, USER, PASSWORD);
		}

	}



