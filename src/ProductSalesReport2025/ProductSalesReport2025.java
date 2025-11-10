package ProductSalesReport2025;

public class ProductSalesReport2025 {

    public static void main(String[] args) {

        int[][] productSalesData = {
                {300, 250},
                {150, 200},
                {700, 600}
        };

        // Pass the data to the ProductSales constructor
        ProductSales ps = new ProductSales(productSalesData);

        System.out.println("PRODUCT SALES REPORT 2025");
        System.out.println("----------------------------");
        System.out.println("Total Sales: " + ps.getTotalSales());
        System.out.println("Average Sales: " + Math.round(ps.getAverageSales()));
        System.out.println("Maximum Sale: " + ps.getMaxSale());
        System.out.println("Minimum Sale: " + ps.getMinSale());
        System.out.println("Sales Over Limit: " + ps.getSalesOverLimit());
        System.out.println("Sales Under Limit: " + ps.getSalesUnderLimit());
        System.out.println("Products Processed: " + ps.getProductsProcessed());
    }
}
