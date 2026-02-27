package ru.netology.shopping;

import java.util.Arrays;

public class ShoppingCart {
    private final String[] products = {"Молоко (1 л)", "Хлеб (400 г)", "Гречневая крупа (800 г)",
            "Курица (1 кг)", "Томаты (1 кг)", "Картофель (1 кг)",
            "Салат (1 шт.)", "Бананы (1 кг)", "Яйца (10 шт.)", "Макароны (450 г)"};
    private final int[] prices = {85, 67, 80, 500, 440, 46, 70, 150, 110, 90};
    private final int[] basket = new int[products.length];
    private int sumProducts = 0;

    public void addProduct(int productNumber, int productCount) {
        if (productNumber < 0 || productNumber >= products.length) {
            throw new IllegalArgumentException("Неверный номер товара");
        }
        if (productCount < 0) {
            throw new IllegalArgumentException("Количество товара не может быть отрицательным");
        }
        basket[productNumber] += productCount;
        sumProducts += productCount * prices[productNumber];
    }

    public String getCartSummary() {
        StringBuilder summary = new StringBuilder("Ваша корзина: \n");
        for (int i = 0; i < basket.length; i++) {
            if (basket[i] > 0) {
                summary.append(products[i]).append(" ")
                        .append(basket[i]).append(" шт. ")
                        .append(prices[i]).append(" руб/шт. ")
                        .append(basket[i] * prices[i]).append(" в сумме\n");
            }
        }
        summary.append("Итого: ").append(sumProducts).append(" руб.");
        return summary.toString();
    }

    public int getSumProducts() { return sumProducts; }
    public int[] getBasket() { return Arrays.copyOf(basket, basket.length); }
    public String[] getProducts() { return Arrays.copyOf(products, products.length); }
    public int[] getPrices() { return Arrays.copyOf(prices, prices.length); }
}