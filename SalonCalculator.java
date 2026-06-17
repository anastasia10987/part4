import java.util.Scanner; 

 

public class SalonCalculator { 

    public static void main( String[] args ) { 

 

        Scanner keyboard = new Scanner(System.in); 

 

        String name; 

        String service; 

 

        double basePrice, tip, total; 

 

        System.out.print( "Welcome to Sofia Beauty Salon! What is your name? " ); 

        name = keyboard.next(); 

 

        System.out.print( "What service would you like? (hair/nails/lashes) " ); 

        service = keyboard.next(); 

 

        System.out.print( "Enter the base price: $" ); 

        basePrice = keyboard.nextDouble(); 

 

        tip = basePrice * 0.15; 

 

        total = basePrice + tip; 

 

        System.out.println(); 

        System.out.println( "Client name: " + name ); 

        System.out.println( "Service: " + service ); 

        System.out.println( "Base price: $" + basePrice ); 

        System.out.println( "Tip (15%): $" + tip ); 

        System.out.println( "Total price: $" + total ); 

 

        System.out.println(); 

        System.out.println( "Thank you for visiting Sofia Beauty Salon!" ); 

    } 

} 