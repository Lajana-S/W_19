import javax.swing.*;
import java.awt.*;

public class StudentAdminPanel extends JFrame
{
    private JPanel headerPanel, footerPanel, sidebarPanel, formPanel, row1, row2, row3, row4;
    private JLabel iconLabel, headerLabel, footerLabel, genderLabel, skillLabel, courseLabel;
    private ImageIcon imageIcon;
    private JButton addButton, viewButton, updateButton, deleteButton, registerButton;
    private JRadioButton genderRadio;
    private ButtonGroup genderGroup;
    private static String[] genders = {"Male", "Female"};
    private JCheckBox javaCheck, pythonCheck, cCheck;
    private JComboBox<String> courseCombo;
    private static String[] courses = {"Choose Your Course", "B.Tech", "M.Tech", "B.Sc", "M.Sc"};
    
    public StudentAdminPanel()
    {
        setTitle("Admin Dashboard");
        setSize(900,600);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        
        headerPanel = new JPanel();
        headerPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.LIGHT_GRAY);
        add(headerPanel,BorderLayout.NORTH);
        
        imageIcon = new ImageIcon("logo.png");
        
        iconLabel = new JLabel(imageIcon);
        headerPanel.add(iconLabel);
        
        headerLabel = new JLabel("<html><h1>Student Admin Panel</h1></html>");
        headerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        headerPanel.add(headerLabel);
        
        sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new FlowLayout(FlowLayout.LEFT,0,20));
        sidebarPanel.setBackground(new Color(220,220,220));
        sidebarPanel.setPreferredSize(new Dimension(180,0));
        sidebarPanel.setBorder(BorderFactory.createEmptyBorder(20,15,0,0));
        add(sidebarPanel,BorderLayout.WEST);
        
        Dimension buttonSize = new Dimension(150,30);
        Dimension rowSize = new Dimension(600,40);
        
        addButton = new JButton("Add Student");
        addButton.setPreferredSize(buttonSize);
        
        viewButton = new JButton("View Student");
        viewButton.setPreferredSize(buttonSize);
        
        updateButton = new JButton("Update Student");
        updateButton.setPreferredSize(buttonSize);
        
        deleteButton = new JButton("Delete Student");
        deleteButton.setPreferredSize(buttonSize);
        
        sidebarPanel.add(addButton);
        sidebarPanel.add(viewButton);
        sidebarPanel.add(updateButton);
        sidebarPanel.add(deleteButton);
        
        formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20,40,20,20));
        add(formPanel,BorderLayout.CENTER);
        
        row1 = new JPanel();
        row1.setAlignmentX(Component.LEFT_ALIGNMENT);
        row1.setLayout(new BoxLayout(row1, BoxLayout.X_AXIS));
        row1.setMaximumSize(rowSize);
        formPanel.add(row1);
        
        genderLabel = new JLabel("Gender: ");
        genderLabel.setPreferredSize(new Dimension(100,30));
        row1.add(genderLabel);
        row1.add(Box.createHorizontalStrut(20));
        
        genderGroup = new ButtonGroup();
        
        for (String g : genders)
        {
            genderRadio = new JRadioButton(g);
            genderGroup.add(genderRadio);
            row1.add(genderRadio);
            row1.add(Box.createHorizontalStrut(20));
        }
                
        row2 = new JPanel();
        row2.setAlignmentX(Component.LEFT_ALIGNMENT);
        row2.setLayout(new BoxLayout(row2, BoxLayout.X_AXIS));
        row2.setMaximumSize(rowSize);
        formPanel.add(row2);
        
        skillLabel = new JLabel("Skill: ");
        skillLabel.setPreferredSize(new Dimension(100,30));
        row2.add(skillLabel);
        row2.add(Box.createHorizontalStrut(20));
        
        javaCheck = new JCheckBox("Java");
        row2.add(javaCheck);
        row2.add(Box.createHorizontalStrut(20));
        
        pythonCheck = new JCheckBox("Python");
        row2.add(pythonCheck);
        row2.add(Box.createHorizontalStrut(20));
        
        cCheck = new JCheckBox("C++");
        row2.add(cCheck);
        
        row3 = new JPanel();
        row3.setAlignmentX(Component.LEFT_ALIGNMENT);
        row3.setLayout(new BoxLayout(row3, BoxLayout.X_AXIS));
        row3.setMaximumSize(rowSize);
        formPanel.add(row3);
        
        courseLabel = new JLabel("Course: ");
        courseLabel.setPreferredSize(new Dimension(100,30));
        row3.add(courseLabel);
        row3.add(Box.createHorizontalStrut(20));
        
        courseCombo = new JComboBox<>(courses);
        courseCombo.setMaximumSize(new Dimension(200,30));
        row3.add(courseCombo);
        
        row4 = new JPanel();
        row4.setAlignmentX(Component.LEFT_ALIGNMENT);
        row4.setLayout(new BoxLayout(row4, BoxLayout.X_AXIS));
        row4.setBorder(BorderFactory.createEmptyBorder(15,0,0,0));
        formPanel.add(row4);
        
        registerButton = new JButton("Register");
        row4.add(registerButton);
        
        footerPanel = new JPanel();
        footerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(Color.LIGHT_GRAY);
        add(footerPanel,BorderLayout.SOUTH);
        
        footerLabel = new JLabel("© 2025 Student Management System");
        footerPanel.add(footerLabel);
    }
    
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
            new StudentAdminPanel().setVisible(true);
        });
    }
}