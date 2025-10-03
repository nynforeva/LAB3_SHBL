import java.util.*;

// ===== SRP =====
class Item {
    private String name;
    private double price;
    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public double getPrice() { return price; }
    public String getName() { return name; }
}

class Invoice {
    private int id;
    private List<Item> items;
    private double taxRate;
    public Invoice(int id, List<Item> items, double taxRate) {
        this.id = id;
        this.items = items;
        this.taxRate = taxRate;
    }
    public int getId() { return id; }
    public List<Item> getItems() { return items; }
    public double getTaxRate() { return taxRate; }
}

class InvoiceCalculator {
    public double calculateTotal(Invoice invoice) {
        double subTotal = 0;
        for (Item item : invoice.getItems()) {
            subTotal += item.getPrice();
        }
        return subTotal + (subTotal * invoice.getTaxRate());
    }
}

class InvoiceRepository {
    public void save(Invoice invoice) {
        System.out.println("Saving invoice #" + invoice.getId() + " to database...");
    }
}

// ===== OCP =====
interface DiscountStrategy {
    double applyDiscount(double amount);
}

class RegularDiscount implements DiscountStrategy {
    public double applyDiscount(double amount) {
        return amount;
    }
}

class SilverDiscount implements DiscountStrategy {
    public double applyDiscount(double amount) {
        return amount * 0.9;
    }
}

class GoldDiscount implements DiscountStrategy {
    public double applyDiscount(double amount) {
        return amount * 0.8;
    }
}

class PlatinumDiscount implements DiscountStrategy {
    public double applyDiscount(double amount) {
        return amount * 0.7;
    }
}

class DiscountCalculator {
    public double calculate(DiscountStrategy strategy, double amount) {
        return strategy.applyDiscount(amount);
    }
}

// ===== ISP =====
interface IWorker {
    void work();
}

interface IEater {
    void eat();
}

interface ISleeper {
    void sleep();
}

class HumanWorker implements IWorker, IEater, ISleeper {
    public void work() { System.out.println("Human is working..."); }
    public void eat() { System.out.println("Human is eating..."); }
    public void sleep() { System.out.println("Human is sleeping..."); }
}

class RobotWorker implements IWorker {
    public void work() { System.out.println("Robot is working..."); }
}

// ===== DIP =====
interface MessageService {
    void send(String message);
}

class EmailService implements MessageService {
    public void send(String message) {
        System.out.println("Sending Email: " + message);
    }
}

class SmsService implements MessageService {
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

class Notification {
    private MessageService service;
    public Notification(MessageService service) {
        this.service = service;
    }
    public void notifyUser(String message) {
        service.send(message);
    }
}

// ===== MAIN =====
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SRP ===");
        List<Item> items = Arrays.asList(new Item("Laptop", 1200), new Item("Mouse", 50));
        Invoice invoice = new Invoice(1, items, 0.2);
        InvoiceCalculator calc = new InvoiceCalculator();
        double total = calc.calculateTotal(invoice);
        System.out.println("Invoice total: " + total);
        new InvoiceRepository().save(invoice);

        System.out.println("\n=== OCP ===");
        DiscountCalculator discountCalc = new DiscountCalculator();
        System.out.println("Regular: " + discountCalc.calculate(new RegularDiscount(), 1000));
        System.out.println("Silver: " + discountCalc.calculate(new SilverDiscount(), 1000));
        System.out.println("Gold: " + discountCalc.calculate(new GoldDiscount(), 1000));
        System.out.println("Platinum: " + discountCalc.calculate(new PlatinumDiscount(), 1000));

        System.out.println("\n=== ISP ===");
        HumanWorker human = new HumanWorker();
        human.work();
        human.eat();
        human.sleep();

        RobotWorker robot = new RobotWorker();
        robot.work();

        System.out.println("\n=== DIP ===");
        Notification emailNotif = new Notification(new EmailService());
        Notification smsNotif = new Notification(new SmsService());
        emailNotif.notifyUser("Your order has been shipped!");
        smsNotif.notifyUser("Your code is 1234");
    }
}
