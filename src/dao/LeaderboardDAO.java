package dao;

import utils.DBUtil;
import java.sql.*;
import java.util.*;

public class LeaderboardDAO {
    public Map<String, Double> getLeaderboard() {
        Map<String, Double> leaderboard = new LinkedHashMap<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT d.name, SUM(n.amount) as total " +
                         "FROM donors d JOIN donations n ON d.donor_id=n.donor_id " +
                         "GROUP BY d.name ORDER BY total DESC";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                leaderboard.put(rs.getString("name"), rs.getDouble("total"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return leaderboard;
    }
}
