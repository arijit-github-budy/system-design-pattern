package FlyWeight;

import java.util.*;
// 1. FLYWEIGHT: Intrinsic State (Shared & Heavy)
// Ye data RAM mein sirf EK baar rahega per product type.
class ProductTypeFlyweight {
    private final String category;      // e.g., "Smartphone"
    private final String brand;         // e.g., "Apple"
    private final String specs;         // Heavy: 500+ characters of JSON/Text
    private final String manufacturer;  // Heavy: Address and Details

    public ProductTypeFlyweight(String category, String brand, String specs, String manufacturer) {
        this.category = category;
        this.brand = brand;
        this.specs = specs;
        this.manufacturer = manufacturer;
    }

    // Business Logic using both states
    public void displayProductInfo(String serialNumber, double price, String seller) {
        System.out.println(String.format("[%s] %s %s | Price: $%.2f | Seller: %s", 
            serialNumber, brand, category, price, seller));
    }

    // For Memory Simulation
    public long getIntrinsicMemory() {
        return (category.length() + brand.length() + specs.length() + manufacturer.length()) * 2L;
    }
}

// 2. FLYWEIGHT FACTORY: Manages the Cache
class CatalogFactory {
    private static final Map<String, ProductTypeFlyweight> productCache = new HashMap<>();

    public static ProductTypeFlyweight getProductType(String category, String brand, String specs, String manufacturer) {
        String key = (category + brand).toLowerCase();
        
        if (!productCache.containsKey(key)) {
            System.out.println("--- DB Query: Fetching and Caching heavy specs for " + brand + " " + category + " ---");
            productCache.put(key, new ProductTypeFlyweight(category, brand, specs, manufacturer));
        }
        return productCache.get(key);
    }

    public static int getUniqueTemplatesCount() {
        return productCache.size();
    }
}

// 3. CONTEXT: Extrinsic State (Unique & Lightweight)
// Ye har unique item/request ke liye banega.
class ProductListingContext {
    private final String serialNumber;        // Unique
    private final double price;               // Dynamic (Discount/Region based)
    private final String sellerName;          // Different sellers for same product
    private final ProductTypeFlyweight type;  // Reference to shared object (The Bridge)

    public ProductListingContext(String serial, double price, String seller, ProductTypeFlyweight type) {
        this.serialNumber = serial;
        this.price = price;
        this.sellerName = seller;
        this.type = type;
    }

    public void showOnUI() {
        type.displayProductInfo(serialNumber, price, sellerName);
    }

    public long getExtrinsicMemory() {
        return serialNumber.length() * 2L + 8 + sellerName.length() * 2L + 8; // chars + double + pointer
    }
}

// 4. CLIENT: Backend Server Simulator
public class AnotherFlyWeight {
    public static void main(String[] args) {
        int TOTAL_LISTINGS = 1_000_000;
        List<ProductListingContext> activeListings = new ArrayList<>();
        
        // Simulating heavy specs from DB
        String iphoneSpecs = "{ 'cpu': 'A16', 'display': 'OLED', 'camera': '48MP'... }";
        String s24Specs = "{ 'cpu': 'Snapdragon', 'display': 'AMOLED', 'camera': '50MP'... }";

        System.out.println("Starting Server: Initializing Catalog...");

        for (int i = 0; i < TOTAL_LISTINGS; i++) {
            if (i % 2 == 0) {
                // Shared logic: iPhone type
                ProductTypeFlyweight iphone = CatalogFactory.getProductType("Smartphone", "Apple", iphoneSpecs, "Cupertino, CA");
                activeListings.add(new ProductListingContext("SN-" + i, 999.00 - (i % 50), "Seller-" + (i % 10), iphone));
            } else {
                // Shared logic: Samsung type
                ProductTypeFlyweight samsung = CatalogFactory.getProductType("Smartphone", "Samsung", s24Specs, "Seoul, Korea");
                activeListings.add(new ProductListingContext("SN-" + i, 899.00 - (i % 30), "Store-" + (i % 100), samsung));
            }
        }

        // Output check
        System.out.println("\n--- Sample Listings ---");
        activeListings.get(0).showOnUI();
        activeListings.get(1).showOnUI();

        // Memory Analysis
        calculateMemory(TOTAL_LISTINGS);
    }

    private static void calculateMemory(int count) {
        // Shared memory (Only 2 types created)
        long sharedMem = (2 * 1000); // approx 1KB per heavy spec object
        // Context memory (1 million objects)
        long contextMem = count * 80L; // approx 80 bytes per listing (serial + double + seller + pointer)

        long totalWithFlyweight = sharedMem + contextMem;
        long totalWithoutFlyweight = count * (1000 + 80L); // Everyone gets their own heavy spec

        System.out.println("\n=== BACKEND MEMORY ANALYSIS ===");
        System.out.println("Total Listings: " + count);
        System.out.println("Unique Templates in Cache: " + CatalogFactory.getUniqueTemplatesCount());
        System.out.println("Estimated Memory (With Flyweight): " + (totalWithFlyweight / (1024.0 * 1024.0)) + " MB");
        System.out.println("Estimated Memory (Without Flyweight): " + (totalWithoutFlyweight / (1024.0 * 1024.0)) + " MB");
        System.out.println("Memory Saved: " + ((totalWithoutFlyweight - totalWithFlyweight) / (1024.0 * 1024.0)) + " MB");
    }
}