package dao;

import utils.DBUtil;
import java.sql.*;
import java.util.*;

public class DonationDAO {
    public void addDonation(int donorId, double amount) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "INSERT INTO donations(donor_id, amount, donation_date) VALUES(?,?,CURDATE())";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, donorId);
            ps.setDouble(2, amount);
            ps.executeUpdate();
            System.out.println("✅ Donation recorded successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<String> getAllDonations() {
        List<String> donations = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT n.donation_id, d.name, n.amount, n.donation_date " +
                         "FROM donations n JOIN donors d ON n.donor_id=d.donor_id";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                donations.add("Donation #" + rs.getInt("donation_id") +
                              " | Donor: " + rs.getString("name") +
                              " | Amount: ₹" + rs.getDouble("amount") +
                              " | Date: " + rs.getDate("donation_date"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return donations;
    }
}
