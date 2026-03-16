import javax.swing.*;
import java.awt.*;
import javax.swing.JCheckBox;

public class ToDoListSystem extends JFrame
{
    private JPanel headerPanel, sidebarPanel, centerPanel, row1Panel, row2n3Panel, row2Panel, row3Panel, footerPanel;
    private JLabel headerLabel, taskLabel, footerLabel;
    private JButton allButton, completeButton, pendingButton, importantButton, addButton, deleteButton1, deleteButton2;
    private JTextField taskField;
    private JComboBox<String> priorityCombo;
    private static String[] priorities = {"High", "Medium", "Low"};
    private JCheckBox finishCheck, prepareCheck;
    
    public ToDoListSystem()
    {
        setSize(900,600);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setTitle("My To-Do Manager");
        
        headerPanel = new JPanel();
        headerPanel.setBackground(new Color(200, 230, 255));
        add(headerPanel, BorderLayout.NORTH);
        
        headerLabel = new JLabel("<html><h1>My TODO Manager</h1></html>");
        headerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        headerPanel.add(headerLabel);
        
        sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setPreferredSize(new Dimension(150,0));
        add(sidebarPanel, BorderLayout.WEST);
        
        allButton = new JButton("All Tasks");
        sidebarPanel.add(allButton);
        sidebarPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        completeButton = new JButton("Completed");
        sidebarPanel.add(completeButton);
        sidebarPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        pendingButton = new JButton("Pending");
        sidebarPanel.add(pendingButton);
        sidebarPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        importantButton = new JButton("Important");
        sidebarPanel.add(importantButton);
        
        centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        add(centerPanel, BorderLayout.CENTER);
        
        row1Panel = new JPanel();
        row1Panel.setMaximumSize(new Dimension(600,40));
        centerPanel.add(row1Panel);
        
        taskLabel = new JLabel("Task: ");
        row1Panel.add(taskLabel);
        
        taskField = new JTextField();
        taskField.setPreferredSize(new Dimension(300,25));
        row1Panel.add(taskField);
        
        priorityCombo = new JComboBox<>(priorities);
        row1Panel.add(priorityCombo);
        
        addButton = new JButton("Add Task");
        addButton.setBackground(Color.GREEN);
        row1Panel.add(addButton);
        
        row2n3Panel = new JPanel();
        row2n3Panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        row2n3Panel.setLayout(new BoxLayout(row2n3Panel, BoxLayout.Y_AXIS));
        centerPanel.add(row2n3Panel, BoxLayout.Y_AXIS);
        
        row2Panel = new JPanel();
        row2Panel.setLayout(new FlowLayout(FlowLayout.LEFT,10,10));
        row2n3Panel.add(row2Panel, BoxLayout.X_AXIS);
        
        finishCheck = new JCheckBox("Prepare Networking Notes");
        row2Panel.add(finishCheck);
        deleteButton1 = new JButton("Delete");
        deleteButton1.setBackground(Color.PINK);
        row2Panel.add(deleteButton1);
        
        row3Panel = new JPanel();
        row3Panel.setLayout(new FlowLayout(FlowLayout.LEFT,10,10));
        row2n3Panel.add(row3Panel, BoxLayout.X_AXIS);
        
        prepareCheck = new JCheckBox("Finish Java Assignment");
        row3Panel.add(prepareCheck);
        deleteButton2 = new JButton("Delete");
        deleteButton2.setBackground(Color.PINK);
        row3Panel.add(deleteButton2);
        
        footerPanel = new JPanel();
        add(footerPanel, BorderLayout.SOUTH);
        
        footerLabel = new JLabel("Developed using Java Swing");
        footerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        footerPanel.add(footerLabel);
    }
    
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
            new ToDoListSystem().setVisible(true);
        });
    }
}