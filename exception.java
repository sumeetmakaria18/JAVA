
import java.util.ArrayList;
import java.util.Scanner;

public class exception {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Customer customer = new Customer(
                "Sumeet",
                18,
                "1234567890",
                101,
                "Ambernath",
                10000
        );

        DeliveryPartner deliveryPartner = new DeliveryPartner(
                "Rahul",
                25,
                "9876543210",
                501,
                "Two Wheeler"
        );

        char choice;

        do {

            System.out.println("\n========== SHOPPING SYSTEM ==========");
            System.out.println("1. Add Online Order");
            System.out.println("2. Add Store Pickup Order");
            System.out.println("3. Remove Order");
            System.out.println("4. Update Order");
            System.out.println("5. Search Order");
            System.out.println("6. Display All Orders");
            System.out.println("7. Place Order");
            System.out.println("8. Customer Details");
            System.out.println("9. Delivery Partner Details");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");
            int option = sc.nextInt();

            switch (option) {

                // ==========================================
                // ADD ONLINE ORDER
                // ==========================================

                case 1:

                    try {

                        System.out.print("Enter Product Name: ");
                        String productName = sc.next();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        System.out.print("Enter Price Per Item: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Delivery Charges: ");
                        double deliveryCharge = sc.nextDouble();

                        OnlineOrder onlineOrder = new OnlineOrder(
                                productName,
                                quantity,
                                price,
                                deliveryCharge
                        );

                        customer.addOrder(onlineOrder);

                        System.out.println("Online order added successfully.");

                    } catch (InvalidOrderException e) {

                        System.out.println("Invalid Order: " + e.getMessage());

                    } finally {

                        System.out.println("Order creation process completed.");
                    }

                    break;


                // ==========================================
                // ADD STORE PICKUP ORDER
                // ==========================================

                case 2:

                    try {

                        System.out.print("Enter Product Name: ");
                        String productName = sc.next();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        System.out.print("Enter Price Per Item: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Pickup Store: ");
                        String pickupStore = sc.next();

                        StorePickupOrder pickupOrder = new StorePickupOrder(
                                productName,
                                quantity,
                                price,
                                pickupStore
                        );

                        customer.addOrder(pickupOrder);

                        System.out.println(
                                "Store pickup order added successfully."
                        );

                    } catch (InvalidOrderException e) {

                        System.out.println("Invalid Order: " + e.getMessage());

                    } finally {

                        System.out.println(
                                "Order creation process completed."
                        );
                    }

                    break;


                // ==========================================
                // REMOVE ORDER
                // ==========================================

                case 3:

                    System.out.print("Enter Order Index to Remove: ");
                    int removeIndex = sc.nextInt();

                    try {

                        customer.removeOrder(removeIndex);

                        System.out.println("Order removed successfully.");

                    } catch (IndexOutOfBoundsException e) {

                        System.out.println("Invalid order index.");

                    }

                    break;


                // ==========================================
                // UPDATE ORDER
                // ==========================================

                case 4:

                    System.out.print("Enter Order Index: ");
                    int updateIndex = sc.nextInt();

                    try {

                        System.out.println(
                                "Updating an order means replacing it."
                        );

                        System.out.print("Enter New Product Name: ");
                        String productName = sc.next();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        System.out.print("Enter Price Per Item: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Delivery Charges: ");
                        double deliveryCharge = sc.nextDouble();

                        OnlineOrder newOrder = new OnlineOrder(
                                productName,
                                quantity,
                                price,
                                deliveryCharge
                        );

                        customer.updateOrder(updateIndex, newOrder);

                        System.out.println("Order updated successfully.");

                    } catch (IndexOutOfBoundsException e) {

                        System.out.println("Invalid order index.");

                    } catch (InvalidOrderException e) {

                        System.out.println(
                                "Invalid Order: " + e.getMessage()
                        );

                    }

                    break;


                // ==========================================
                // SEARCH ORDER
                // ==========================================

                case 5:

                    System.out.print("Enter Product Name to Search: ");
                    String searchProduct = sc.next();

                    boolean found = customer.searchOrder(searchProduct);

                    if (found) {

                        System.out.println("Order Found.");

                    } else {

                        System.out.println("Order Not Found.");
                    }

                    break;


                // ==========================================
                // DISPLAY ORDERS
                // ==========================================

                case 6:

                    customer.displayOrders();

                    break;


                // ==========================================
                // PLACE ORDER
                // ==========================================

                case 7:

                    try {

                        if (customer.getOrderCount() == 0) {

                            System.out.println("No orders available.");

                            break;
                        }

                        customer.displayOrders();

                        System.out.print(
                                "Enter Order Index to Place: "
                        );

                        int orderIndex = sc.nextInt();

                        Order order = customer.getOrder(orderIndex);

                        double bill = order.calculateBill();

                        System.out.println(
                                "Total Bill: ₹" + bill
                        );

                        customer.placeOrder(bill);

                        deliveryPartner.acceptOrder();

                        order.orderStatus();

                        System.out.println(
                                "Order placed successfully."
                        );

                    } catch (IndexOutOfBoundsException e) {

                        System.out.println("Invalid order index.");

                    } catch (InsufficientBalanceException e) {

                        System.out.println(
                                "Payment Failed: "
                                + e.getMessage()
                        );

                    } finally {

                        System.out.println(
                                "Order placement process completed."
                        );
                    }

                    break;


                // ==========================================
                // CUSTOMER DETAILS
                // ==========================================

                case 8:

                    customer.displayDetails();

                    break;


                // ==========================================
                // DELIVERY PARTNER DETAILS
                // ==========================================

                case 9:

                    deliveryPartner.displayDetails();

                    break;


                // ==========================================
                // EXIT
                // ==========================================

                case 10:

                    System.out.println(
                            "Thank you for using Shopping System."
                    );

                    choice = 'n';

                    continue;


                default:

                    System.out.println("Invalid choice.");
            }

            System.out.print(
                    "\nDo you want to continue? (Y/N): "
            );

            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        sc.close();

        System.out.println("Program execution completed.");
    }
}


// ======================================================
// ABSTRACT CLASS - PERSON
// ======================================================

abstract class Person {

    private String name;
    private int age;
    private String phoneNumber;


    Person(String name, int age, String phoneNumber) {

        this.name = name;

        setAge(age);

        setPhoneNumber(phoneNumber);
    }


    public void setAge(int age) {

        if (age > 0) {

            this.age = age;

        } else {

            throw new IllegalArgumentException(
                    "Age must be greater than 0."
            );
        }
    }


    public void setPhoneNumber(String phoneNumber) {

        if (phoneNumber != null
                && phoneNumber.matches("\\d{10}")) {

            this.phoneNumber = phoneNumber;

        } else {

            throw new IllegalArgumentException(
                    "Phone number must contain exactly 10 digits."
            );
        }
    }


    public String getName() {

        return name;
    }


    public int getAge() {

        return age;
    }


    public String getPhoneNumber() {

        return phoneNumber;
    }


    public abstract void displayDetails();


    public abstract void showRole();
}


// ======================================================
// CUSTOMER
// ======================================================

class Customer extends Person {

    private int customerId;
    private String address;
    private double walletBalance;

    // Customer HAS-A list of Orders
    private ArrayList<Order> orders = new ArrayList<>();


    Customer(
            String name,
            int age,
            String phoneNumber,
            int customerId,
            String address,
            double walletBalance
    ) {

        super(name, age, phoneNumber);

        this.customerId = customerId;
        this.address = address;

        setWalletBalance(walletBalance);
    }


    public void setWalletBalance(double walletBalance) {

        if (walletBalance >= 0) {

            this.walletBalance = walletBalance;

        } else {

            throw new IllegalArgumentException(
                    "Wallet balance cannot be negative."
            );
        }
    }


    public void addMoney(double amount) {

        if (amount > 0) {

            walletBalance += amount;

        } else {

            throw new IllegalArgumentException(
                    "Amount must be greater than 0."
            );
        }
    }


    // ==========================================
    // ARRAYLIST OPERATIONS
    // ==========================================

    public void addOrder(Order order) {

        orders.add(order);
    }


    public void removeOrder(int index) {

        orders.remove(index);
    }


    public void updateOrder(int index, Order order) {

        orders.set(index, order);
    }


    public Order getOrder(int index) {

        return orders.get(index);
    }


    public int getOrderCount() {

        return orders.size();
    }


    public boolean searchOrder(String productName) {

        for (Order order : orders) {

            if (order instanceof OnlineOrder) {

                OnlineOrder onlineOrder =
                        (OnlineOrder) order;

                if (onlineOrder.getProductName()
                        .equalsIgnoreCase(productName)) {

                    return true;
                }
            }

            if (order instanceof StorePickupOrder) {

                StorePickupOrder pickupOrder =
                        (StorePickupOrder) order;

                if (pickupOrder.getProductName()
                        .equalsIgnoreCase(productName)) {

                    return true;
                }
            }
        }

        return false;
    }


    public void displayOrders() {

        if (orders.isEmpty()) {

            System.out.println("No orders available.");

            return;
        }

        System.out.println("\n========== ALL ORDERS ==========");

        for (int i = 0; i < orders.size(); i++) {

            System.out.println("\nOrder Index: " + i);

            Order order = orders.get(i);

            if (order instanceof OnlineOrder) {

                System.out.println("Order Type: Online Order");

            } else {

                System.out.println("Order Type: Store Pickup");
            }

            order.displayDetails();
        }
    }


    // ==========================================
    // PLACE ORDER
    // ==========================================

    public void placeOrder(double bill)
            throws InsufficientBalanceException {

        if (walletBalance >= bill) {

            walletBalance -= bill;

        } else {

            throw new InsufficientBalanceException(
                    "Insufficient Balance."
            );
        }
    }


    // METHOD OVERLOADING

    public void placeOrder(
            double bill,
            boolean expressDelivery
    ) throws InsufficientBalanceException {

        placeOrder(bill);

        if (expressDelivery) {

            System.out.println(
                    "Express Delivery Selected."
            );

        } else {

            System.out.println(
                    "Normal Delivery Selected."
            );
        }
    }


    @Override
    public void displayDetails() {

        System.out.println(
                "\n========== CUSTOMER DETAILS =========="
        );

        System.out.println("Name : " + getName());
        System.out.println("Age : " + getAge());
        System.out.println(
                "Phone : " + getPhoneNumber()
        );
        System.out.println(
                "Customer ID : " + customerId
        );
        System.out.println(
                "Address : " + address
        );
        System.out.println(
                "Wallet Balance : ₹" + walletBalance
        );
        System.out.println(
                "Total Orders : " + orders.size()
        );
    }


    @Override
    public void showRole() {

        System.out.println("Role : Customer");
    }
}


// ======================================================
// DELIVERY PARTNER
// ======================================================

class DeliveryPartner extends Person {

    private int partnerId;
    private String vehicleType;
    private double rating;


    DeliveryPartner(
            String name,
            int age,
            String phoneNumber,
            int partnerId,
            String vehicleType
    ) {

        super(name, age, phoneNumber);

        this.partnerId = partnerId;
        this.vehicleType = vehicleType;

        rating = 0;
    }


    public void setRating(double rating) {

        if (rating >= 1 && rating <= 5) {

            this.rating = rating;

        } else {

            throw new IllegalArgumentException(
                    "Rating must be between 1 and 5."
            );
        }
    }


    public double getRating() {

        return rating;
    }


    public void acceptOrder() {

        System.out.println(
                "Delivery Partner accepted the order."
        );
    }


    @Override
    public void displayDetails() {

        System.out.println(
                "\n========== DELIVERY PARTNER =========="
        );

        System.out.println(
                "Name : " + getName()
        );

        System.out.println(
                "Age : " + getAge()
        );

        System.out.println(
                "Phone : " + getPhoneNumber()
        );

        System.out.println(
                "Partner ID : " + partnerId
        );

        System.out.println(
                "Vehicle : " + vehicleType
        );

        System.out.println(
                "Rating : " + rating
        );
    }


    @Override
    public void showRole() {

        System.out.println(
                "Role : Delivery Partner"
        );
    }
}


// ======================================================
// ORDER INTERFACE
// ======================================================

interface Order {

    double calculateBill();

    void orderStatus();

    void displayDetails();
}


// ======================================================
// ONLINE ORDER
// ======================================================

class OnlineOrder implements Order {

    private String productName;
    private int quantity;
    private double pricePerItem;
    private double deliveryCharges;


    OnlineOrder(
            String productName,
            int quantity,
            double pricePerItem,
            double deliveryCharges
    ) throws InvalidOrderException {

        this.productName = productName;

        setQuantity(quantity);

        setPricePerItem(pricePerItem);

        setDeliveryCharge(deliveryCharges);
    }


    public void setQuantity(int quantity)
            throws InvalidOrderException {

        if (quantity > 0) {

            this.quantity = quantity;

        } else {

            throw new InvalidOrderException(
                    "Quantity must be greater than 0."
            );
        }
    }


    public void setPricePerItem(double pricePerItem) {

        if (pricePerItem > 0) {

            this.pricePerItem = pricePerItem;

        } else {

            throw new IllegalArgumentException(
                    "Price must be greater than 0."
            );
        }
    }


    public void setDeliveryCharge(double deliveryCharges) {

        if (deliveryCharges >= 0) {

            this.deliveryCharges = deliveryCharges;

        } else {

            throw new IllegalArgumentException(
                    "Delivery charges cannot be negative."
            );
        }
    }


    public String getProductName() {

        return productName;
    }


    @Override
    public double calculateBill() {

        return (quantity * pricePerItem)
                + deliveryCharges;
    }


    @Override
    public void orderStatus() {

        System.out.println(
                "Your online order is on the way."
        );
    }


    @Override
    public void displayDetails() {

        System.out.println(
                "Product : " + productName
        );

        System.out.println(
                "Quantity : " + quantity
        );

        System.out.println(
                "Price Per Item : ₹" + pricePerItem
        );

        System.out.println(
                "Delivery Charges : ₹" + deliveryCharges
        );

        System.out.println(
                "Total Bill : ₹" + calculateBill()
        );
    }
}


// ======================================================
// STORE PICKUP ORDER
// ======================================================

class StorePickupOrder implements Order {

    private String productName;
    private int quantity;
    private double pricePerItem;
    private String pickupStore;


    StorePickupOrder(
            String productName,
            int quantity,
            double pricePerItem,
            String pickupStore
    ) throws InvalidOrderException {

        this.productName = productName;

        setQuantity(quantity);

        setPricePerItem(pricePerItem);

        this.pickupStore = pickupStore;
    }


    public void setQuantity(int quantity)
            throws InvalidOrderException {

        if (quantity > 0) {

            this.quantity = quantity;

        } else {

            throw new InvalidOrderException(
                    "Quantity must be greater than 0."
            );
        }
    }


    public void setPricePerItem(double pricePerItem) {

        if (pricePerItem > 0) {

            this.pricePerItem = pricePerItem;

        } else {

            throw new IllegalArgumentException(
                    "Price must be greater than 0."
            );
        }
    }


    public String getProductName() {

        return productName;
    }


    @Override
    public double calculateBill() {

        return quantity * pricePerItem;
    }


    @Override
    public void orderStatus() {

        System.out.println(
                "Please collect your order from the pickup counter."
        );
    }


    @Override
    public void displayDetails() {

        System.out.println(
                "Product : " + productName
        );

        System.out.println(
                "Quantity : " + quantity
        );

        System.out.println(
                "Price Per Item : ₹" + pricePerItem
        );

        System.out.println(
                "Pickup Store : " + pickupStore
        );

        System.out.println(
                "Total Bill : ₹" + calculateBill()
        );
    }
}


// ======================================================
// CUSTOM EXCEPTION - INVALID ORDER
// ======================================================

class InvalidOrderException extends Exception {

    public InvalidOrderException(String message) {

        super(message);
    }
}


// ======================================================
// CUSTOM EXCEPTION - INSUFFICIENT BALANCE
// ======================================================

class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {

        super(message);
    }
}