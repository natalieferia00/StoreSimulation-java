import java.util.ArrayList;
import java.util.List;

/**
 * 1. CLASE BASE: Product (Definición corregida: CLASE con P mayúscula)
 * Define los atributos comunes que comparten todos los artículos.
 */
class Product {
    protected String name;
    protected double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    /**
     * Método polimórfico para mostrar información. Será sobrescrito.
     */
    public void displayInfo() {
        System.out.print("  Artículo: " + name);
        System.out.println(" | Precio: $" + String.format("%.2f", price));
    }
}

/**
 * 2. SUBCLASE: Electronics (Extiende de Product)
 * Añade el atributo específico 'warrantyPeriodInMonths'.
 */
class Electronics extends Product {
    private int warrantyPeriodInMonths;

    public Electronics(String name, double price, int warrantyPeriodInMonths) {
        // Llama al constructor de la clase base (Product)
        super(name, price);
        this.warrantyPeriodInMonths = warrantyPeriodInMonths;
    }

    @Override
    public void displayInfo() {
        System.out.print("  [Electrónica] ");
        super.displayInfo();
        System.out.println("  -> Garantía: " + warrantyPeriodInMonths + " meses.");
    }
}

/**
 * 3. SUBCLASE: Clothing (Extiende de Product)
 * Añade el atributo específico 'size'.
 */
class Clothing extends Product {
    private String size;

    public Clothing(String name, double price, String size) {
        // Llama al constructor de la clase base (Product)
        super(name, price);
        this.size = size;
    }

    @Override
    public void displayInfo() {
        System.out.print("  [Ropa] ");
        super.displayInfo();
        System.out.println("  -> Talla: " + size);
    }
}

/**
 * 4. CLASE ShoppingCart
 * Contiene la lógica para gestionar la lista de productos.
 */
class ShoppingCart {
    private List<Product> items;

    public ShoppingCart() {
        this.items = new ArrayList<>();
        System.out.println("\n🛒 Carrito de Compras Inicializado.");
    }

    // Este método usa POLIMORFISMO: acepta cualquier objeto que herede de Product.
    public void addItem(Product item) {
        System.out.println("----------------------------------");
        System.out.println("Añadiendo artículo al carrito:");

        // La llamada a displayInfo() es correcta, ya que Product es la clase base.
        item.displayInfo();

        this.items.add(item);
        System.out.println("Item agregado. Total de items: " + this.items.size());
    }

    public void checkout() {
        double total = 0;
        for (Product item : items) {
            total += item.price;
        }
        System.out.println("\n==================================");
        System.out.println("TOTAL DEL PEDIDO: $" + String.format("%.2f", total));
        System.out.println("==================================");
    }
}

/**
 * 5. CLASE Main (StoreSimulation)
 * Contiene el método principal para la demostración.
 */
public class StoreSimulation {
    public static void main(String[] args) {

        // 1. Crear objetos: Usa las subclases correctamente definidas.
        Electronics laptop = new Electronics("laptop", 1200.00, 12);
        Clothing tshirt = new Clothing("T-shirt", 20.00, "M");

        // Un producto base
        Product book = new Product("Libro de Algoritmos", 55.50);

        // 2. Crear el carrito
        ShoppingCart cart = new ShoppingCart();

        // 3. Añadir items: El polimorfismo permite pasar Electronics y Clothing como Product.
        cart.addItem(laptop);
        cart.addItem(tshirt);
        cart.addItem(book);

        // 4. Finalizar compra
        cart.checkout();
    }
}
