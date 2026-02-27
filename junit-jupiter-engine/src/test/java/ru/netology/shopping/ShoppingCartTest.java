package ru.netology.shopping;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    @Test
    void testAddProduct_singleItem_success() {
        // given: создаём корзину
        ShoppingCart cart = new ShoppingCart();

        // when: добавляем 2л молока (номер 0, цена 85руб)
        cart.addProduct(0, 2);

        // then: проверяем результаты
        assertEquals(170, cart.getSumProducts(), "Сумма должна быть 2 * 85 = 170 руб.");
        assertArrayEquals(new int[]{2, 0, 0, 0, 0, 0, 0, 0, 0, 0}, cart.getBasket(), "В корзине должно быть 2 молока");
    }

    @Test
    void testAddProduct_multipleItems_success() {
        // given: создаём корзину
        ShoppingCart cart = new ShoppingCart();

        // when: добавляем 3 хлеба (67 руб), 1 крупу (80 руб)
        cart.addProduct(1, 3);
        cart.addProduct(2, 1);

        // then: проверяем результат
        assertEquals(281, cart.getSumProducts(), "Сумма: 3*67 + 1*80 = 281 руб.");
        int[] expectedBasket = new int[]{0, 3, 1, 0, 0, 0, 0, 0, 0, 0};
        assertArrayEquals(expectedBasket, cart.getBasket(), "Корзина должна содержать 3 хлеба и 1 крупу");
    }

    @Test
    void testGetCartSummary_nonEmptyCart_success() {
        // given: корзина с курицей (2кг, 500 руб/кг) и картофелем (5 кг, 46 руб/кг)
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(3, 2);
        cart.addProduct(5, 5);

        // when: получаем отчёт о корзине
        String summary = cart.getCartSummary();

        // then: проверяем содержимое отчета
        assertTrue(summary.contains("Курица (1 кг) 2 шт. 500 руб/шт. 1000 в сумме"), "Должен быть указан товар 'Курица'");
        assertTrue(summary.contains("Картофель (1 кг) 5 шт. 46 руб/шт. 230 в сумме"), "Должен быть указан товар 'Картофель'");
        assertTrue(summary.contains("Итого: 1230 руб."), "Итоговая сумма должна быть 1230 руб.");
    }

    @Test
    void testAddProduct_invalidProductNumber_throwsException() {
        // given: создаём корзину
        ShoppingCart cart = new ShoppingCart();

        // when & then: проверяем обработку неверного номера товара
        assertThrows(IllegalArgumentException.class,
                () -> cart.addProduct(-1, 1),
                "Должен выбрасывать исключение при отрицательном номере товара");

        assertThrows(IllegalArgumentException.class,
                () -> cart.addProduct(10, 1),
                "Должен выбрасывать исключение при номере товара > 9");
    }

    @Test
    void testAddProduct_negativeQuantity_throwsException() {
        // given: создаём корзину
        ShoppingCart cart = new ShoppingCart();

        // when & then: проверяем обработку отрицательного количества
        assertThrows(IllegalArgumentException.class,
                () -> cart.addProduct(0, -1),
                "Должен выбрасывать исключение при отрицательном количестве товара");
    }
}