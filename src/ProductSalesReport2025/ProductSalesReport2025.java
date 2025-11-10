package ProductSalesReport2025;

import ProductSalesReport2025.ProductSales;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductSalesTests {

    private ProductSales ps;

    @BeforeEach
    void setup() {
        // Sample valid sales data
        int[][] sampleSales = {
                {100, 120, 130}, // Product 1 sales
                {90, 110, 105},  // Product 2 sales
                {80, 95, 100}    // Product 3 sales
        };

        ps = new ProductSales();
    }

    @Test
    void testTotalSalesForProduct() {
        int totalProduct1 = ps.getTotalSalesForProduct(0);
        assertEquals(350, totalProduct1); // 100+120+130=350
    }

    @Test
    void testTotalSales() {
        int totalSales = ps.getTotalSales();
        assertEquals(100+120+130 + 90+110+105 + 80+95+100, totalSales);
    }

    @Test
    void testInvalidProductIndex() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            ps.getProductSales(5);
        });
        assertEquals("Invalid product index", exception.getMessage());
    }

    @Test
    void testEmptySalesDataException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new ProductSales();
        });
        assertEquals("Sales data cannot be empty", exception.getMessage());
    }
}
