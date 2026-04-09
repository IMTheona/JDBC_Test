package JDBC_Practice;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Delete_Test2 {
    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = JdbcUtil.getConnection();

            String sql = "delete from users where `id`=?";
            ps = conn.prepareStatement(sql);

            ps.setInt(1, 4);

            int i = ps.executeUpdate();
            if(i > 0) {
                System.out.println("删除成功！");
            }

        }catch(Exception e) {
            e.printStackTrace();
        }finally{
            JdbcUtil.close(conn, ps, null);
        }

    }
}
