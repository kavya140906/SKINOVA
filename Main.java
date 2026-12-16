
    import java.io.IOException;
    import java.util.*;

    public class Main {

        public static void main(String[] args) throws IOException {

            Scanner sc = new Scanner(System.in);

            ProductCatalogue pc = new ProductCatalogue();
            user auth = new user();

            pc.loadProducts();

            // =================================
            //       USER AUTHENTICATION
            // =================================

            boolean loginSuccess = false;

            while (!loginSuccess) {

                System.out.println("\n==================================");
                System.out.println("       WELCOME TO SKINOVA");
                System.out.println(" Smart Skincare Shopping Assistant");
                System.out.println("==================================");

                System.out.println("\n1. Sign Up");
                System.out.println("2. Login");

                System.out.print("\nEnter your choice: ");

                int authChoice;

                try {
                    authChoice = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid choice!");
                    continue;
                }

                if (authChoice == 1) {

                    auth.signup(sc);

                    System.out.println("\nPlease login to continue.");

                } else if (authChoice == 2) {

                    loginSuccess = auth.login(sc);

                    if (!loginSuccess) {
                        System.out.println("Please try again.");
                    }

                } else {

                    System.out.println(
                        "Invalid choice! Please select 1 or 2."
                    );
                }
            }

            // =================================
            //       MAIN APPLICATION
            // =================================

            Cart cart = new Cart();

            System.out.println("\n==================================");
            System.out.println("       SKINOVA APPLICATION");
            System.out.println(" Smart Skincare Shopping Assistant");
            System.out.println("==================================");

            System.out.println("Total Products Loaded: "
                    + pc.products.size());

            int choice = 0;

            do {

                System.out.println("\n========== MAIN MENU ==========");
                System.out.println("1. Get Recommendations");
                System.out.println("2. Build Skincare Routine");
                System.out.println("3. Add Products to Cart");
                System.out.println("4. View Shopping Cart");
                System.out.println("5. Undo Cart Action");
                System.out.println("6. Estimate Product Usage Duration");
                System.out.println("7. Generate Bill");
                System.out.println("8. Process Order");
                System.out.println("9. Logout");
                System.out.println("10. Exit");

                System.out.print("\nEnter your choice: ");

                try {
                    choice = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid choice!");
                    continue;
                }

                switch (choice) {

                    case 1: {

                        System.out.println("What's your skin type:");
                        String skinType = sc.nextLine();

                        System.out.println("Skin Concern:");
                        String skinConcern = sc.nextLine();

                        System.out.println("Enter your budget:");
                        double budget =
                                Double.parseDouble(sc.nextLine());

                        pc.debugRecommendations(
                                skinType, skinConcern
                        );

                        pc.recommendProducts(
                                skinType, skinConcern, budget
                        );

                        break;
                    }

                    case 2: {

                        System.out.println("\n========== ROUTINE TYPE ==========");
                        System.out.println("1. Face Care Routine");
                        System.out.println("2. Lip Care Routine");

                        System.out.print("Choose routine type: ");

                        int routineChoice =
                                Integer.parseInt(sc.nextLine());

                        String routineType;

                        if (routineChoice == 1) {
                            routineType = "Face";
                        } else if (routineChoice == 2) {
                            routineType = "Lip";
                        } else {
                            System.out.println("Invalid routine choice!");
                            break;
                        }

                        System.out.print("Enter your skin type: ");
                        String type = sc.nextLine();

                        System.out.print("Enter your skin concern: ");
                        String concern = sc.nextLine();

                        if (!pc.isValidSkinType(type)) {
                            System.out.println("Invalid skin type!");
                            break;
                        }

                        if (!pc.isValidConcern(concern)) {
                            System.out.println("Invalid skin concern!");
                            break;
                        }

                        System.out.print("Enter your total budget: ");

                        double routineBudget =
                                Double.parseDouble(sc.nextLine());

                        System.out.println(
                                "\n========== CHOOSE YOUR PRODUCTS =========="
                        );

                        if (routineType.equals("Face")) {

                            System.out.println(
                                "Available: Cleanser, Toner, Face Serum, "
                                + "Moisturizer, Sunscreen"
                            );

                        } else {

                            System.out.println(
                                "Available: Lip Scrub, Lip Mask, "
                                + "Lip Balm, Lip Oil"
                            );
                        }

                        System.out.println(
                                "\nEnter the products you need."
                        );

                        System.out.println(
                                "Example: Cleanser, Toner, Moisturizer"
                        );

                        System.out.print("Your choices: ");

                        String productChoices = sc.nextLine();

                        ArrayList<String> selectedCategories =
                                pc.getSelectedCategories(
                                        productChoices, routineType
                                );

                        if (selectedCategories.isEmpty()) {

                            System.out.println(
                                "Invalid product categories selected!"
                            );

                            break;
                        }

                        pc.buildSkincareRoutine(
                                routineType,
                                type,
                                concern,
                                routineBudget,
                                selectedCategories
                        );

                        break;
                    }

                    case 3: {

                        String addMore;

                        do {

                            System.out.print(
                                "\nEnter Product ID to add to cart: "
                            );

                            String productId = sc.nextLine();

                            Product selectedProduct =
                                    pc.findProductById(productId);

                            if (selectedProduct != null) {

                                cart.addToCart(selectedProduct);

                            } else {

                                System.out.println(
                                    "Invalid Product ID! Product not found."
                                );
                            }

                            System.out.print(
                                "\nDo you want to add another product? (yes/no): "
                            );

                            addMore = sc.nextLine();

                        } while (addMore.equalsIgnoreCase("yes"));

                        break;
                    }

                    case 4:
                        cart.viewCart();
                        break;

                    case 5:
                        cart.undoLastAction();
                        break;

                    case 6:
                        cart.estimateUsageDuration(sc);
                        break;

                    case 7:
                        cart.generateBill(sc);
                        break;

                    case 8:
                        cart.processOrders();
                        break;

                    case 9:

                        System.out.println("\nLogging out...");
                        System.out.println("Thank you for using SKINOVA!");

                        System.out.println("\nReturning to Main Menu...");

                        break;

                    case 10:

                        System.out.println("\nThank you for using SKINOVA!");
                        System.out.println("You have exited SKINOVA successfully.");

                        sc.close();
                        System.exit(0);

                        break;
                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 10);

            sc.close();
        }
    }
