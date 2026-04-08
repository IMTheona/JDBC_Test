package JDBC_Practice;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Update_Test {
    public static void main(String[] args) {
        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;

        try{
            conn = JdbcUtil.getConnection();// 获取连接
            st = conn.createStatement();// 创建执行SQL对象

            String sql = "update users set `NAME`='wangwu' where id=1";

            int i = st.executeUpdate(sql);

            if(i > 0){
                System.out.println("修改成功！");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }finally{
            JdbcUtil.close(conn, st, rs);
        }
    }
}
