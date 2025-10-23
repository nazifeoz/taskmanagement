package pack2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TaskFormDialog extends JDialog {
    private static final long serialVersionUID = 1L;
    private Task task;
    private boolean saved = false;
    
    private JTextField txtTitle;
    private JTextArea txtDescription;
    private JComboBox<String> cmbStatus;
    private JButton btnSave;
    private JButton btnCancel;
    
    public TaskFormDialog(JFrame parent, Task task) {
        super(parent, true);
        this.task = task != null ? task : new Task();
        
        initComponents();
        if (task != null) {
            loadTaskData();
        }
    }
    
    private void initComponents() {
        setTitle(task.getTaskNumber() == 0 ? "Add New Task" : "Edit Task");
        setBounds(100, 100, 400, 300);
        setResizable(false);
        setLayout(null);
        
        // Title
        JLabel lblTitle = new JLabel("Title:");
        lblTitle.setBounds(20, 20, 80, 25);
        add(lblTitle);
        
        txtTitle = new JTextField();
        txtTitle.setBounds(100, 20, 260, 25);
        add(txtTitle);
        
        // Description
        JLabel lblDescription = new JLabel("Description:");
        lblDescription.setBounds(20, 55, 80, 25);
        add(lblDescription);
        
        txtDescription = new JTextArea();
        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);
        
        JScrollPane scrollPane = new JScrollPane(txtDescription);
        scrollPane.setBounds(100, 55, 260, 100);
        add(scrollPane);
        
        // Status
        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setBounds(20, 165, 80, 25);
        add(lblStatus);
        
        cmbStatus = new JComboBox<>(new String[]{"Pending", "In Progress", "Done"});
        cmbStatus.setBounds(100, 165, 260, 25);
        add(cmbStatus);
        
        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(null);
        buttonPanel.setBounds(0, 220, 394, 50);
        add(buttonPanel);
        
        btnSave = new JButton("Save");
        btnSave.setBounds(214, 10, 80, 30);
        btnSave.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buttonPanel.add(btnSave);
        
        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(304, 10, 80, 30);
        btnCancel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buttonPanel.add(btnCancel);
        
        // Event Listeners
        btnSave.addActionListener(e -> saveTask());
        btnCancel.addActionListener(e -> dispose());
        
        // Window Listener
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }
    
    private void loadTaskData() {
        txtTitle.setText(task.getTitle());
        txtDescription.setText(task.getDescription());
        cmbStatus.setSelectedItem(task.getStatus());
    }
    
    private void saveTask() {
        String title = txtTitle.getText().trim();
        String description = txtDescription.getText().trim();
        String status = (String) cmbStatus.getSelectedItem();
        
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter a title for the task.",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(status);
        
        saved = true;
        dispose();
    }
    
    public Task getTask() {
        return task;
    }
    
    public boolean isSaved() {
        return saved;
    }
} 