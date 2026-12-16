
import java.util.*;

public class Cart {

    LinkedList<Product> cartItems = new LinkedList<>();

    HashMap<String, Integer> quantities = new HashMap<>();

    Stack<String> actionHistory = new Stack<>();

    Queue<String> orderQueue = new LinkedList<>();

    // Add product to cart
    
    public void addToCart(Product product) {

        String productId = product.Product_Id;

        if (quantities.containsKey(productId)) {

            int currentQuantity = quantities.get(productId);
            quantities.put(productId, currentQuantity + 1);

            System.out.println("\nProduct quantity increased!");
            System.out.println("Quantity: " + quantities.get(productId));

        } else {

            cartItems.add(product);
            quantities.put(productId, 1);

            System.out.println("\nProduct added to cart successfully!");
        }

        // Store every add action in Stack
        actionHistory.push(productId);
    }

    
// View cart
    public void viewCart() {

        if (cartItems.isEmpty()) {
            System.out.println("\nYour cart is empty!");
            return;
        }

        double grandTotal = 0;

        System.out.println("\n============================== YOUR SHOPPING CART ==============================");

        System.out.println("+------------+--------------------------------------------------+----------+----------+------------+");
        System.out.printf("| %-10s | %-48s | %-8s | %-8s | %-10s |%n",
                "Product ID", "Product Name", "Price", "Quantity", "Subtotal");
        System.out.println("+------------+--------------------------------------------------+----------+----------+------------+");

        for (Product p : cartItems) {

            int quantity = quantities.get(p.Product_Id);
            double subtotal = p.Price * quantity;

            grandTotal += subtotal;

            System.out.printf("| %-10s | %-48s | %8.2f | %8d | %10.2f |%n",
                    p.Product_Id,
                    p.Product_Name,
                    p.Price,
                    quantity,
                    subtotal);
        }

        System.out.println("+------------+--------------------------------------------------+----------+----------+------------+");

        System.out.printf("%-75s %10.2f%n", "GRAND TOTAL:", grandTotal);

        System.out.println("=====================================================================================================");
    }

    public void undoLastAction() {

        if (actionHistory.isEmpty()) {
            System.out.println("\nNo cart action available to undo!");
            return;
        }

        // Get the last added product ID
        String productId = actionHistory.pop();

        int currentQuantity = quantities.get(productId);

        if (currentQuantity > 1) {

            quantities.put(productId, currentQuantity - 1);

        } else {

            quantities.remove(productId);

            cartItems.removeIf(p -> p.Product_Id.equals(productId));
        }

        System.out.println("\nLast cart action undone successfully!");
        System.out.println("Product ID: " + productId);
    }


    public void processOrders() {

        if (cartItems.isEmpty()) {
            System.out.println("\nYour cart is empty! Add products before placing an order.");
            return;
        }

        System.out.println("\n========== ORDER PROCESSING ==========");

        while (!cartItems.isEmpty()) {

            Product p = cartItems.removeFirst();

            int quantity = quantities.remove(p.Product_Id);

            orderQueue.add(p.Product_Id);

            System.out.println("\nOrder Processed Successfully!");
            System.out.println("Product ID: " + p.Product_Id);
            System.out.println("Product Name: " + p.Product_Name);
            System.out.println("Quantity: " + quantity);
            System.out.printf("Subtotal: %.2f%n", p.Price * quantity);
        }

        System.out.println("\nAll cart items have been processed!");
        System.out.println("Your cart is now empty.");
    }
    public void estimateUsageDuration(Scanner sc) {

        if (cartItems.isEmpty()) {
            System.out.println("\nYour cart is empty!");
            return;
        }

        System.out.println("\n========== PRODUCT USAGE DURATION ==========");

        for (Product p : cartItems) {

            System.out.println("\nProduct: " + p.Product_Name);

            String size = extractSize(p.Product_Name);

            double quantity = 0;
            String unit = "";

            if (size != null) {

                String[] parts = size.split(" ");
                quantity = Double.parseDouble(parts[0]);
                unit = parts[1];

                System.out.println("Available Size: " + size);

            } else {

                System.out.println("Product size unavailable.");

                while (true) {
                    try {
                        System.out.print("Enter product size: ");
                        quantity = Double.parseDouble(sc.nextLine());

                        if (quantity <= 0) {
                            System.out.println("Enter a valid size.");
                            continue;
                        }

                        break;

                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid number.");
                    }
                }

                while (true) {
                    System.out.print("Enter unit (ml/g/pads): ");
                    unit = sc.nextLine().trim();

                    if (unit.equalsIgnoreCase("ml") ||
                        unit.equalsIgnoreCase("g") ||
                        unit.equalsIgnoreCase("pads")) {
                        unit = unit.toLowerCase();
                        break;
                    }

                    System.out.println("Please enter ml, g or pads.");
                }
            }

            double dailyUsage = getDailyUsage(p.Category, unit);

            if (dailyUsage == 0) {
                System.out.println("Usage estimate unavailable for this category.");
                continue;
            }

            double days = quantity / dailyUsage;

            System.out.printf("Estimated Daily Usage: %.2f %s%n",
                    dailyUsage, unit);

            System.out.printf("Estimated Duration: %.0f Days%n", days);

            System.out.printf("Approximate Duration: %.1f Months%n",
                    days / 30.0);
        }

        System.out.println("\n============================================");
        System.out.println("Note: Usage duration is an approximate estimate.");
    }
    private String extractSize(String productName) {

            java.util.regex.Pattern pattern =
                java.util.regex.Pattern.compile(
                    "\\((\\d+(?:\\.\\d+)?)\\s*(ml|g|pads)\\)",
                    java.util.regex.Pattern.CASE_INSENSITIVE
                );

            java.util.regex.Matcher matcher =
                pattern.matcher(productName);

            if (matcher.find()) {
                return matcher.group(1) + " " +
                    matcher.group(2).toLowerCase();
            }

            return null;
        }
        private double getDailyUsage(String category, String unit) {

    // Toner pads: estimate one pad per day.
    if (unit.equals("pads")) {
        if (category.equalsIgnoreCase("toner")) {
            return 1.0;
        }
        return 0;
    }

    if (unit.equals("ml")) {

        switch (category.toLowerCase()) {

            case "cleanser":
                return 2.0;

            case "toner":
                return 2.0;

            case "essence":
                return 1.0;

            case "face serum":
                return 0.5;

            default:
                return 0;
        }
    }

        if (unit.equals("g")) {

            switch (category.toLowerCase()) {

                case "moisturizer":
                    return 1.0;

                case "sunscreen":
                    return 2.0;

                case "lip balm":
                    return 0.2;

                case "lip mask":
                    return 0.5;

                case "lip scrub":
                    return 0.5;

                default:
                    return 0;
            }
        }

        return 0;
    }

    public void generateBill(Scanner sc) {

        if (cartItems.isEmpty()) {
            System.out.println("\nYour cart is empty! Add products before generating a bill.");
            return;
        }

        sc.nextLine(); // Clear Scanner newline

        double subtotal = 0;
        double discount = 0;
        double shippingCharge = 50;
        double finalAmount;

        System.out.println("\n==============================================");
        System.out.println("             SKINOVA CHECKOUT");
        System.out.println("          Your Glow, Your Savings!");
        System.out.println("==============================================");

        System.out.printf("%-12s %-28s %8s %5s %10s%n",
                "Product ID", "Product Name", "Price", "Qty", "Total");

        System.out.println("----------------------------------------------------------------");

        for (Product p : cartItems) {

            int quantity = quantities.get(p.Product_Id);
            double productTotal = p.Price * quantity;

            subtotal += productTotal;

            System.out.printf("%-12s %-28.28s %8.2f %5d %10.2f%n",
                    p.Product_Id,
                    p.Product_Name,
                    p.Price,
                    quantity,
                    productTotal);
        }

        System.out.println("----------------------------------------------------------------");

        System.out.printf("%-45s %10.2f%n", "Subtotal:", subtotal);

        // Coupon input
        System.out.println("\nAVAILABLE COUPONS");
        System.out.println("GLOW10   - 10% OFF on purchases above 500");
        System.out.println("SKIN15   - 15% OFF on purchases above 1500");
        System.out.println("FREESHIP - Free Shipping");

        System.out.print("\nEnter coupon code (or press Enter to skip): ");

        String coupon = sc.nextLine().trim().toUpperCase();

        boolean validCoupon = false;

        switch (coupon) {

            case "GLOW10":

                if (subtotal >= 500) {
                    discount = subtotal * 0.10;
                    validCoupon = true;
                    System.out.println("\nGLOW10 applied successfully!");
                    System.out.println("You saved 10%!");
                } else {
                    System.out.println("\nGLOW10 requires a minimum purchase of 500.");
                }
                break;

            case "SKIN15":

                if (subtotal >= 1500) {
                    discount = subtotal * 0.15;
                    validCoupon = true;
                    System.out.println("\nSKIN15 applied successfully!");
                    System.out.println("You saved 15%!");
                } else {
                    System.out.println("\nSKIN15 requires a minimum purchase of 1500.");
                }
                break;

            case "FREESHIP":

                shippingCharge = 0;
                validCoupon = true;
                System.out.println("\nFree shipping applied!");
                break;

            case "":
                System.out.println("\nNo coupon applied.");
                break;

            default:
                System.out.println("\nInvalid coupon code!");
        }

        // Calculate final amount
        finalAmount = subtotal - discount + shippingCharge;

        System.out.println("\n============== BILL SUMMARY ==============");

        System.out.printf("%-30s %10.2f%n", "Subtotal:", subtotal);
        System.out.printf("%-30s -%9.2f%n", "Discount:", discount);
        System.out.printf("%-30s %10.2f%n", "Shipping Charge:", shippingCharge);

        System.out.println("-------------------------------------------");

        System.out.printf("%-30s %10.2f%n", "FINAL AMOUNT:", finalAmount);

        System.out.println("-------------------------------------------");

        if (validCoupon) {
            System.out.printf("Total Savings: %.2f%n",
                    discount + (50 - shippingCharge));
        }

        System.out.println("\nThank you for shopping with SKINOVA!");
        System.out.println("Stay Glowing!");
        System.out.println("===========================================");

        // Cart is not cleared after bill generation.
    }

}
