package JDBC_Practice;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Query_Test2 {
    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try{
            conn = JdbcUtil.getConnection();
            String sql = "select * from users";
            ps = conn.prepareStatement(sql);

            rs = ps.executeQuery();

            while(rs.next()) {
                System.out.println(rs.getString("NAME"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }finally{
            JdbcUtil.close(conn, ps, rs);
        }

    }
}
