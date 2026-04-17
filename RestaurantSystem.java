import java.util.*; 
  
class MenuItem { 
    int id; 
    String name; 
    double price; 
  
    MenuItem(int id, String name, double price) { 
        this.id = id; 
        this.name = name; 
        this.price = price; 
    } 
} 
  
class OrderItem { 
    MenuItem item; 
    int quantity; 
  
    OrderItem(MenuItem item, int quantity) { 
        this.item = item; 
        this.quantity = quantity; 
    } 
  
    double getTotal() { 
        return item.price * quantity; 
    } 
} 
  
public class RestaurantSystem { 
    static List<MenuItem> menu = new ArrayList<>(); 
    static List<OrderItem> order = new ArrayList<>(); 
  
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
  
        menu.add(new MenuItem(1, "Burger", 120)); 
        menu.add(new MenuItem(2, "Pizza", 250)); 
        menu.add(new MenuItem(3, "Pasta", 180)); 
        menu.add(new MenuItem(4, "Coffee", 80)); 
  
        while (true) { 
            System.out.println("\n1. Show Menu"); 
            System.out.println("2. Add Item"); 
            System.out.println("3. View Order"); 
            System.out.println("4. Generate Bill"); 
            System.out.println("5. Exit"); 
  
            int choice = sc.nextInt(); 
  
            switch (choice) { 
                case 1: 
                    showMenu(); 
                    break; 
                case 2: 
                    addItem(sc); 
                    break; 
                case 3: 
                    viewOrder(); 
                    break; 
                case 4: 
                    generateBill(); 
                    break; 
                case 5: 
                    System.exit(0); 
            } 
        } 
    } 
  
    static void showMenu() { 
        for (MenuItem m : menu) { 
            System.out.println(m.id + " " + m.name + " " + m.price); 
        } 
    } 
  
    static void addItem(Scanner sc) { 
        System.out.print("Enter Item ID: "); 
        int id = sc.nextInt(); 
        System.out.print("Enter Quantity: "); 
        int qty = sc.nextInt(); 
  
        for (MenuItem m : menu) { 
            if (m.id == id) { 
                order.add(new OrderItem(m, qty)); 
                return; 
            } 
        } 
    } 
  
static void viewOrder() { 
for (OrderItem o : order) { 
System.out.println(o.item.name + " x " + o.quantity + " = " + o.getTotal()); 
} 
} 
static void generateBill() { 
double total = 0; 
for (OrderItem o : order) { 
System.out.println(o.item.name + " x " + o.quantity + " = " + o.getTotal()); 
total += o.getTotal(); 
} 
System.out.println("Total: " + total); 
} 
}