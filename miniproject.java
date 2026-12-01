public class miniproject {
    public static void main(String[] args) {
        Customer cust = new Customer("Sumeet", 18,"100000000", 101, "Ulhasnagar", 15000);
        DeliveryPartner partner = new DeliveryPartner("Jeetu", 25, "12302374125036", 52, "Non Gear", 5);
        OnlineOrder online = new OnlineOrder("Burger", 5, 150, 70);
        DineInOrder dine = new DineInOrder("Pizza", 10, 300, 12);

        cust.addMoney(10000);
        cust.displayDetails();
        cust.placeOrder(true);
        cust.showRole();
        
        


        partner.acceptOrder();
        partner.displayDetails();
        partner.showRole();
       

        System.out.println("Total bill :"+online.calculateBill());
        online.orderStatus();

        System.out.println("Total bill :"+dine.calculateBill());
        dine.orderStatus();

        
    }
    
}
 abstract class Person{
    private String name;
    private int age;
    private String phoneNumber;

    Person(){}
    Person(String name,int age,String phoneNumber){
        this.name = name;
        setAge(age);
        setPhoneNumber(phoneNumber);
        
    }

    public abstract void displayDetails();

    public abstract void showRole();

    public String getName(){
        return name;
    }
    public void setAge(int age) {
    if(age > 0){
        this.age = age;
    }else{
        System.out.println("Invalid Age");
    }
    }
    public int getAge(){
        return age;
    }
    
    public void setPhoneNumber(String phoneNumber) {
    if(phoneNumber.length() == 10){
        this.phoneNumber = phoneNumber;
    }else{
        System.out.println("Invalid Number");
    }

    }
    
    public String getPhoneNumber(){
              return phoneNumber;
        }
       
    }



class Customer extends Person{
    private int customerId;
    private String address;
    private double walletBalance;

    Customer(){}

    Customer(String name,int age,String phoneNumber,int customerId,String address,double walletBalance){
        super(name, age,phoneNumber);
        this.customerId = customerId;
        this.address = address;
        setWalletBalance(walletBalance);
    }
    public void setWalletBalance(double walletBalance){
        if(walletBalance >= 0){
           this.walletBalance = walletBalance;
        }else{
            System.out.println("Enter Valid Amount");
        }
    }

    public void addMoney(double amt){
        if(amt > 0){
            walletBalance += amt;
        }else{
            System.out.println("Enter Valid Amount");
        }

    }
    public void placeOrder(){
        System.out.println("Your order has been placed successfully. ");
    }

    public void placeOrder(boolean expressDelivery){
        System.out.println("Your order has been placed successfully. ");
       if(expressDelivery == true){
            System.out.println("Express Delivery is Selected");

       }else{
            System.out.println("Normal Delivery is Selected");
       }
        
    }

    @Override
    public void displayDetails(){
        System.out.println("Customer Name : "+super.getName());
        System.out.println("Customer Age : "+super.getAge());
        System.out.println("Customer PhoneNumber : "+ super.getPhoneNumber());
        System.out.println("Customer Id : "+customerId);
        System.out.println("Customer Address : "+address);
        System.out.println("Customer WalletBalance : "+walletBalance);
    }
    @Override
    public void showRole(){
        System.out.println("Role is Customer");

    }
}

class DeliveryPartner extends Person{
    private int partnerId;
    private String vehicleType;
    private double rating;

    DeliveryPartner(){}

    DeliveryPartner(String name,int age,String phoneNumber,int partnerId,String vehicleType,double rating){
        super(name, age,phoneNumber);
        this.partnerId = partnerId;
        this.vehicleType = vehicleType;
        setRating(rating);
        
    }

    public void acceptOrder(){
        System.out.println("Order Accepted\r\n" + //
                        "Delivery Partner : "+super.getName()+"\r\n" + //
                        "Estimated Time : 25 mins");
    }
    public void setRating(double rating){
        if(rating > 0 && rating <= 5){
        this.rating = rating;
        }else{
            System.out.println("Invalid Rating");
        }
    }

    @Override
    public void displayDetails(){
        System.out.println("Partner Name : "+super.getName());
        System.out.println("Partner Age : "+super.getAge());
        System.out.println("Partner PhoneNumber : "+super.getPhoneNumber());
        System.out.println("Partner Id : "+partnerId);
        System.out.println("Vehicle Type : "+vehicleType);
        System.out.println("Partner Rating : "+rating);
    }
    @Override
    public void showRole(){
        System.out.println("Role is DeliveryPartner");

    }

}

 interface Order{
    double calculateBill();

    void orderStatus();
  
}

class OnlineOrder implements Order{
 private String foodName;
 private int quantity;
 private double pricePerItem;
 private double deliveryCharge;


 OnlineOrder(){}

 OnlineOrder(String foodName,int quantity,double pricePeritem,double deliveryCharge){
    this.foodName = foodName;
    this.quantity = quantity;
    this.pricePerItem = pricePeritem;
    this.deliveryCharge = deliveryCharge;
    
 }


    public double calculateBill(){
       return (quantity * pricePerItem) + deliveryCharge;
    }

    public void orderStatus(){
        System.out.println("Foodname = "+foodName);
        System.out.println("Quantity = "+quantity);
        System.out.println("Current Order Status : PLACED");
    }

}
class DineInOrder implements Order{
private String foodName;
 private int quantity;
 private double pricePerItem;
 private int tableNumber;

 DineInOrder(){}

 DineInOrder(String foodName,int quantity,double pricePeritem,int tableNumber){
    this.foodName = foodName;
    this.quantity = quantity;
    this.pricePerItem = pricePeritem;
    this.tableNumber = tableNumber;
    
 }

public double calculateBill(){
    return (quantity * pricePerItem);
}

public void orderStatus(){
    System.out.println("Foodname = "+foodName);
    System.out.println("Quantity = "+quantity);
    System.out.println("Table Number = "+tableNumber);
    System.out.println("Your Order has been PLACED");
    }


}
