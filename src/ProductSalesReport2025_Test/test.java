package ProductSalesReport2025_Test;

import ProductSalesReport2025.ProductSales;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProductSalesTests {

    private ProductSales ps;

    @BeforeEach
    void setup() {
        int[][] data = {
                {300, 150, 700},
                {250, 200, 600}
        };
        ps = new ProductSales(data);
    }

    @Test
    void totalSales_ReturnsTotal() {
        assertEquals(2200, ps.getTotalSales());
    }

    @Test
    void averageSales_ReturnsAverage() {
        assertEquals(367, Math.round(ps.getAverageSales()));
    }

    @Test
    void maxSale_ReturnsMaximum() {
        assertEquals(700, ps.getMaxSale());
    }

    @Test
    void minSale_ReturnsMinimum() {
        assertEquals(150, ps.getMinSale());
    }

    @Test
    void salesOverLimit_ReturnsCount() {
        assertEquals(2, ps.getSalesOverLimit());
    }

    @Test
    void salesUnderLimit_ReturnsCount() {
        assertEquals(4, ps.getSalesUnderLimit());
    }

    @Test
    void productsProcessed_ReturnsCount() {
        assertEquals(6, ps.getProductsProcessed());
    }
}
