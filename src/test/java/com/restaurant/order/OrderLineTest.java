package com.restaurant.order;

import com.restaurant.exception.InvalidQuantityException;
import com.restaurant.model.Drink;
import com.restaurant.model.MenuItem;
import com.restaurant.model.Money;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderLineTest {

    private final MenuItem ayran = new Drink("D1", "Ayran", Money.of("30"));

    @Test
    void getSubtotal_isUnitPriceTimesQuantity() {
        OrderLine line = new OrderLine(ayran, 3);
        assertEquals(Money.of("90"), line.getSubtotal());
    }

    @Test
    void getTax_usesTaxRateOfItem() {
        OrderLine line = new OrderLine(ayran, 3);
        assertEquals(Money.of("18"), line.getTax());
    }

    @Test
    void withAddedQuantity_returnsLineWithSumOfQuantities() {
        OrderLine line = new OrderLine(ayran, 2).withAddedQuantity(3);
        assertEquals(5, line.getQuantity());
    }

    @Test
    void constructor_withZeroQuantity_throwsInvalidQuantityException() {
        assertThrows(InvalidQuantityException.class, () -> new OrderLine(ayran, 0));
    }

    @Test
    void withAddedQuantity_negativeResult_throwsInvalidQuantityException() {
        OrderLine line = new OrderLine(ayran, 2);
        assertThrows(InvalidQuantityException.class, () -> line.withAddedQuantity(-5));
    }
}
