package Backend.dao;

import Backend.util.DBConnection;
import java.sql.*;

public class BillDAO {

    public void saveBill(String month, int units, double total) throws Exception {

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO bills(month, units, total) VALUES (?, ?, ?)"
        );

        ps.setString(1, month);
        ps.setInt(2, units);
        ps.setDouble(3, total);

        ps.executeUpdate();
    }

    public ResultSet getAllBills() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        return st.executeQuery("SELECT * FROM bills");
    }
}
