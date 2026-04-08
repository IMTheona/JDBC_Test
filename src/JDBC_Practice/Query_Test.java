package JDBC_Practice;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Query_Test {
    public static void main(String[] args) {
        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;

        try{
            conn = JdbcUtil.getConnection();// 获取连接
            st = conn.createStatement();// 创建执行SQL对象

            String sql = "select * from users where id=1";

            rs = st.executeQuery(sql);

            while(rs.next()){
                System.out.println(rs.getString("NAME"));
            }

        }catch(SQLException e){
            e.printStackTrace();
        }finally{
            JdbcUtil.close(conn, st, rs);
        }
    }
}
