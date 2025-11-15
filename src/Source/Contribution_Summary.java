/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Source;

/**
 *
 * @author Administrator
 */




import Classes.ThemeChanger;
import org.knowm.xchart.*;
import org.knowm.xchart.style.Styler;
import Classes.data;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.*;

public class Contribution_Summary extends JFrame {

    private static String userCrn;
    private static String sssNumber;
    
    private int currentYear = 2025;
    private XChartPanel<CategoryChart> chartPanel;
    private JLabel yearLabel;
    s
    private Map<Integer, YearData> allYearsData = new HashMap<>();
    
    static class YearData {
        double[] totalPaid = new double[12];
        double[] totalDue = new double[12];
        double[] totalIncome = new double[12];
    }
    
    public Contribution_Summary(String userCrn, String sssNumber) {
        this.sssNumber = sssNumber;
        this.userCrn = userCrn;
        
        setUndecorated(true);
        setTitle("Contribution Summary - All Users");
        setSize(1400, 850);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));
        
        loadAllUsersData();
        
        SSSHeaderPanel header = new SSSHeaderPanel(this, userCrn, sssNumber);
        add(header, BorderLayout.NORTH);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        
        chartPanel = createChartPanel(currentYear);
        mainPanel.add(chartPanel, BorderLayout.CENTER);

        JPanel navPanel = createNavigationPanel();
        mainPanel.add(navPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        if (ThemeChanger.darkMode) {
            getContentPane().setBackground(new java.awt.Color(100, 100, 100));
        } else {
            getContentPane().setBackground(new java.awt.Color(242, 242, 242));
        }
    }
    
    private void loadAllUsersData() {
        for (int year = 2025; year <= 2030; year++) {
            YearData yearData = new YearData();
            for (int month = 0; month < 12; month++) {
                yearData.totalPaid[month] = 0;
                yearData.totalDue[month] = 0;
                yearData.totalIncome[month] = 0;
            }
            allYearsData.put(year, yearData);
        }
        
        Map<String, Integer> monthMap = new HashMap<>();
        monthMap.put("January", 1);
        monthMap.put("February", 2);
        monthMap.put("March", 3);
        monthMap.put("April", 4);
        monthMap.put("May", 5);
        monthMap.put("June", 6);
        monthMap.put("July", 7);
        monthMap.put("August", 8);
        monthMap.put("September", 9);
        monthMap.put("October", 10);
        monthMap.put("November", 11);
        monthMap.put("December", 12);

        try (Connection conn = data.getConnection()) {
            String sql = "SELECT contribution_period, income, amount_paid, contribution_amount " +
                        "FROM contributions " +
                        "ORDER BY contribution_period ASC";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            int recordCount = 0;
            while (rs.next()) {
                String period = rs.getString("contribution_period");
                double income = rs.getDouble("income");
                double amountPaid = rs.getDouble("amount_paid");
                double contributionAmount = rs.getDouble("contribution_amount");
                
                recordCount++;
                
                // Parse period like "January 2025 - March 2025"
                try {
                    String[] range = period.split(" - ");
                    if (range.length >= 1) {
                        String[] parts = range[0].trim().split(" ");
                        if (parts.length >= 2) {
                            String monthName = parts[0];
                            int year = Integer.parseInt(parts[1]);
                            
                            if (monthMap.containsKey(monthName)) {
                                int month = monthMap.get(monthName) - 1;
                                
                                if (year >= 2025 && year <= 2030 && month >= 0 && month < 12) {
                                    YearData yearData = allYearsData.get(year);
                                    
                                    yearData.totalPaid[month] += amountPaid;
                                    yearData.totalDue[month] += contributionAmount;
                                    yearData.totalIncome[month] += income;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing period: " + period);
                }
            }
            
            System.out.println("Total records loaded: " + recordCount);
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Error loading contribution data: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private XChartPanel<CategoryChart> createChartPanel(int year) {
        CategoryChart chart = new CategoryChartBuilder()
                .width(1300)
                .height(650)
                .title("Contribution Summary - All Users (" + year + ")")
                .xAxisTitle("Month")
                .yAxisTitle("Amount (PHP)")
                .build();
        
        YearData yearData = allYearsData.get(year);
        
        String[] monthNames = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", 
                              "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        
        ArrayList<String> months = new ArrayList<>(Arrays.asList(monthNames));
        ArrayList<Double> paidList = new ArrayList<>();
        ArrayList<Double> dueList = new ArrayList<>();
        ArrayList<Double> incomeList = new ArrayList<>();
        
        boolean hasData = false;
        for (int i = 0; i < 12; i++) {
            paidList.add(yearData.totalPaid[i]);
            dueList.add(yearData.totalDue[i]);
            incomeList.add(yearData.totalIncome[i]);
            
            if (yearData.totalPaid[i] > 0 || yearData.totalDue[i] > 0 || yearData.totalIncome[i] > 0) {
                hasData = true;
            }
        }
        
        double maxValue = 10000;
        if (hasData) {
            maxValue = Math.max(
                Collections.max(paidList),
                Math.max(Collections.max(dueList), Collections.max(incomeList))
            );
        }
        double yAxisMax = Math.ceil(maxValue / 5000) * 5000;
        if (yAxisMax < 10000) yAxisMax = 10000;
        
        chart.getStyler().setLegendPosition(Styler.LegendPosition.OutsideE);
        chart.getStyler().setLegendVisible(true);
        chart.getStyler().setDefaultSeriesRenderStyle(CategorySeries.CategorySeriesRenderStyle.Line);
        chart.getStyler().setOverlapped(true);
        chart.getStyler().setMarkerSize(10);
        
        chart.getStyler().setChartBackgroundColor(Color.WHITE);
        chart.getStyler().setPlotBackgroundColor(new Color(248, 249, 250));
        chart.getStyler().setPlotGridLinesVisible(true);
        chart.getStyler().setPlotGridLinesColor(new Color(233, 236, 239));
        chart.getStyler().setPlotGridLinesStroke(new BasicStroke(1.5f));
        
        chart.getStyler().setAxisTickLabelsFont(new Font("Times New Roman", Font.PLAIN, 16));
        chart.getStyler().setAxisTitleFont(new Font("Times New Roman", Font.BOLD, 20));
        chart.getStyler().setChartTitleFont(new Font("Times New Roman", Font.BOLD, 28));
        chart.getStyler().setLegendFont(new Font("Times New Roman", Font.PLAIN, 16));
        chart.getStyler().setLegendBackgroundColor(Color.WHITE);
        chart.getStyler().setLegendBorderColor(new Color(200, 200, 200));
        chart.getStyler().setLegendPadding(10);
        
        chart.getStyler().setChartPadding(25);
        chart.getStyler().setChartTitlePadding(30);
        chart.getStyler().setPlotMargin(20);
        chart.getStyler().setAxisTickPadding(12);
        chart.getStyler().setAxisTitlePadding(20);
        
        chart.getStyler().setYAxisDecimalPattern("₱#,##0");
        chart.getStyler().setYAxisMin(0.0);
        chart.getStyler().setYAxisMax(yAxisMax);
        chart.getStyler().setXAxisLabelRotation(0);
        
        chart.getStyler().setSeriesLines(new BasicStroke[]{
            new BasicStroke(3.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND),
            new BasicStroke(3.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND),
            new BasicStroke(3.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)
        });
        
        if (hasData) {
            chart.addSeries("Total Amount Paid", months, paidList);
            chart.addSeries("Total Amount Due", months, dueList);
            chart.addSeries("Total Income", months, incomeList);
            
            Color brightBlue = new Color(13, 110, 253);
            Color vibrantRed = new Color(220, 53, 69);
            Color richPurple = new Color(111, 66, 193);
            
            chart.getStyler().setSeriesColors(new Color[]{brightBlue, vibrantRed, richPurple});
        } else {
            chart.addSeries("No Data Yet", months, paidList);
            chart.getStyler().setSeriesColors(new Color[]{new Color(173, 181, 189)});
        }
        
        return new XChartPanel<>(chart);
    }
    
    private JPanel createNavigationPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 15));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        
        JButton prevButton = new JButton("◀ Previous");
        prevButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        prevButton.setFocusPainted(false);
        prevButton.setPreferredSize(new Dimension(150, 45));
        prevButton.setBackground(new Color(108, 117, 125));
        prevButton.setForeground(Color.WHITE);
        prevButton.setBorderPainted(false);
        prevButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        prevButton.addActionListener(e -> {
            if (currentYear > 2025) {
                currentYear--;
                updateChart();
            }
        });
        
        prevButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (currentYear > 2025) {
                    prevButton.setBackground(new Color(90, 98, 104));
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                prevButton.setBackground(new Color(108, 117, 125));
            }
        });
        
        yearLabel = new JLabel(String.valueOf(currentYear));
        yearLabel.setFont(new Font("Times New Roman", Font.BOLD, 36));
        yearLabel.setForeground(new Color(33, 37, 41));
        yearLabel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(222, 226, 230), 2, true),
            BorderFactory.createEmptyBorder(10, 30, 10, 30)
        ));
        yearLabel.setBackground(new Color(248, 249, 250));
        yearLabel.setOpaque(true);
        
        JButton nextButton = new JButton("Next ▶");
        nextButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        nextButton.setFocusPainted(false);
        nextButton.setPreferredSize(new Dimension(150, 45));
        nextButton.setBackground(new Color(13, 110, 253));
        nextButton.setForeground(Color.WHITE);
        nextButton.setBorderPainted(false);
        nextButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nextButton.addActionListener(e -> {
            if (currentYear < 2030) {
                currentYear++;
                updateChart();
            }
        });
        
        nextButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (currentYear < 2030) {
                    nextButton.setBackground(new Color(10, 88, 202));
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nextButton.setBackground(new Color(13, 110, 253));
            }
        });
        
        panel.add(prevButton);
        panel.add(yearLabel);
        panel.add(nextButton);
        
        return panel;
    }
    
    private void updateChart() {
        JPanel mainPanel = (JPanel) getContentPane().getComponent(1);
        mainPanel.remove(chartPanel);
        chartPanel = createChartPanel(currentYear);
        mainPanel.add(chartPanel, BorderLayout.CENTER);
        yearLabel.setText(String.valueOf(currentYear));
        revalidate();
        repaint();
    }


// ============= SSS HEADER PANEL =============
class SSSHeaderPanel extends JPanel {
    
    private String userCrn;
    private String sssNumber;
    private JFrame parentFrame;
    private JButton backButton;
    
    public SSSHeaderPanel(JFrame parentFrame, String userCrn, String sssNumber) {
        this.parentFrame = parentFrame;
        this.userCrn = userCrn;
        this.sssNumber = sssNumber;
        
        setLayout(new BorderLayout());
        setBackground(new Color(0, 51, 102));
        setPreferredSize(new Dimension(0, 75));
        
        JPanel leftPanel = createLeftPanel();
        add(leftPanel, BorderLayout.WEST);
        
        JPanel rightPanel = createRightPanel();
        add(rightPanel, BorderLayout.EAST);
    }
    
    private JPanel createLeftPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panel.setBackground(new Color(0, 51, 102));
        
        try {
            ImageIcon logoIcon = new ImageIcon(getClass().getResource("/Images/Adobe Express - file (2).png"));
            
            if (logoIcon.getIconWidth() > 0) {
                Image img = logoIcon.getImage();
                Image scaledImg = img.getScaledInstance(55, 55, Image.SCALE_SMOOTH);
                logoIcon = new ImageIcon(scaledImg);
                
                JLabel logoLabel = new JLabel(logoIcon);
                panel.add(logoLabel);
            } else {
                JLabel logoPlaceholder = createLogoPlaceholder();
                panel.add(logoPlaceholder);
            }
        } catch (Exception e) {
            System.err.println("Could not load logo: " + e.getMessage());
            JLabel logoPlaceholder = createLogoPlaceholder();
            panel.add(logoPlaceholder);
        }
        
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(new Color(0, 51, 102));
        
        JLabel topText = new JLabel("Republic of the Philippines");
        topText.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        topText.setForeground(Color.WHITE);
        
        JLabel bottomText = new JLabel("SOCIAL SECURITY SYSTEM");
        bottomText.setFont(new Font("Times New Roman", Font.BOLD, 16));
        bottomText.setForeground(Color.WHITE);
        
        textPanel.add(Box.createVerticalGlue());
        textPanel.add(topText);
        textPanel.add(Box.createRigidArea(new Dimension(0, 3)));
        textPanel.add(bottomText);
        textPanel.add(Box.createVerticalGlue());
        
        panel.add(textPanel);
        
        return panel;
    }
    
    private JLabel createLogoPlaceholder() {
        JLabel placeholder = new JLabel("SSS");
        placeholder.setPreferredSize(new Dimension(55, 55));
        placeholder.setHorizontalAlignment(SwingConstants.CENTER);
        placeholder.setVerticalAlignment(SwingConstants.CENTER);
        placeholder.setFont(new Font("Times New Roman", Font.BOLD, 16));
        placeholder.setForeground(new Color(0, 51, 102));
        placeholder.setBackground(Color.WHITE);
        placeholder.setOpaque(true);
        placeholder.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        return placeholder;
    }
    
    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 17));
        panel.setBackground(new Color(0, 51, 102));
        
        backButton = new JButton();
        
        // Load the replay icon
        try {
            ImageIcon replayIcon = new ImageIcon(getClass().getResource("/Images/replay (1).png"));
            
            // Resize icon to fit button nicely
            if (replayIcon.getIconWidth() > 0) {
                Image img = replayIcon.getImage();
                Image scaledImg = img.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
                replayIcon = new ImageIcon(scaledImg);
                backButton.setIcon(replayIcon);
            } else {
                // Fallback to arrow if icon not found
                backButton.setText("⬅");
                backButton.setFont(new Font("Arial", Font.BOLD, 20));
            }
        } catch (Exception e) {
            // Fallback to arrow if error loading icon
            System.err.println("Could not load replay icon: " + e.getMessage());
            backButton.setText("⬅");
            backButton.setFont(new Font("Arial", Font.BOLD, 20));
        }
        
        backButton.setPreferredSize(new Dimension(60, 40));
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(new Color(0, 51, 102));
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        backButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                backButton.setBackground(new Color(230, 230, 230));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                backButton.setBackground(Color.WHITE);
            }
        });
        
        backButton.addActionListener(e -> {
            Source.Main_Page main_page = new Source.Main_Page(userCrn, sssNumber);
            main_page.setVisible(true);
            SwingUtilities.invokeLater(() -> parentFrame.dispose());
        });
        
        panel.add(backButton);
        
        return panel;
    }
    
    public void setBackButtonAction(ActionListener action) {
        for (ActionListener al : backButton.getActionListeners()) {
            backButton.removeActionListener(al);
        }
        backButton.addActionListener(action);
    }
    
    public JButton getBackButton() {
        return backButton;
    }
}


    


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Contribution_Summary.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Contribution_Summary.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Contribution_Summary.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Contribution_Summary.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Contribution_Summary(userCrn, sssNumber).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
