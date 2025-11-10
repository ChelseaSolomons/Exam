public class ProductSales {

    private int[][] productSales;
    private int salesLimit = 500;

    // Constructor
    public ProductSales() {
        int[][] salesData = new int[0][];
        if (salesData == null || salesData.length == 0) {
            throw new IllegalArgumentException("Sales data cannot be empty");
        }
        this.productSales = salesData;
    }

    // Total sales
    public int getTotalSales() {
        int total = 0;
        for (int[] row : productSales) {
            for (int val : row) total += val;
        }
        return total;
    }

    // Average sales
    public double getAverageSales() {
        int total = getTotalSales();
        int count = 0;
        for (int[] row : productSales) count += row.length;
        return count == 0 ? 0 : (double) total / count;
    }

    // Maximum sale
    public int getMaxSale() {
        int max = Integer.MIN_VALUE;
        for (int[] row : productSales) {
            for (int val : row) if (val > max) max = val;
        }
        return max;
    }

    // Minimum sale
    public int getMinSale() {
        int min = Integer.MAX_VALUE;
        for (int[] row : productSales) {
            for (int val : row) if (val < min) min = val;
        }
        return min;
    }

    // Count sales above limit
    public int getSalesOverLimit() {
        int count = 0;
        for (int[] row : productSales) {
            for (int val : row) if (val > salesLimit) count++;
        }
        return count;
    }

    public int getSalesUnderLimit() {
        int count = 0;
        for (int[] row : productSales) {
            for (int val : row) if (val <= salesLimit) count++;
        }
        return count;
    }

    public int getProductsProcessed() {
        int count = 0;
        for (int[] row : productSales) count += row.length;
        return count;
    }

    public int[][] getProductSales() {
        return productSales;
    }

    public String GetTotalSales() {
        return "";
    }

    public float GetAverageSales() {
        return 0;
    }

    public String GetMaxSale() {
        return "";
    }

    public String GetMinSale() {
        return "";
    }

    public int GetSalesOverLimit() {
        return Integer.parseInt("");
    }

    public int GetSalesUnderLimit() {
        return Integer.parseInt("");
    }

    public String GetProductsProcessed() {
        return null;
    }

    public float AverageSales(int[][] data) {
        return 0;
    }

    public int MaxSale(int[][] data) {
        return 0;
    }

    public int MinSale(int[][] data) {
        return 0;
    }
}



private int[][] productSales;
private int salesLimit = 500;

// Constructor

public int GetTotalSales() {
    int total = 0;
    for (int[] row : productSales) {
        for (int val : row) total += val;
    }
    return total;
}

public double GetAverageSales() {
    int total = GetTotalSales();
    int count = 0;
    for (int[] row : productSales) count += row.length;
    return (double) total / count;
}

public int GetMaxSale() {
    int max = productSales[0][0];
    for (int[] row : productSales) {
        for (int val : row) if (val > max) max = val;
    }
    return max;
}

public int GetMinSale() {
    int min = productSales[0][0];
    for (int[] row : productSales) {
        for (int val : row) if (val < min) min = val;
    }
    return min;
}

public int GetSalesOverLimit() {
    int count = 0;
    for (int[] row : productSales) {
        for (int val : row) if (val > salesLimit) count++;
    }
    return count;
}

public int GetSalesUnderLimit() {
    int count = 0;
    for (int[] row : productSales) {
        for (int val : row) if (val <= salesLimit) count++;
    }
    return count;
}

public int GetProductsProcessed() {
    int count = 0;
    for (int[] row : productSales) count += row.length;
    return count;
};

void main() {
}


