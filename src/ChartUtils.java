import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ChartUtils {

    public static ChartPanel createBarChart(String title, String xLabel, String yLabel, String sql) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // x = rs.getString(1), y = rs.getDouble(2)
                dataset.addValue(rs.getDouble(2), yLabel, rs.getString(1));
            }

        } catch (Exception e) {
            e.printStackTrace(); // For debugging
        }

        JFreeChart chart = ChartFactory.createBarChart(title, xLabel, yLabel, dataset);
        return new ChartPanel(chart);
    }

    public static ChartPanel createPieChart(String title, String sql) {
        DefaultPieDataset dataset = new DefaultPieDataset();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                dataset.setValue(rs.getString(1), rs.getDouble(2));
            }

        } catch (Exception e) {
            e.printStackTrace(); // For debugging
        }

        JFreeChart chart = ChartFactory.createPieChart(title, dataset);
        return new ChartPanel(chart);
    }
    
}


