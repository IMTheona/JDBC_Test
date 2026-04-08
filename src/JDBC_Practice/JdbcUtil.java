package JDBC_Practice;

import java.sql.*;

/*
* JAVA工具类：封装驱动加载、获取连接、关闭资源
* */
public class JdbcUtil {
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String url = "jdbc:mysql://localhost:3306/jdbcstudy?useUnicode=ture&characterEncoding=utf8&userSSL=ture";
    private static final String username = "root";
    private static final String password = "0619";
    // 静态代码块：程序启动时只加载一次驱动
    static{
        try{
            Class.forName(DRIVER);
        }catch (ClassNotFoundException e){
            System.out.println("加载驱动失败！");
            e.printStackTrace();
        }
    }

    /**
     * 获取数据库连接
     */
    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(url,username,password);
        }catch(SQLException e){
            System.out.println("获取数据库连接失败！");
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 关闭所有资源
     */
    public static void close(Connection connection, Statement statement, ResultSet resultSet){
        try{
            if(resultSet != null){
                resultSet.close();
            }
            if(statement != null){
                statement.close();
            }
            if(connection != null){
                connection.close();
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
