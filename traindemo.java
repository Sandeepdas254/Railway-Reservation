import java.util.*;

public class traindemo {
    public static void main(String[] args) {
        
        ArrayList<train> Alltrain = new ArrayList<>();
        Alltrain.add(new train(001,"Rajdhani Express","Erode","Chennai",300,150,150.00));
        Alltrain.add(new train(002,"Shatabdi Express","Erode","Bangalore",250,100,120.00));  
        Alltrain.add(new train(003,"Kovai SF Express","Kovai","Chennai",400,200,100.00));
        Alltrain.add(new train(004,"Yercaud Express","Tirupur","Chennai",350,175,180.00)); 
        Alltrain.add(new train(005,"Cbe Express","Erode","Covai",280,140,160.00));

        Scanner sc = new Scanner(System.in);
        int userChoice = 1;

         // Display all trains
        for(train t : Alltrain){
            t.displaytrainInfo();
        }

        // Booking loop
        while(userChoice == 1){
            System.out.println("\nPress 1 to book ticket or press 2 to exit");
            userChoice = sc.nextInt();
            
            if(userChoice == 1){
                System.out.println("Booking your train ticket...");
                // Add booking logic here
            }
            else if(userChoice == 2){
                System.out.println("Exiting the application...");
            }
            else{
                System.out.println("Invalid option! Try again.");
                userChoice = 1;
            }
        }

        sc.close();
    }
}