package design_patterns.structural.Facade;
import java.util.*;
//Create the Product class
class Product {
    int id;
    String name;
    String category;
    double price;

    Product(int id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }
}

//Create the ProductService class subsystem


class ProductService {

    public List<Product> getProducts(String category) {

        List<Product> products = new ArrayList<>();

        if (category.equalsIgnoreCase("Male")) {
            products.add(new Product(1, "T-Shirt", "Male", 1000));
            products.add(new Product(2, "Jeans", "Male", 2000));
        }

        else if (category.equalsIgnoreCase("Female")) {
            products.add(new Product(3, "Dress", "Female", 2500));
            products.add(new Product(4, "Handbag", "Female", 3000));
        }

        else if (category.equalsIgnoreCase("Children")) {
            products.add(new Product(5, "Kids Shirt", "Children", 800));
            products.add(new Product(6, "Kids Shoes", "Children", 1500));
        }

        return products;
    }
}

//InventoryService subsystem
class InventoryService {

    public boolean isAvailable(int productId) {

        return productId != 2;
    }
}

//PricingService subsystem
class PricingService {

    public double calculatePrice(Product product) {

        return product.price;
    }
}

//DiscountService subsystem
class DiscountService {

    public double applyDiscount(double price) {

        return price - (price * 0.10);
    }
}

//RecommendationService subsystem
class RecommendationService {

    public String getRecommendations(String category) {

        return "Recommended products for " + category;
    }
}

//Create the Facade class
class ShoppingFacade {

    private ProductService productService;
    private InventoryService inventoryService;
    private PricingService pricingService;
    private DiscountService discountService;
    private RecommendationService recommendationService;

    // Initialize all subsystems
    ShoppingFacade() {

        productService = new ProductService();
        inventoryService = new InventoryService();
        pricingService = new PricingService();
        discountService = new DiscountService();
        recommendationService = new RecommendationService();
    }

    // One simplified method for the Client
    public void showCategoryPage(String category) {

        System.out.println("\nCategory: " + category);

        // 1. Retrieve products
        List<Product> products =
                productService.getProducts(category);

        // 2. Process each product
        for (Product product : products) {

            // Check inventory
            if (inventoryService.isAvailable(product.id)) {

                // Calculate price
                double price =
                        pricingService.calculatePrice(product);

                // Apply discount
                double finalPrice =
                        discountService.applyDiscount(price);

                System.out.println(
                        product.name +
                                " | Original: " + price +
                                " | Final: " + finalPrice
                );

            } else {

                System.out.println(
                        product.name + " | Out of Stock"
                );
            }
        }

        // 3. Get recommendations
        String recommendation =
                recommendationService.getRecommendations(category);

        System.out.println(recommendation);
    }
}

// Client code
public class Main {

    public static void main(String[] args) {

        // Client creates the Facade
        ShoppingFacade shop = new ShoppingFacade(); //client only communicate with facade, not with subsystems

        // Client requests the Male category
        shop.showCategoryPage("Male");

        // Client requests the Female category
        shop.showCategoryPage("Female");

        // Client requests the Children category
        shop.showCategoryPage("Children");
    }
}

