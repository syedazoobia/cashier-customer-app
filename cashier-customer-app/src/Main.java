import model.Customer;
import model.Cashier;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        Customer customer = new Customer(name, 50000);

        System.out.print("Enter bill amount: ");
        int bill = sc.nextInt();

        Cashier cashier = new Cashier(bill);

        System.out.print("Enter amount customer will pay: ");
        double paid = sc.nextDouble();

        
            customer.pay(paid);           
            cashier.showbill(customer); 
      

        System.out.println("\n\nRemaining wallet balance: " + customer.getWalletBalance());

        sc.close();
    }
}
