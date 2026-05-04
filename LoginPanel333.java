


package loginpanel333;
/**
 *
 * @author 25006631
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPanel333 extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JRadioButton adminRadioButton;
    private JRadioButton userRadioButton;
    private ButtonGroup roleButtonGroup;
    private JButton submitButton;

    public LoginPanel333() {
        setTitle("Login Panel");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 350);
        setLocationRelativeTo(null);
        setResizable(false);

        // Create the first panel (login panel)
        JPanel loginPanel = createLoginPanel();
        add(loginPanel);

        setVisible(true);
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Username Label and Field
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(usernameLabel, gbc);

        usernameField = new JTextField(15);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(usernameField, gbc);

        // Password Label and Field
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(passwordLabel, gbc);

        passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(passwordField, gbc);

        // Role Label
        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(roleLabel, gbc);

        // Radio Buttons Panel
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        radioPanel.setBackground(new Color(240, 248, 255));
        
        adminRadioButton = new JRadioButton("Admin");
        adminRadioButton.setFont(new Font("Arial", Font.PLAIN, 14));
        adminRadioButton.setBackground(new Color(240, 248, 255));
        
        userRadioButton = new JRadioButton("User");
        userRadioButton.setFont(new Font("Arial", Font.PLAIN, 14));
        userRadioButton.setBackground(new Color(240, 248, 255));
        userRadioButton.setSelected(true); // Default selection
        
        roleButtonGroup = new ButtonGroup();
        roleButtonGroup.add(adminRadioButton);
        roleButtonGroup.add(userRadioButton);
        
        radioPanel.add(adminRadioButton);
        radioPanel.add(userRadioButton);
        
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(radioPanel, gbc);

        // Submit Button
        submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Arial", Font.BOLD, 14));
        submitButton.setBackground(new Color(60, 179, 113));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFocusPainted(false);
        submitButton.setPreferredSize(new Dimension(100, 35));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(submitButton, gbc);

        // Action Listener for Submit Button
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleSubmit();
            }
        });

        return panel;
    }

    private void handleSubmit() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        
        // Get selected role from radio buttons
        String role = "";
        if (adminRadioButton.isSelected()) {
            role = "admin";
        } else if (userRadioButton.isSelected()) {
            role = "user";
        }

        // Validation
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter both username and password!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (username.length() < 3) {
            JOptionPane.showMessageDialog(this, 
                "Username must be at least 3 characters long!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (password.length() < 3) {
            JOptionPane.showMessageDialog(this, 
                "Password must be at least 3 characters long!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // If validation passes, show the success panel
        showSuccessPanel(username, password, role);
    }

    private void showSuccessPanel(String username, String password, String role) {
        // Create the second panel (success panel)
        JPanel successPanel = new JPanel(new GridBagLayout());
        successPanel.setBackground(new Color(144, 238, 144));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);

        // Welcome message
        JLabel welcomeLabel = new JLabel("✓ Registration Successful!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        welcomeLabel.setForeground(new Color(0, 100, 0));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        successPanel.add(welcomeLabel, gbc);

        // Username info
        JLabel usernameInfoLabel = new JLabel("The username is: " + username);
        usernameInfoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        successPanel.add(usernameInfoLabel, gbc);

        // Password info
        JLabel passwordInfoLabel = new JLabel("The password is: " + password);
        passwordInfoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 2;
        successPanel.add(passwordInfoLabel, gbc);

        // Role info
        JLabel roleInfoLabel = new JLabel("Your role is: " + role);
        roleInfoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 3;
        successPanel.add(roleInfoLabel, gbc);

        // Back button to go back to login panel
        JButton backButton = new JButton("← Back to Login");
        backButton.setFont(new Font("Arial", Font.BOLD, 12));
        backButton.setBackground(new Color(70, 130, 180));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setPreferredSize(new Dimension(150, 35));
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        successPanel.add(backButton, gbc);

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Clear fields and go back to login panel
                usernameField.setText("");
                passwordField.setText("");
                userRadioButton.setSelected(true); // Reset to default selection
                
                getContentPane().removeAll();
                add(createLoginPanel());
                revalidate();
                repaint();
            }
        });

        // Replace current content with success panel
        getContentPane().removeAll();
        add(successPanel);
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        // Run the GUI in the Event Dispatch Thread for thread safety
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginPanel333();
            }
        });
    }

    void setVisible() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}