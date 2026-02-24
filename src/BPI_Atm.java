public class BPI_Atm {
    public static void main (String[]args) {
        ATMDispenseChain atmDispenser = new ATMDispenseChain();
        int amount = 2970; // Amount to be dispensed 270, 250. Try changing to 2910 to test the remainder handling
        
        if (amount % 10 != 0) {
            System.out.println("Amount should be in multiples of 10.");
        } 
        atmDispenser.dispense(new Currency(amount));
    }
}