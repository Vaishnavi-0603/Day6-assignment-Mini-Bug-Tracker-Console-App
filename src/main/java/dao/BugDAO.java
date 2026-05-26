package dao;

import models.Bug;
import util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BugDAO {

    public void insertBug(Bug bug) throws SQLException {
        String sql = "INSERT INTO bugs (title, severity, assigned_to, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bug.getTitle());
            ps.setString(2, bug.getSeverity());
            ps.setString(3, bug.getAssignedTo());
            ps.setString(4, bug.getStatus());
            ps.executeUpdate();
            System.out.println("Bug saved to database.");
        }
    }

    public List<Bug> getAllBugs() throws SQLException {
        List<Bug> bugs = new ArrayList<>();
        String sql = "SELECT * FROM bugs";
        try (Connection conn = DBUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                bugs.add(new Bug(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("assigned_to"),
                        rs.getString("severity"),
                        rs.getString("status")
                ));
            }
        }
        return bugs;
    }

    public void updateStatus(int id, String newStatus) throws SQLException {
        String sql = "UPDATE bugs SET status = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Status updated." : "Bug not found.");
        }
    }

    public void deleteBug(int id) throws SQLException {
        String sql = "DELETE FROM bugs WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Bug deleted." : "Bug not found.");
        }
    }
}
