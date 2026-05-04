package com.demo.day8;

import java.util.Scanner;

public class ShopEasyApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();

        while (true) {
            System.out.println("\n==== ShopEasy Menu ====");
            System.out.println("1. Add Product to Cart");
            System.out.println("2. Remove Product from Cart");
            System.out.println("3. Update Quantity");
            System.out.println("4. Display Cart");
            System.out.println("5. Calculate Total");
            System.out.println("6. Apply Discount");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Product ID: ");
                        String pid = sc.next();

                        System.out.print("Enter Product Name: ");
                        String name = sc.next();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Category: ");
                        String category = sc.next();

                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();

                        Product product = new Product(pid, name, price, category);
                        cart.addToCart(product, qty);

                        System.out.println("✅ Product added successfully");
                        break;

                    case 2:
                        System.out.print("Enter Product ID to remove: ");
                        pid = sc.next();

                        System.out.print("Enter quantity to remove: ");
                        qty = sc.nextInt();

                        cart.removeFromCart(pid, qty);
                        System.out.println("✅ Product updated");
                        break;

                    case 3:
                        System.out.print("Enter Product ID: ");
                        pid = sc.next();

                        System.out.print("Enter new quantity: ");
                        qty = sc.nextInt();

                        cart.updateQuantity(pid, qty);
                        System.out.println("✅ Quantity updated");
                        break;

                    case 4:
                        cart.displayCart();
                        break;

                    case 5:
                        System.out.println("Total Amount: ₹" + cart.calculateTotal());
                        break;

                    case 6:
                        System.out.println("1. Percentage Discount");
                        System.out.println("2. Fixed Discount");
                        int d = sc.nextInt();

                        if (d == 1) {
                            System.out.print("Enter percentage: ");
                            double percent = sc.nextDouble();
                            Discount pd = new PercentageDiscount(percent);
                            System.out.println("Payable Amount: ₹" +
                                    cart.calculateTotalWithDiscount(pd));
                        } else {
                            System.out.print("Enter discount amount: ");
                            double amt = sc.nextDouble();
                            Discount fd = new FixedDiscount(amt);
                            System.out.println("Payable Amount: ₹" +
                                    cart.calculateTotalWithDiscount(fd));
                        }
                        break;

                    case 7:
                        System.out.println("Thank you for shopping with ShopEasy!");
                        sc.close();
                        return;

                    default:
                        System.out.println("❌ Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("⚠ Error: " + e.getMessage());
            }
        }
    }
}
