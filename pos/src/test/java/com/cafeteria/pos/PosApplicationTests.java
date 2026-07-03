package com.cafeteria.pos;

import com.cafeteria.pos.modules.products.DTOs.request.CreateProductRequest;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
class PosApplicationTests {

	@Test
	void contextLoads() {
	}

 /*   @Test
    void shouldThrowException_whenPriceAndMarginBothProvided() {
        CreateProductRequest req = new CreateProductRequest(
                "Café",
                BigDecimal.valueOf(100),
                BigDecimal.valueOf(150),
                BigDecimal.valueOf(20),
                null,
                List.of()
        );

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> productService.validateProduct(req)
        );

        assertEquals("Debe enviar precio o margen, pero no ambos", ex.getMessage());
    }
*/
}
