package ru.netology.shopping;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        Scanner sc = new Scanner(System.in);

        System.out.println("Список возможных товаров для покупки");
        String[] products = cart.getProducts();
        int[] prices = cart.getPrices();
        for (int i = 0; i < products.length; i++) {
            System.out.println((i + 1) + ". " + products[i] + ", " + prices[i] + " руб/шт.");
        }

        while (true) {
            System.out.println("Выберите товар и его количество или введите end");
            String input = sc.nextLine();

            if (input.equals("end") || input.equals("утв")) {
                break;
            }

            String[] parts = input.split(" ");
            int productNumber = Integer.parseInt(parts[0]) - 1;
            int productCount = Integer.parseInt(parts[1]);
            cart.addProduct(productNumber, productCount);
        }

        System.out.println(cart.getCartSummary());
    }
}