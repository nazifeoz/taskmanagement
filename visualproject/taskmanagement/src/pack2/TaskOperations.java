package pack2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pack1.DatabaseConnection;

public class TaskOperations {
    
    // Yeni görev ekleme
    public static boolean addTask(Task task) {
        // Önce bu kullanıcı için sonraki task_number'ı bulalım
        String getNextNumber = "SELECT COALESCE(MAX(task_number), 0) + 1 FROM tasks WHERE user_id = ?";
        String insertQuery = "INSERT INTO tasks (task_number, user_id, title, description, status) VALUES (?, ?, ?, ?, ?)";
        
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // Transaction başlat
            
            // Sonraki task number'ı al
            int nextTaskNumber;
            try (PreparedStatement pst = conn.prepareStatement(getNextNumber)) {
                pst.setInt(1, task.getUserId());
                ResultSet rs = pst.executeQuery();
                rs.next();
                nextTaskNumber = rs.getInt(1);
            }
            
            // Yeni görevi ekle
            try (PreparedStatement pst = conn.prepareStatement(insertQuery)) {
                pst.setInt(1, nextTaskNumber);
                pst.setInt(2, task.getUserId());
                pst.setString(3, task.getTitle());
                pst.setString(4, task.getDescription());
                pst.setString(5, task.getStatus());
                
                int affected = pst.executeUpdate();
                
                if (affected > 0) {
                    task.setTaskNumber(nextTaskNumber);
                    conn.commit();
                    return true;
                }
            }
            
            conn.rollback();
            return false;
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    // Görev güncelleme
    public static boolean updateTask(Task task) {
        String query = "UPDATE tasks SET title = ?, description = ?, status = ? WHERE task_number = ? AND user_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            
            pst.setString(1, task.getTitle());
            pst.setString(2, task.getDescription());
            pst.setString(3, task.getStatus());
            pst.setInt(4, task.getTaskNumber());
            pst.setInt(5, task.getUserId());
            
            int affected = pst.executeUpdate();
            return affected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Görev silme
    public static boolean deleteTask(int taskNumber, int userId) {
        String query = "DELETE FROM tasks WHERE task_number = ? AND user_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            
            pst.setInt(1, taskNumber);
            pst.setInt(2, userId);
            
            int affected = pst.executeUpdate();
            return affected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Kullanıcının tüm görevlerini getirme
    public static List<Task> getAllTasks(int userId) {
        List<Task> tasks = new ArrayList<>();
        String query = "SELECT * FROM tasks WHERE user_id = ? ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            
            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();
            
            while (rs.next()) {
                Task task = new Task();
                task.setTaskNumber(rs.getInt("task_number"));
                task.setUserId(rs.getInt("user_id"));
                task.setTitle(rs.getString("title"));
                task.setDescription(rs.getString("description"));
                task.setStatus(rs.getString("status"));
                task.setCreatedAt(rs.getTimestamp("created_at"));
                tasks.add(task);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return tasks;
    }
    
    // Duruma göre görevleri filtreleme
    public static List<Task> getTasksByStatus(int userId, String status) {
        List<Task> tasks = new ArrayList<>();
        String query = "SELECT * FROM tasks WHERE user_id = ? AND status = ? ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            
            pst.setInt(1, userId);
            pst.setString(2, status);
            ResultSet rs = pst.executeQuery();
            
            while (rs.next()) {
                Task task = new Task();
                task.setTaskNumber(rs.getInt("task_number"));
                task.setUserId(rs.getInt("user_id"));
                task.setTitle(rs.getString("title"));
                task.setDescription(rs.getString("description"));
                task.setStatus(rs.getString("status"));
                task.setCreatedAt(rs.getTimestamp("created_at"));
                tasks.add(task);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return tasks;
    }
} 