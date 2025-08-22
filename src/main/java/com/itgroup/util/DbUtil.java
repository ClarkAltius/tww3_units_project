package com.itgroup.util;
//step 4, creating a connection utility class to handle connections
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtil {
        //드라이버 관련 OracleDriver 클래스는 ojdbc6.jar 파일에 포함되어 있는 자바 클래스입니다.
        //Static block to load the driver once
        static {
            try {
                String driver = "oracle.jdbc.driver.OracleDriver";
                Class.forName(driver); //동적 객체 생상하는 문법입니다.
            } catch (ClassNotFoundException e) {
                System.out.println("해당 드라이버가 존재하지 않습니다");
                throw new RuntimeException(e);
            }
        }

        public static Connection getConnection() {
            Connection conn = null;
            String url = "jdbc:oracle:thin:@localhost:1521:xe";
            String id = "sabaha";
            String password = "howdy2";

            try {
                conn = DriverManager.getConnection(url, id, password);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return conn;
        }
    }