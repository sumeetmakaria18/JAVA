import java.util.ArrayList;
import java.util.Scanner;

public class miniproject2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Customer cust = new Customer("Sumeet", 
                                     18, 
                                     "1234567890", 
                                     69, 
                                     "Ambernath", 
                                     10000);

        DeliveryPartner dPartner = new DeliveryPartner("Rahul", 
                                                       28, 
                                                       "8520359740", 
                                                       501, 
                                                       "Two Wheeler");


        
        char choice;

        do{
        System.out.println("Enter 1 for Add Product");
        System.out.println("Enter 2 for Remove Product");
        System.out.println("Enter 3 for Update Product");
        System.out.println("Enter 4 for Display Cart");
        System.out.println("Enter 5 for Search Product");

            System.out.print("Enter the method : ");
            int method = sc.nextInt();

            switch (method)
            {
                case 1:
                    System.out.print("Add Product :");
                    cust.addToCart(sc.next());
                    break;

                case 2:
                    System.out.print("remove  :");
                    cust.removeFromCart(sc.next());
                    break;

                case 3:
                    System.out.print("Update Product :");
                    cust.updateCart(sc.nextInt(),sc.next());
                    break;

                case 4:
                    System.out.print("Display Cart :");
                    cust.displayCart();
                    break;

                case 5:
                    System.out.print("Search Product :");
                    cust.searchProduct(sc.next());;
                    break;

                default :
                    System.out.println("Invalid Method");
                    break;
            }
                System.out.println();
            System.out.print("do you want to continue:  (Y/N) :-  ");
            choice = sc.next().charAt(0);


        }while(choice == 'y' || choice == 'Y');
        
    try{
        onlineOrder.setQuantity(18);
    }catch(InvalidOrderException e){
        System.out.println(e.getMessage());
    }

    try{
        cust.placeOrder(180);
    }catch(InsufficentBalanceException e){
        System.out.println(e.getMessage());
    }

       sc.close();
        
        
    }
    
}
abstract class Person {
    private String name;
    private int age;
    private String phoneNumber;

    Person(){}

    public void setAge(int age){
        if(age > 0){
            this.age = age;
        }else{
            throw new IllegalArgumentException();
        }
    }

    public void setPhoneNumber(String phoneNumber){
        if(phoneNumber.length() == 10){
           this.phoneNumber = phoneNumber;
        }else{
            throw new IllegalArgumentException(); 
        }
    }

    Person(String name,int age,String phoneNumber){
        this.name = name;
        setAge(age);
        setPhoneNumber(phoneNumber);
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }
    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }

     abstract public void displayDetails();
    
    
    abstract public void showRole();
    
}



class Customer extends Person{
    private int customerId;
    private String address;
    private double walletBalance;

    private ArrayList<Order> order  = new ArrayList<>();

    Customer(){}

    Customer(String name,int age,String phoneNumber,int customerId,String address,double walletBalance){
        super(name, age, phoneNumber);
        this.customerId = customerId;
        this.address = address;
        setWalletBalance(walletBalance);
    }

    public void setWalletBalance(double walletBalance){
        if(walletBalance >= 0){
            this.walletBalance = walletBalance;
        }else{
           throw new IllegalArgumentException();
        }
    }

    

    public void addMoney(double amount){
        if(amount > 0){
            walletBalance += amount;
        }else{
            throw new IllegalArgumentException(); 
        }
    }
//PLACE ORDER

    public void placeOrder(double bill)throws InsufficentBalanceException{
        if(this.walletBalance >= bill){
            walletBalance -= bill;  
        }else{
            throw new InsufficentBalanceException("Insufficient Balance");
        }
       }

       

       public void addToCart(String product){
                    cart.add(product);
       }
       public void removeFromCart(String product){
                    cart.remove(product);
       }
       public void updateCart(int index,String product){
                    cart.set(index,product);
       }
       public void displayCart(){
                   System.out.println(cart);
       }
       public void searchProduct(String product){
                   System.out.println(cart.contains(product));
       }
    //METHOD OVERLOADING
    public void placeOrder(double bill,boolean expressDelivery) throws InsufficentBalanceException{
       placeOrder(bill);
        if(expressDelivery){
            System.out.println( "Express Delivery Selected.");
        }else{
            System.out.println(
                    "Normal Delivery Selected."
            );
        }
    }
    @Override
    public void displayDetails(){

    System.out.println("Name : "+getName());
    System.out.println("Age : "+getAge());
    System.out.println("PhoneNumber : "+getPhoneNumber());
    System.out.println("Customer Id : "+customerId);
    System.out.println("Address : "+address);
    System.out.println("WalletBalance : "+walletBalance);
    System.out.println("Total Order : "+order.size);
    }
    @Override 
    public void showRole(){
        System.out.println("Role is Customer");
    }
}

// ======================================================
// DELIVERY PARTNER
// ======================================================

class DeliveryPartner extends Person{
    private int partnerId;
    private String vehicleType;
    private double rating;

    DeliveryPartner(){}

    DeliveryPartner(String name,int age,String phoneNumber,int partnerId,String vehicleType){
        super(name, age, phoneNumber);
        this.partnerId = partnerId;
        this.vehicleType = vehicleType;
        rating = 0;
    }

    public void setRating(double rating){
        if(rating >= 1 && rating  <= 5){
            this.rating = rating;
        }else{
            throw new IllegalArgumentException("Rating must be between 1 and 5.");
        }
    }

    public double getRating(){
        return rating;
    }

    public void acceptOrder(){
        System.out.println("Delivery Partner accepted the order.");
    }

    @Override
    public void displayDetails(){
        System.out.println("Name : "+getName());
        System.out.println("Age : "+getAge());
        System.out.println("PhoneNumber : "+getPhoneNumber());
        System.out.println("Partner Id : "+partnerId);
        System.out.println("vehicle Type : "+vehicleType);
        System.out.println("Rating : "+getRating());
    }

    @Override
    public void showRole(){
        System.out.println("Role : Delivery Partner");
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

class OnlineOrder implements Order{
    private String productName;
    private int quantity;
    private double pricePerItem;
    private double deliveryCharges;

OnlineOrder(){}

OnlineOrder(String productName,int quantity,double pricePerItem,double deliveryCharges)throws InvalidOrderException{
    this.productName = productName;
    setPricePerItem(pricePerItem);
    setQuantity(quantity);
    setDeliveryCharge(deliveryCharges);
}

    public void setQuantity(int quantity)throws InvalidOrderException {
        if(quantity > 0){
            this.quantity = quantity;
        }else{
            throw new InvalidOrderException("Quantity Should be more than Zero");
        }
    }

    public void setPricePerItem(double pricePerItem){
        if(pricePerItem > 0){
            this.pricePerItem = pricePerItem;
        }else{
            throw new IllegalArgumentException();
        }
    }

    public void setDeliveryCharge(double deliveryCharges){
        if(deliveryCharges > 0){
            this.deliveryCharges = deliveryCharges;
        }else{
            throw new IllegalArgumentException("Delivery charges cannot be negative.");
        }
    }

    public String getProductName() {
        return productName;
    }

   public double calculateBill(){
    return ((quantity * pricePerItem) + deliveryCharges);

   }
    @Override
    public void orderStatus(){
        System.out.println("Your order is on the way");
    }

    @Override
    public void displayDetails(){
        System.out.println("Product : "+productName);
        System.out.println("Quantity : "+quantity);
        System.out.println("Price Per Item : "+pricePerItem);
        System.out.println("Delivery Charges : "+deliveryCharges);
        System.out.println("Total Bill : "+calculateBill());
    }
}

// ======================================================
// STORE PICKUP ORDER
// ======================================================

class StorePickUpOrder implements Order{
    private String productName;
    private int quantity;
    private double pricePerItem;
    private String pickUpstore;

    StorePickUpOrder(){}

    StorePickUpOrder(String productName,int quantity,double pricePerItem,String pickUpStore)throws IllegalArgumentException{
        this.productName = productName;
        setQuantity(quantity);
        setPricePerItem(pricePerItem);
        this.pickUpstore = pickUpStore;
    }

    public void setQuantity(int quantity){
        if(quantity > 0){
            this.quantity = quantity;
        }else{
            throw new IllegalArgumentException();
        }
    }

    public void setPricePerItem(double pricePerItem){
        if(pricePerItem > 0){
            this.pricePerItem = pricePerItem;
        }else{
            throw new IllegalArgumentException("Price must be greater than 0.");
        }
    }

    public String getProductName() {
        return productName;
    }

    @Override
    public double calculateBill(){
    return (quantity * pricePerItem);
   }
    
    public void orderStatus(){
        System.out.println("Please Pickup Your Order on Counter no. 28");
    }

    public void displayDetails(){
        System.out.println("Name : "+productName);
        System.out.println("Quantity : "+quantity);
        System.out.println("Price Per Item : "+pricePerItem);
        System.out.println("Pickup Store : "+pickUpstore);
        System.out.println("Total bill : "+calculateBill());
}

}

//---------------------------------------------
// CUSTOM EXCEPTION :-- INVALID ORDER EXCEPTION
//---------------------------------------------

class InvalidOrderException extends Exception{
    public InvalidOrderException(String message){
        super(message);
    }
}

//---------------------------------------------
// CUSTOM EXCEPTION :-- INSUFFIENT BALANCE EXCEPTION
//---------------------------------------------

class InsufficentBalanceException extends Exception{
    public InsufficentBalanceException(String message){
        super(message);
    }
}
