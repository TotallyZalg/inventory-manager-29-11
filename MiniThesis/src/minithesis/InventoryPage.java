package minithesis;

import javax.swing.*;
import java.awt.*;

public class InventoryPage {

    JFrame invFrame = new JFrame("Inventory Manager");
    JTabbedPane tabs = new JTabbedPane();

    public InventoryPage() {

        invFrame.setSize(360, 720);
        invFrame.setLayout(new BorderLayout());
        invFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        invFrame.setLocationRelativeTo(null);
        invFrame.getContentPane().setBackground(new Color(50, 50, 50));

        tabs.setBackground(new Color(50, 50, 50));
        tabs.setForeground(Color.WHITE);

        tabs.addTab("Products", new ProductsPanel());
        tabs.addTab("Stocks", new StocksPanel());
        tabs.addTab("Suppliers", new SuppliersPanel());
        tabs.addTab("Sales", new SalesPanel());

        invFrame.add(tabs, BorderLayout.CENTER);
        invFrame.setVisible(true);
    }
}