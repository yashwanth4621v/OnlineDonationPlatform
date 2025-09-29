package dao;

import utils.DBUtil;
import java.sql.*;
import java.util.*;

public class DonorDAO {
    public void addDonor(String name, String email) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "INSERT INTO donors(name,email) VALUES(?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.executeUpdate();
            System.out.println("✅ Donor added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<String> getAllDonors() {
        List<String> donors = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT * FROM donors";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                donors.add(rs.getInt("donor_id") + " - " + rs.getString("name") + " (" + rs.getString("email") + ")");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return donors;
    }
}
