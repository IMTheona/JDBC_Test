import java.sql.*;

public class JdbcFirst_Test {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        //  1.驱动连接
        Class.forName("com.mysql.cj.jdbc.Driver");
        //  2.用户信息和url
        String url = "jdbc:mysql://localhost:3306/jdbcstudy?useUnicode=true&characterEncoding=utf8&userSSL=true";
        String username = "root";
        String password = "0619";

        //  3.连接成功，返回数据库对象
        Connection connection = DriverManager.getConnection(url,username,password);

        //  4.执行SQL对象
        Statement statement = connection.createStatement();

        //  5.执行SQL对象 去执行SQL 可能存在结果 返回结果
        String sql = "select * from users";
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            System.out.println("id = " + resultSet.getString("id"));
            System.out.println("name = " + resultSet.getString("NAME"));
            System.out.println("pwd = " + resultSet.getString("PASSWORD"));
            System.out.println("email = " + resultSet.getString("email"));
            System.out.println("birthday = " + resultSet.getString("birthday"));
            System.out.println("--------------------------------------------------------");
        }

        //  6.释放连接
        resultSet.close();
        statement.close();
        connection.close();

    }
}
