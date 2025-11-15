/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

import java.sql.*;
import javax.swing.*;
import java.awt.*;

public class Loader {
    private final data database;

    public Loader(data database) {
        this.database = database;
    }

    public void loadUserData(String crn, JTextField firstnameTF, JTextField middlenameTF,
                             JTextField lastnameTF, JTextField addressTF, JTextField emailTF,
                             JTextField contactTF, JTextField dateofbirthTF,
                             JTextField civilstatusTF, JTextField genderTF,
                             JTextField sssTF, JTextField crnTF, JLabel Profile) {

        try (Connection conn = database.getConnection()) {
            String sql = "SELECT * FROM users WHERE crn = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, crn);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                firstnameTF.setText(rs.getString("first_name"));
                middlenameTF.setText(rs.getString("middle_name"));
                lastnameTF.setText(rs.getString("last_name"));
                addressTF.setText(rs.getString("address"));
                emailTF.setText(rs.getString("email")); 
                contactTF.setText(rs.getString("contact_number"));
                dateofbirthTF.setText(rs.getString("date_of_birth"));
                civilstatusTF.setText(rs.getString("civil_status"));
                genderTF.setText(rs.getString("gender"));
                sssTF.setText(rs.getString("sss_id"));
                crnTF.setText(rs.getString("crn"));


                String imagePath = rs.getString("image_path");
                if (imagePath != null && !imagePath.isEmpty()) {
                    ImageIcon icon = new ImageIcon(imagePath);
                    Image img = icon.getImage().getScaledInstance(
                        Profile.getWidth(), Profile.getHeight(), Image.SCALE_SMOOTH
                    );
                    Profile.setIcon(new ImageIcon(img));
                    Profile.setText("");
                } else {
                    Profile.setIcon(null);
                    Profile.setText("No Image");
                }

            } else {
                JOptionPane.showMessageDialog(null,
                    "No user found for CRN: " + crn,
                    "Not Found",
                    JOptionPane.WARNING_MESSAGE);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,
                "Database error: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
