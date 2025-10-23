package pack2;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.List;
import pack1.LoginFrame;
import pack1.User;

public class DashboardFrame extends JFrame {
    private static final long serialVersionUID = 1L;
    private User currentUser;
    private JTable tblTasks;
    private DefaultTableModel tableModel;
    private JComboBox<String> cmbStatus;
    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnLogout;
    
    public DashboardFrame(User user) {
        this.currentUser = user;
        initComponents();
        loadTasks();
    }
    
    private void initComponents() {
        // Frame ayarları
        setTitle("Task Management System - Welcome " + currentUser.getUsername());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 500);
        setResizable(false);
        
        // Ana panel
        JPanel contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // Üst panel (toolbar)
        JPanel toolPanel = new JPanel();
        toolPanel.setLayout(null);
        toolPanel.setBounds(10, 10, 764, 40);
        toolPanel.setBorder(BorderFactory.createEtchedBorder());
        contentPane.add(toolPanel);
        
        // Yeni görev butonu
        btnAdd = new JButton("New Task");
        btnAdd.setBounds(10, 5, 100, 30);
        btnAdd.setCursor(new Cursor(Cursor.HAND_CURSOR));
        toolPanel.add(btnAdd);
        
        // Durum filtresi
        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setBounds(120, 5, 50, 30);
        toolPanel.add(lblStatus);
        
        cmbStatus = new JComboBox<>(new String[]{"All", "Pending", "In Progress", "Done"});
        cmbStatus.setBounds(170, 5, 120, 30);
        toolPanel.add(cmbStatus);
        
        // Çıkış butonu
        btnLogout = new JButton("Logout");
        btnLogout.setBounds(664, 5, 90, 30);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        toolPanel.add(btnLogout);
        
        // Tablo
        String[] columnNames = {"Task No", "Title", "Description", "Status", "Created At"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            private static final long serialVersionUID = 1L;
            
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tblTasks = new JTable(tableModel);
        tblTasks.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Tablo scroll panel
        JScrollPane scrollPane = new JScrollPane(tblTasks);
        scrollPane.setBounds(10, 60, 764, 350);
        contentPane.add(scrollPane);
        
        // Alt panel (işlem butonları)
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(null);
        buttonPanel.setBounds(10, 420, 764, 40);
        buttonPanel.setBorder(BorderFactory.createEtchedBorder());
        contentPane.add(buttonPanel);
        
        // Düzenle butonu
        btnEdit = new JButton("Edit");
        btnEdit.setBounds(10, 5, 90, 30);
        btnEdit.setEnabled(false);
        buttonPanel.add(btnEdit);
        
        // Sil butonu
        btnDelete = new JButton("Delete");
        btnDelete.setBounds(110, 5, 90, 30);
        btnDelete.setEnabled(false);
        buttonPanel.add(btnDelete);
        
        // Event listeners
        btnAdd.addActionListener(e -> addTask());
        btnEdit.addActionListener(e -> editTask());
        btnDelete.addActionListener(e -> deleteTask());
        btnLogout.addActionListener(e -> logout());
        cmbStatus.addActionListener(e -> filterTasks());
        
        // Tablo seçim listener'ı
        tblTasks.getSelectionModel().addListSelectionListener(e -> {
            boolean rowSelected = tblTasks.getSelectedRow() != -1;
            btnEdit.setEnabled(rowSelected);
            btnDelete.setEnabled(rowSelected);
        });
    }
    
    private void loadTasks() {
        // Tabloyu temizle
        tableModel.setRowCount(0);
        
        // Görevleri yükle
        List<Task> tasks;
        String selectedStatus = (String) cmbStatus.getSelectedItem();
        
        if ("All".equals(selectedStatus)) {
            tasks = TaskOperations.getAllTasks(currentUser.getId());
        } else {
            tasks = TaskOperations.getTasksByStatus(currentUser.getId(), selectedStatus);
        }
        
        // Görevleri tabloya ekle
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        for (Task task : tasks) {
            Object[] row = {
                task.getTaskNumber(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                dateFormat.format(task.getCreatedAt())
            };
            tableModel.addRow(row);
        }
    }
    
    private void addTask() {
        TaskFormDialog dialog = new TaskFormDialog(this, null);
        dialog.setVisible(true);
        
        if (dialog.isSaved()) {
            Task newTask = dialog.getTask();
            newTask.setUserId(currentUser.getId());
            if (TaskOperations.addTask(newTask)) {
                loadTasks();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to add task!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void editTask() {
        int row = tblTasks.getSelectedRow();
        if (row != -1) {
            int taskNumber = (int) tblTasks.getValueAt(row, 0);
            String title = (String) tblTasks.getValueAt(row, 1);
            String description = (String) tblTasks.getValueAt(row, 2);
            String status = (String) tblTasks.getValueAt(row, 3);
            
            Task task = new Task();
            task.setTaskNumber(taskNumber);
            task.setUserId(currentUser.getId());
            task.setTitle(title);
            task.setDescription(description);
            task.setStatus(status);
            
            TaskFormDialog dialog = new TaskFormDialog(this, task);
            dialog.setVisible(true);
            
            if (dialog.isSaved()) {
                Task updatedTask = dialog.getTask();
                updatedTask.setTaskNumber(taskNumber);
                updatedTask.setUserId(currentUser.getId());
                
                if (TaskOperations.updateTask(updatedTask)) {
                    loadTasks();
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "Failed to update task!", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    private void deleteTask() {
        // Seçili satırı al
        int row = tblTasks.getSelectedRow();
        
        // Eğer bir satır seçiliyse
        if (row != -1) {
            // Seçili görevin numarasını al
            int taskNumber = (int) tblTasks.getValueAt(row, 0);
            
            // Kullanıcıya silme onayı sor
            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this task?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );
            
            // Eğer kullanıcı evet dediyse
            if (choice == JOptionPane.YES_OPTION) {
                try {
                    // TaskOperations sınıfından deleteTask metodunu çağır
                    boolean isDeleted = TaskOperations.deleteTask(taskNumber, currentUser.getId());
                    
                    if (isDeleted) {
                        // Başarılıysa tabloyu yenile
                        loadTasks();
                    } else {
                        // Başarısızsa hata mesajı göster
                        JOptionPane.showMessageDialog(
                            this,
                            "Failed to delete task!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                } catch (Exception e) {
                    // Hata durumunda kullanıcıya bilgi ver
                    JOptionPane.showMessageDialog(
                        this,
                        "An error occurred while deleting the task: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    e.printStackTrace();
                }
            }
        }
    }
    
    private void filterTasks() {
        loadTasks();
    }
    
    private void logout() {
        LoginFrame loginFrame = new LoginFrame();
        loginFrame.setVisible(true);
        this.dispose();
    }
    
    public static void main(String[] args) {
        try {
            // Look and Feel'i sistem görünümüne ayarla
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    // Test için örnek bir kullanıcı oluştur
                    User testUser = new User();
                    testUser.setId(1);
                    testUser.setUsername("test");
                    
                    // DashboardFrame'i aç
                    DashboardFrame frame = new DashboardFrame(testUser);
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
} 