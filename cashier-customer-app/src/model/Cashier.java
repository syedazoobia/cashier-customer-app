package model;

public class Cashier {
    private int billamount;
    private int[] notes = {5000, 1000, 500, 100, 50, 20, 10, 5, 2, 1};

    public Cashier(int billamount){
        this.billamount = billamount;
    }

    public int getbillamount(){
        return billamount;
    }

    public void showbill(Customer customer){
        int paid = customer.getamountpaid();
        System.out.println("\n======RECEIPT======");
        System.out.println("Customer  :"+ customer.getname());
        System.out.println("Bill      :"+billamount);
        System.out.println("Paid      :"+paid);
        System.out.println();

         if (paid < billamount) {
            System.out.println("Need more: " + (billamount - paid));
            return;
        }

        int change = paid - billamount;
        System.out.println("Change    :"+change);

         if (change == 0) {
            System.out.println("Exact amount paid. Thank you!");
            return;
        }

         for (int note : notes) {
            while (change >= note) {
                System.out.print(note + " ");
                change -= note;
            }
        }
        System.out.println();
        customer.receivechange(paid - billamount);
        System.out.println("===================");

    }

}
