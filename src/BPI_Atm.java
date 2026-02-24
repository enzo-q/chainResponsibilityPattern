public class BPI_Atm {
    public static void main (String[]args) {
        ATMDispenseChain atmDispenser = new ATMDispenseChain();
        int amount = 2970; // Amount to be dispensed 270, 250. Try changing to 2910 to test the remainder handling
        
        // Basic validation: Reject amounts that are obviously impossible 
        // given the smallest denomination (20) and the math of 50s and 20s.
        if (amount < 20 || amount == 30 || amount % 10 != 0) {
            System.out.println("Error: Enter a valid amount. Cannot dispense amounts ending in 10 or 30, or anything not a multiple of 10.");
            return;
        } 
        atmDispenser.dispense(new Currency(amount));
    }
}