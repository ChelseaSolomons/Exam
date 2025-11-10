package ProductSalesReport2025;

public class ProductSales {
    private int[][] salesData;
    private int limit = 500;

    // Constructor accepting sales data
    public ProductSales() {
        if (salesData == null || salesData.length == 0) {
            throw new IllegalArgumentException("Sales data cannot be empty");
        }
        this.salesData = salesData;
    }

    // Get sales for a specific product
    public int[] getProductSales(int productIndex) {
        if (productIndex < 0 || productIndex >= salesData.length) {
            throw new IllegalArgumentException("Invalid product index");
        }
        return salesData[productIndex];
    }

    // Total sales for a product
    public int getTotalSalesForProduct(int productIndex) {
        int[] productSales = getProductSales(productIndex);
        int total = 0;
        for (int sale : productSales) {
            total += sale;
        }
        return total;
    }

    // Overall total sales
    public int getTotalSales() {
        int total = 0;
        for (int[] productSales : salesData) {
            for (int sale : productSales) {
                total += sale;
            }
        }
        return total;
    }

    // Average sale per product
    public float getAverageSales() {
        int total = getTotalSales();
        int count = 0;
        for (int[] productSales : salesData) {
            count += productSales.length;
        }
        return (float) total / count;
    }

    // Maximum sale
    public int getMaxSale() {
        int max = Integer.MIN_VALUE;
        for (int[] productSales : salesData) {
            for (int sale : productSales) {
                if (sale > max) max = sale;
            }
        }
        return max;
    }

    // Minimum sale
    public int getMinSale() {
        int min = Integer.MAX_VALUE;
        for (int[] productSales : salesData) {
            for (int sale : productSales) {
                if (sale < min) min = sale;
            }
        }
        return min;
    }

    // Number of sales over limit
    public int getSalesOverLimit() {
        int count = 0;
        for (int[] productSales : salesData) {
            for (int sale : productSales) {
                if (sale > limit) count++;
            }
        }
        return count;
    }

    // Number of sales under limit
    public int getSalesUnderLimit() {
        int count = 0;
        for (int[] productSales : salesData) {
            for (int sale : productSales) {
                if (sale < limit) count++;
            }
        }
        return count;
    }

    // Number of products processed
    public int getProductsProcessed() {
        return salesData.length;
    }

    public String GetTotalSales() {
        return "";
    }

    public double GetAverageSales() {
        return 0;
    }

    public int GetSalesOverLimit() {
        return 0;
    }

    public int GetSalesUnderLimit() {
        return 0;
    }

    public String GetProductsProcessed() {
        return null;
    }

    public int TotalSales(int[][] salesData) {
        return 0;
    }

    public double AverageSales(int[][] salesData) {
        return 0;
    }

    public int MaxSale(int[][] salesData) {
        return 0;
    }

    public int MinSale(int[][] salesData) {
        return 0;
    }
}
