
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class ProductCatalogue {

    ArrayList<Product> products = new ArrayList<>();

    // Load products from CSV file
    public void loadProducts() throws IOException {

        products.clear();

        try (BufferedReader br = new BufferedReader(
                new FileReader("Dataset.csv"))) {

            String line;

            // Skip header row
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = parseCSVLine(line);

                if (data.length != 15) {
                    System.out.println(
                        "Incorrect columns: " + data.length
                    );
                    continue;
                }

                String Product_Id = data[0].trim();
                String Product_Name = data[1].trim();
                String Brand = data[2].trim();
                String Category = data[3].trim();
                String Ingredients = data[4].trim();
                String Skin_Type = data[5].trim();
                String Skin_Concerns = data[6].trim();
                String Product_Description = data[7].trim();
                String How_To_Use = data[8].trim();

                double price = Double.parseDouble(data[9].trim());
                double Rating = Double.parseDouble(data[10].trim());
                int Review_Count = Integer.parseInt(data[11].trim());

                String Packaging_Type = data[12].trim();

                Product p = new Product(
                    Product_Id,
                    Product_Name,
                    Brand,
                    Category,
                    Ingredients,
                    Skin_Type,
                    Skin_Concerns,
                    Product_Description,
                    How_To_Use,
                    price,
                    Rating,
                    Review_Count,
                    Packaging_Type
                );

                products.add(p);
            }
        }
    }

    // CSV parser - handles commas inside quotation marks
    public String[] parseCSVLine(String line) {

        ArrayList<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();

        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {

            char ch = line.charAt(i);

            if (ch == '"') {

                if (insideQuotes && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {

                    field.append('"');
                    i++;

                } else {
                    insideQuotes = !insideQuotes;
                }
            }

            else if (ch == ',' && !insideQuotes) {

                fields.add(field.toString());
                field.setLength(0);
            }

            else {
                field.append(ch);
            }
        }

        fields.add(field.toString());

        return fields.toArray(new String[0]);
    }

    // Display total number of products
    public void displayProductCount() {

        System.out.println(
            "Total Products Loaded: " + products.size()
        );

        if (!products.isEmpty()) {
            System.out.println("\nFirst Product Details:");
            products.get(0).displayProduct();
        }
    }

    // Display all products
    public void displayAllProducts(Scanner sc) {

        if (products.isEmpty()) {
            System.out.println("\nNo products available!");
            return;
        }

        int pageSize = 10;
        int currentPage = 0;
        int totalProducts = products.size();

        while (true) {

            int start = currentPage * pageSize;
            int end = Math.min(start + pageSize, totalProducts);

            System.out.println("\n========== BROWSE PRODUCTS ==========");
            System.out.println("Showing " + (start + 1) + " to "
                    + end + " of " + totalProducts + " products");

            for (int i = start; i < end; i++) {
                System.out.println("\nProduct " + (i + 1));
                products.get(i).displayProduct();
                System.out.println("----------------------------------");
            }

            System.out.println("\n========== OPTIONS ==========");

            if (end < totalProducts) {
                System.out.println("1. Show More");
                System.out.println("2. Show All");
            }

            if (currentPage > 0) {
                System.out.println("3. Show Less");
            }

            System.out.println("4. Exit");

            System.out.print("\nEnter your choice: ");

            String choice = sc.nextLine().trim();

            switch (choice) {

                case "1":
                    if (end < totalProducts) {
                        currentPage++;
                    } else {
                        System.out.println("No more products available!");
                    }
                    break;

                case "2":
                    if (end < totalProducts) {

                        System.out.println("\nDisplaying remaining products...");

                        for (int i = end; i < totalProducts; i++) {
                            System.out.println("\nProduct " + (i + 1));
                            products.get(i).displayProduct();
                            System.out.println("----------------------------------");
                        }

                        System.out.println("\nAll products displayed!");
                        return;

                    } else {
                        System.out.println("All products are already displayed!");
                    }
                    break;

                case "3":
                    if (currentPage > 0) {
                        currentPage--;
                    } else {
                        System.out.println("Already showing the first page!");
                    }
                    break;

                case "4":
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // Search products
    public void searchProduct(String searchName) {

        boolean found = false;

        for (Product p : products) {

            if (p.Product_Name.equalsIgnoreCase(searchName)
                    || p.Brand.equalsIgnoreCase(searchName)) {

                p.displayProduct();
                System.out.println("-----------------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("Product Not Found!");
        }
    }

    // Product recommendations
    public void recommendProducts(String skinType, String concern,
                                  double budget) {

        boolean found = false;

        for (Product p : products) {

            boolean skinMatch = checkMatch(p.Skin_Type, skinType);

            boolean concernMatch = checkMatch(p.Skin_Concerns, concern);

            boolean budgetMatch = p.Price <= budget;

            if (skinMatch && concernMatch && budgetMatch) {
                p.displayProduct();
                System.out.println("-----------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching products found!");
        }
    }

    // Match semicolon-separated values
    public boolean checkMatch(String values, String input) {

        String[] items = values.split(";");

        for (String item : items) {

            if (item.trim().equalsIgnoreCase(input.trim())) {
                return true;
            }
        }

        return false;
    }

    // Lip skin type matching
    public boolean checkLipSkinMatch(String productSkinType,
                                     String userSkinType) {

        String input = userSkinType.trim();

        if (checkMatch(productSkinType, "All Lip Types")) {
            return true;
        }

        if (input.equalsIgnoreCase("Dry")) {
            return checkMatch(productSkinType, "Dry Lips");
        }

        if (input.equalsIgnoreCase("Pigmented")) {
            return checkMatch(productSkinType, "Pigmented Lips");
        }

        return checkMatch(productSkinType, input);
    }

    // Match multiple user concerns
    public boolean checkMultipleConcerns(String productConcerns,
                                         String userConcerns) {

        String[] concerns = userConcerns.split(",");

        for (String concern : concerns) {

            if (checkMatch(productConcerns, concern.trim())) {
                return true;
            }
        }

        return false;
    }

    // Sort products for SKINOVA PICKS
    private void sortForSkinovaPicks(ArrayList<Product> list,
                                     String concern) {

        list.sort((a, b) -> {

            boolean aConcern =
                    checkMultipleConcerns(a.Skin_Concerns, concern);

            boolean bConcern =
                    checkMultipleConcerns(b.Skin_Concerns, concern);

            if (aConcern != bConcern) {
                return Boolean.compare(bConcern, aConcern);
            }

            int ratingCompare =
                    Double.compare(b.Rating, a.Rating);

            if (ratingCompare != 0) {
                return ratingCompare;
            }

            return Integer.compare(b.Review_Count, a.Review_Count);
        });
    }

    // Sort products for budget selection
    private void sortForBudget(ArrayList<Product> list,
                               String concern) {

        list.sort((a, b) -> {

            boolean aConcern =
                    checkMultipleConcerns(a.Skin_Concerns, concern);

            boolean bConcern =
                    checkMultipleConcerns(b.Skin_Concerns, concern);

            if (aConcern != bConcern) {
                return Boolean.compare(bConcern, aConcern);
            }

            int priceCompare =
                    Double.compare(a.Price, b.Price);

            if (priceCompare != 0) {
                return priceCompare;
            }

            return Double.compare(b.Rating, a.Rating);
        });
    }

    // Build skincare routine
    
    public void buildSkincareRoutine(String routineType, String skinType,
                                    String concern, double budget,
                                    ArrayList<String> selectedCategories) {

        boolean isFaceRoutine = routineType.equalsIgnoreCase("Face");

        System.out.println("\n========== YOUR SELECTED PRODUCTS ==========");
        System.out.println(selectedCategories);

        if (isFaceRoutine) {
            System.out.println("\n========== YOUR FACE CARE ROUTINE ==========");
        } else {
            System.out.println("\n========== YOUR LIP CARE ROUTINE ==========");
        }

        // STEP 1: SKINOVA PICKS
        System.out.println("\n========== SKINOVA PICKS ==========");
        System.out.println("Top products based on skin type, concern and ratings.");
        System.out.println("These recommendations are independent of your budget.");

        for (String category : selectedCategories) {

            ArrayList<Product> categoryProducts = new ArrayList<>();

            for (Product p : products) {

                boolean categoryMatch =
                        p.Category.equalsIgnoreCase(category);

                boolean skinMatch = isFaceRoutine
                        ? checkMatch(p.Skin_Type, skinType)
                        : checkLipSkinMatch(p.Skin_Type, skinType);

                if (categoryMatch && skinMatch) {
                    categoryProducts.add(p);
                }
            }

            sortForSkinovaPicks(categoryProducts, concern);

            System.out.println("\n========== " + category + " ==========");

            if (categoryProducts.isEmpty()) {
                System.out.println("No matching products found for your skin type.");
                continue;
            }

            int count = 0;

            for (Product p : categoryProducts) {

                if (count == 2) {
                    break;
                }

                System.out.println("\nSKINOVA PICK " + (count + 1));
                p.displayProduct();

                count++;
            }
        }

        // STEP 2: BUDGET-BASED RECOMMENDATIONS
        System.out.println("\n========== YOUR BUDGET-BASED ROUTINE ==========");

        double total = 0;
        double remainingBudget = budget;

        HashSet<String> selectedProductIds = new HashSet<>();

        for (String category : selectedCategories) {

            ArrayList<Product> budgetProducts = new ArrayList<>();

            for (Product p : products) {

                boolean categoryMatch =
                        p.Category.equalsIgnoreCase(category);

                boolean skinMatch = isFaceRoutine
                        ? checkMatch(p.Skin_Type, skinType)
                        : checkLipSkinMatch(p.Skin_Type, skinType);

                boolean notRepeated =
                        !selectedProductIds.contains(p.Product_Id);

                if (categoryMatch && skinMatch && notRepeated) {
                    budgetProducts.add(p);
                }
            }

            // Sort based on concern priority, price and rating
            sortForBudget(budgetProducts, concern);

            Product selectedProduct = null;

            for (Product p : budgetProducts) {

                if (p.Price <= remainingBudget) {
                    selectedProduct = p;
                    break;
                }
            }

            System.out.println("\n========== " + category + " ==========");

            if (selectedProduct != null) {

                selectedProduct.displayProduct();

                total += selectedProduct.Price;
                remainingBudget -= selectedProduct.Price;

                selectedProductIds.add(selectedProduct.Product_Id);

                System.out.println("Remaining Budget: Rs."
                        + remainingBudget);

            } else {

                if (budgetProducts.isEmpty()) {

                    System.out.println(
                        "No suitable product found for your skin type in this category."
                    );

                } else {

                    System.out.println(
                        "No suitable " + category
                        + " available within your remaining budget."
                    );

                    System.out.println(
                        "Remaining Budget: Rs." + remainingBudget
                    );

                    System.out.println(
                        "You can increase your budget or choose fewer products next time."
                    );
                }
            }
        }

        // STEP 3: BUDGET SUMMARY
        System.out.println("\n========== ROUTINE SUMMARY ==========");

        System.out.println("Your Budget: Rs." + budget);
        System.out.println("Total Routine Cost: Rs." + total);
        System.out.println("Remaining Budget: Rs." + remainingBudget);

        if (remainingBudget == 0) {
            System.out.println("Your budget has been fully used.");
        }

        System.out.println("=====================================");
    }


    // Display available values
    public void displayAvailableValues() {

        Set<String> skinTypes = new TreeSet<>();
        Set<String> concerns = new TreeSet<>();
        Set<String> categories = new TreeSet<>();

        for (Product p : products) {

            for (String s : p.Skin_Type.split(";")) {
                skinTypes.add(s.trim());
            }

            for (String c : p.Skin_Concerns.split(";")) {
                concerns.add(c.trim());
            }

            categories.add(p.Category.trim());
        }

        System.out.println("\nAVAILABLE SKIN TYPES:");
        System.out.println(skinTypes);

        System.out.println("\nAVAILABLE SKIN CONCERNS:");
        System.out.println(concerns);

        System.out.println("\nAVAILABLE CATEGORIES:");
        System.out.println(categories);
    }

    // Debug recommendations
    public void debugRecommendations(String skinType, String concern) {

        int skinCount = 0;
        int concernCount = 0;
        int bothCount = 0;

        for (Product p : products) {

            boolean skinMatch = checkMatch(p.Skin_Type, skinType);
            boolean concernMatch = checkMatch(p.Skin_Concerns, concern);

            if (concernMatch) {
                System.out.println("\nPRODUCT MATCHING CONCERN:");
                p.displayProduct();
                System.out.println("--------------------------");
            }

            if (skinMatch) {
                skinCount++;
            }

            if (concernMatch) {
                concernCount++;
            }

            if (skinMatch && concernMatch) {
                bothCount++;

                System.out.println(
                    p.Product_Name + " | " +
                    p.Category + " | " + p.Price
                );
            }
        }

        System.out.println("\n========== MATCH ANALYSIS ==========");
        System.out.println("Skin Type Matches: " + skinCount);
        System.out.println("Concern Matches: " + concernCount);
        System.out.println("Both Matches: " + bothCount);
    }

    // Validate skin type
    public boolean isValidSkinType(String input) {

        for (Product p : products) {
            if (checkMatch(p.Skin_Type, input)) {
                return true;
            }
        }

        return false;
    }

    // Validate concern
    public boolean isValidConcern(String input) {

        for (Product p : products) {
            if (checkMatch(p.Skin_Concerns, input)) {
                return true;
            }
        }

        return false;
    }

    // Find product using ID
    public Product findProductById(String productId) {

        for (Product p : products) {

            if (p.Product_Id.equalsIgnoreCase(productId)) {
                return p;
            }
        }

        return null;
    }

    // Bubble Sort - Products by price
    public void sortProductsByPrice() {

        if (products.isEmpty()) {
            System.out.println("\nNo products available!");
            return;
        }

        ArrayList<Product> sortedProducts = new ArrayList<>(products);

        int n = sortedProducts.size();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (sortedProducts.get(j).Price >
                    sortedProducts.get(j + 1).Price) {

                    Product temp = sortedProducts.get(j);

                    sortedProducts.set(j, sortedProducts.get(j + 1));

                    sortedProducts.set(j + 1, temp);
                }
            }
        }

        System.out.println("\n========== PRODUCTS SORTED BY PRICE ==========");
        System.out.println("             (LOWEST TO HIGHEST)");

        System.out.printf("%-12s %-50s %-15s%n",
                "Product ID", "Product Name", "Price");

        System.out.println("--------------------------------------------------------------------------------");

        for (Product p : sortedProducts) {

            System.out.printf("%-12s %-50s %-15.2f%n",
                    p.Product_Id,
                    p.Product_Name,
                    p.Price);
        }

        System.out.println("--------------------------------------------------------------------------------");
    }

    // Extract product size
    public String extractProductSize(String productName) {

        java.util.regex.Pattern pattern =
            java.util.regex.Pattern.compile(
                "\\((\\d+(?:\\.\\d+)?)\\s*(ml|g|pads)\\)",
                java.util.regex.Pattern.CASE_INSENSITIVE
            );

        java.util.regex.Matcher matcher =
            pattern.matcher(productName);

        if (matcher.find()) {
            return matcher.group(1) + " " +
                matcher.group(2);
        }

        return null;
    }
    public ArrayList<String> getSelectedCategories(String input,
                                               String routineType) {

        ArrayList<String> selected = new ArrayList<>();

        String[] availableCategories;

        if (routineType.equalsIgnoreCase("Face")) {
            availableCategories = new String[]{
                "Cleanser", "Toner", "Face Serum",
                "Moisturizer", "Sunscreen"
            };
        } else {
            availableCategories = new String[]{
                "Lip Scrub", "Lip Mask", "Lip Balm", "Lip Oil"
            };
        }

        String[] choices = input.split(",");

        for (String choice : choices) {

            String entered = choice.trim();

            for (String category : availableCategories) {

                if (entered.equalsIgnoreCase(category)
                        && !selected.contains(category)) {

                    selected.add(category);
                    break;
                }
            }
        }

        return selected;
    }
}
