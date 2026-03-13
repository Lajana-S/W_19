import javax.swing.*;
import java.awt.*;

public class Form extends JFrame
{
    public Form()
    {
        setTitle("Layout Demo");
        setSize(500,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        JPanel titlePanel = new JPanel();
        add(titlePanel, BorderLayout.NORTH);
        //add(titlePanel, BorderLayout.EAST); //container, position //add this for north-east (first north/south and then east/west)
        
        JLabel titleLabel = new JLabel("Welcome!");
        titleLabel.setFont(new Font("Arial",Font.BOLD,20));
        titlePanel.add(titleLabel);
        
        
        JPanel leftPanel = new JPanel();
        leftPanel.setBorder(BorderFactory.createEmptyBorder(30,20,50,10)); //top,left,
        
        //array for button
        String[] leftButtons = {"Add", "Edit", "Delete", "View"};
        
        leftPanel.add(Box.createVerticalGlue()); //leftpanel goes to the bottom
        
        //for is loop to initialize button
        for(String btn : leftButtons)
        {
            JButton button = new JButton(btn);
            button.setMaximumSize(new Dimension(100,30));
            leftPanel.add(button);
            leftPanel.add(Box.createVerticalStrut(10)); // for boxlayout only
        }
        
        leftPanel.add(Box.createVerticalGlue()); //after using vertical glue before and after the panel, it will be in the center
        
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS)); //container, positon
        add(leftPanel, BorderLayout.WEST);
        
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        add(formPanel, BorderLayout.CENTER); 
        
        JPanel row1 = new JPanel();
        row1.setLayout(new BoxLayout(row1, BoxLayout.X_AXIS));
        row1.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(row1);
        
        JLabel nameLabel = new JLabel("Name: ");
        JTextField txtName = new JTextField();
        txtName.setMaximumSize(new Dimension(Integer.MAX_VALUE, txtName.getPreferredSize().height));
        
        row1.add(nameLabel);
        row1.add(Box.createHorizontalStrut(10));
        row1.add(txtName);
        
        JPanel row2 = new JPanel();
        row2.setLayout(new BoxLayout(row2, BoxLayout.X_AXIS));
        row2.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(row2);
        row2.add(Box.createHorizontalStrut(10));
        
        JLabel genderLabel = new JLabel("Gender: ");
        row2.add(genderLabel);
        
        String[] genders = {"Male", "Female", "Others"};
        ButtonGroup btnGrp = new ButtonGroup();
        
        for(String gender: genders)
        {
            JRadioButton genderButton = new JRadioButton(gender);
            btnGrp.add(genderButton);
            row2.add(genderButton);
            row2.add(Box.createHorizontalStrut(10));
        }
             
        JPanel row3 = new JPanel();
        row3.setLayout(new BoxLayout(row3, BoxLayout.X_AXIS));
        row3.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(row3);
        row3.add(Box.createHorizontalStrut(10));
        
        JLabel courseLabel = new JLabel("Course: ");
        row3.add(courseLabel);
        
        String[] courses = {"Select your course", "C1", "A2", "B4"};
        JComboBox<String> courseBox = new JComboBox<>(courses);
        row3.add(courseBox);
        
        JPanel row4 = new JPanel();
        row4.setLayout(new BoxLayout(row4, BoxLayout.X_AXIS));
        row4.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(row4);
        
        JLabel hobbiesLabel = new JLabel("Hobbies: ");
        row4.add(hobbiesLabel);
        row4.add(Box.createHorizontalStrut(10));
        
        String[] hobbies = {"h1", "h2", "h3"};
        for (String hobby : hobbies)
        {
            JCheckBox hobbyBox = new JCheckBox(hobby);
            row4.add(hobbyBox);
        }
        
        JPanel row5 = new JPanel();
        row5.setLayout(new BoxLayout(row5, BoxLayout.X_AXIS));
        formPanel.add(row5);
        
        JButton submitButton = new JButton("Submit");
        submitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        row5.add(submitButton);
    }
    
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
           new Form().setVisible(true); 
        });
    }
}