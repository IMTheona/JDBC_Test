package JDBC_Practice;

import java.sql.*;

public class Insert_Test {
    public static void main(String[] args) {
        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;

        try{
            conn = JdbcUtil.getConnection();// 获取连接
            st = conn.createStatement();// 创建执行SQL对象
            String sql = "insert into users(`id`,`NAME`,`PASSWORD`,`email`,`birthday`)" +
                    "values (4,'zhaoliu','123456','12345789@qq.com','2026-04-07')";
            int i = st.executeUpdate(sql);
            if(i > 0){
                System.out.println("插入成功！");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }finally{
            JdbcUtil.close(conn, st, rs);
        }
    }
}
