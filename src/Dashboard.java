import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Dashboard extends JFrame {
    public Dashboard() {
        setTitle("Pizza Sales Dashboard");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel statsPanel = new JPanel(new GridLayout(2, 3));
        try (Connection conn = DBConnection.getConnection()) {
            statsPanel.add(new JLabel("Total Revenue: $" + query(conn, "SELECT SUM(total_price) FROM sales")));
            statsPanel.add(new JLabel("Avg Order Value: $" + query(conn, "SELECT SUM(total_price)/COUNT(DISTINCT order_id) FROM sales")));
            statsPanel.add(new JLabel("Total Pizzas Sold: " + query(conn, "SELECT SUM(quantity) FROM sales")));
            statsPanel.add(new JLabel("Total Orders: " + query(conn, "SELECT COUNT(DISTINCT order_id) FROM sales")));
            statsPanel.add(new JLabel("Avg Pizzas per Order: " + query(conn, "SELECT SUM(quantity)/COUNT(DISTINCT order_id) FROM sales")));
            statsPanel.add(new JLabel("Busiest Day: " + query(conn, "SELECT order_day FROM sales GROUP BY order_day ORDER BY COUNT(*) DESC LIMIT 1")));
        } catch (Exception e) {
            statsPanel.add(new JLabel("Error loading data:" + e.getMessage()));
        }
        add(statsPanel, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Daily Orders", ChartUtils.createBarChart(
                "Daily Orders", "Date", "Orders",
                "SELECT order_date, COUNT(*) AS Orders FROM sales GROUP BY order_date"));

        tabs.add("Monthly Orders", ChartUtils.createBarChart(
                "Monthly Orders", "Month", "Orders",
                "SELECT MONTH(order_date) AS Month, COUNT(*) AS Orders FROM sales GROUP BY MONTH(order_date)"));

        tabs.add("Sales by Category", ChartUtils.createPieChart(
                "Sales by Category",
                "SELECT pizza_category, SUM(total_price) FROM sales GROUP BY pizza_category"));

        tabs.add("Sales by Size", ChartUtils.createPieChart(
                "Sales by Size",
                "SELECT pizza_size, SUM(total_price) FROM sales GROUP BY pizza_size"));

        tabs.add("Top 5 Bestsellers", ChartUtils.createBarChart(
                "Top 5 Pizza Categories", "Category", "Revenue",
                "SELECT pizza_category, SUM(total_price) AS Revenue FROM sales GROUP BY pizza_category ORDER BY Revenue DESC LIMIT 5"));

        tabs.add("Worst 5 Sellers", ChartUtils.createBarChart(
                "Worst 5 Pizza Categories", "Category", "Revenue",
                "SELECT pizza_category, SUM(total_price) AS Revenue FROM sales GROUP BY pizza_category ORDER BY Revenue ASC LIMIT 5"));
        add(tabs, BorderLayout.CENTER);
        setVisible(true);
    }

    private String query(Connection conn, String sql) throws SQLException {
        ResultSet rs = conn.createStatement().executeQuery(sql);
        return rs.next() ? rs.getString(1) : "0";
    }
    public static void main(String[] args){
        new Dashboard();
    }
}
