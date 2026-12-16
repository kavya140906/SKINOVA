public class Product {
    String Product_Id;
    String Product_Name;
    String Brand;
    String Category;
    String Ingredients;
    String Skin_Type;
    String Skin_Concerns;
    String Product_Description;
    String How_To_Use;
    double Price;
    double Rating;
    int Review_Count;
    String Packaging_Type;

//2.product constructor
    public Product(String Product_Id, String Product_Name, String Brand,String Category, String Ingredients,
        String Skin_Type, String Skin_Concerns, String Product_Description, String How_To_Use,
        double Price, double Rating, int Review_Count, String Packaging_Type){// constructor


        this.Product_Id = Product_Id;
        this.Product_Name = Product_Name;
        this.Brand = Brand;
        this.Category = Category;
        this.Ingredients = Ingredients;
        this.Skin_Type = Skin_Type;
        this.Skin_Concerns = Skin_Concerns;
        this.Product_Description = Product_Description;
        this.How_To_Use = How_To_Use;
        this.Price = Price;
        this.Rating = Rating;
        this.Review_Count = Review_Count;
        this.Packaging_Type = Packaging_Type;
    } 
    
// 3.display product method
    public void displayProduct(){         // display product 
        System.out.println("Product ID: " + Product_Id);
        System.out.println("Product Name: " + Product_Name);
        System.out.println("Brand: " + Brand);
        System.out.println("Category: " + Category);
        System.out.println("Ingredients: " + Ingredients);
        System.out.println("Skin Type: " + Skin_Type);
        System.out.println("Skin Concern: " + Skin_Concerns);
        System.out.println("About Product: " + Product_Description);
        System.out.println("How to use: " + How_To_Use);
        System.out.println("Price: " + Price);
        System.out.println("Rating: " + Rating);
        System.out.println("NO.of.Reviews: " + Review_Count);
        System.out.println("Packaging Type: " + Packaging_Type);

    }
}
