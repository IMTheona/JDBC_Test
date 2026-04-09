package JDBC_Practice;

import java.sql.*;

public class Insert_Test2 {
    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement ps = null;

        try{
            conn = JdbcUtil.getConnection();

            //  创建执行SQL对象
            //  参数都用？占位
            String sql = "insert into users(`id`,`NAME`,`PASSWORD`,`email`,`birthday`) values(?,?,?,?,?)";

            ps = conn.prepareStatement(sql);// 预编译SQL对象

            // 给占位符赋值
            ps.setInt(1, 4);
            ps.setString(2,"zhangsan");
            ps.setString(3,"123456");
            ps.setString(4,"123456789@qq.com");
            ps.setDate(5, new Date(new java.util.Date().getTime()));

            int i = ps.executeUpdate();
            if(i > 0){
                System.out.println("插入成功！");
            }

        }catch(SQLException e){
            e.printStackTrace();
        }finally{
            JdbcUtil.close(conn, ps, null);
        }
    }
}
