import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

interface Product {
    void displayDetails();
}

class LegacyItem {
    private final int itemId;
    private final String description;

    public LegacyItem(int itemId, String description) {
        this.itemId = itemId;
        this.description = description;
    }

    public void print() {
        System.out.println("Legacy Item ID: " + itemId + ", Description: " + description);
    }
}

class ProductAdapter implements Product {
    private final LegacyItem legacyItem;

    public ProductAdapter(LegacyItem legacyItem) {
        this.legacyItem = legacyItem;
    }

    @Override
    public void displayDetails() {
        legacyItem.print();
    }
}

class NewProduct implements Product {
    private final String name;

    public NewProduct(String name) {
        this.name = name;
    }

    @Override
    public void displayDetails() {
        System.out.println("New Product: " + name);
    }
}

class InventoryManager {
    private static InventoryManager instance;
    private final List<Product> inventory;

    private InventoryManager() {
        inventory = new ArrayList<>();
    }

    public static InventoryManager getInstance() {
        if (instance == null) {
            instance = new InventoryManager();
        }
        return instance;
    }

    public void addProduct(Product product) {
        inventory.add(product);
    }

    public Iterator<Product> returnInventory() {
        return inventory.iterator();
    }
}

public class InventoryDemo {
    public static void main(String[] args) {
        InventoryManager inventoryManager = InventoryManager.getInstance();

        inventoryManager.addProduct(new NewProduct("Laptop"));
        inventoryManager.addProduct(new NewProduct("Wireless Mouse"));

        LegacyItem legacyItem1 = new LegacyItem(101, "Old Keyboard");
        LegacyItem legacyItem2 = new LegacyItem(102, "CRT Monitor");

        inventoryManager.addProduct(new ProductAdapter(legacyItem1));
        inventoryManager.addProduct(new ProductAdapter(legacyItem2));

        Iterator<Product> productIterator = inventoryManager.returnInventory();

        while (productIterator.hasNext()) {
            Product product = productIterator.next();
            product.displayDetails();
        }
    }
}
