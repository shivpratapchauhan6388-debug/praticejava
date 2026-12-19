
import java.util.Scanner;

public class cwh_18_elseif {
    public static void main(String[] args) {
        int age;
        System.out.println("Enter Your Age");
        Scanner sc =new Scanner(System.in);
        age = sc.nextInt();
        // if (age>56){
        //     System.out.println("you are experienced!");
        // }
        // else   if(age>46){
        //      System.out.println("you are semi_experienced!");
        // }
        //      else   if(age>36){
        //      System.out.println("you are semi_ semi_experienced!");
        // }
        // else{
        //       System.out.println("you are not experienced");
        // }

         
        switch(age) { 
            case 18:
                System.out.println("you are going to become an Adulti!");
                break;
            case 23:
                 System.out.println("you are going to join a job!");
                 break;
            case 68:
                 System.out.println("you are going to get retired!");
                break;
            default:
                System.out.println("Enjoy your life!");
        }
        }
                
                


    }

        

           

    

