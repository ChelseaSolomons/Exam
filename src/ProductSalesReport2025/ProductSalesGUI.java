package ProductSalesReport2025;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class ProductSalesGUI extends JFrame {

    private JTextArea textArea;
    private JLabel yearsProcessedLabel;
    private int[][] productSales = {
            {300, 250},
            {150, 200},
            {700, 600}
    };

    public ProductSalesGUI() {
        setTitle("Product Sales Application");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem loadItem = new JMenuItem("Load Product Data");
        loadItem.addActionListener(e -> loadProductData());
        JMenuItem saveItem = new JMenuItem("Save Product Data");
        saveItem.addActionListener(e -> saveProductData());
        JMenuItem clearItem = new JMenuItem("Clear");
        clearItem.addActionListener(e -> clearData());

        toolsMenu.add(loadItem);
        toolsMenu.add(saveItem);
        toolsMenu.add(clearItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        JPanel buttonPanel = new JPanel();
        JButton loadBtn = new JButton("Load Products Data");
        loadBtn.addActionListener(e -> loadProductData());
        JButton saveBtn = new JButton("Save Product Data");
        saveBtn.addActionListener(e -> saveProductData());
        buttonPanel.add(loadBtn);
        buttonPanel.add(saveBtn);

        add(buttonPanel, BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setEditable(false);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        yearsProcessedLabel = new JLabel("Years Processed: 0");
        add(yearsProcessedLabel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void loadProductData() {
        ProductSales ps = new ProductSales();  // pass the data
        int total = Integer.parseInt(ps.GetTotalSales());
        double avg = ps.GetAverageSales();
        int overLimit = ps.GetSalesOverLimit();
        int underLimit = ps.GetSalesUnderLimit();

        textArea.setText("DATA LOG\n");
        textArea.append("Total Sales: " + total + "\n");
        textArea.append("Average Sales: " + Math.round(avg) + "\n");
        textArea.append("Sales over limit: " + overLimit + "\n");
        textArea.append("Sales under limit: " + underLimit + "\n");

        yearsProcessedLabel.setText("Years Processed: " + ps.GetProductsProcessed());
    }

    private void saveProductData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data.txt"))) {
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(this, "Data saved to data.txt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearData() {
        textArea.setText("");
        yearsProcessedLabel.setText("Years Processed: 0");
    }

    public static void main(String[] args) {
        new ProductSalesGUI();
    }
}

