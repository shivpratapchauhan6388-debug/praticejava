import java.util.Scanner;
public class cwh_19_ch4_ps {
    public static void main (String[] args) {

        // Question 2
        byte m1, m2, m3;
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your marks in Physics");
        m1 = sc.nextByte();
        System.out.println("Enter your marks in Chemistry");
        m2 = sc.nextByte();
        System.out.println("Enter your marks in Mathematics");
        m3 = sc.nextByte();
        float avg = (m1+m2+m3)/3.0f;
        if(avg>=40 && m1>=33 && m2>=33 && m3>=33 ){
            System.out.println("your overall percentage" + avg);
        }
        else{
            System.out.println("sorry,you have not been promoted! please try again");
        

        // // Question 3
//          Scanner sc = new Scanner (System.in);
//          System.out.println("Enter your income in Lakhs per annum");

//          float tax =0;
//          float income =3.3f;
//          if(income<2.5){
//             tax = tax  +0;
//          }
//          else if(income>2.5f && tax <=5f){
//             tax = tax + 0.05f *(income-2.5f);
//          }
//           else if(income>5f && tax <=10f){
//               tax = tax + 0.05f *(5.0f-2.5f);
//             tax = tax + 0.2f *(income-5f);
            
//         }
//           else if(income>5f && tax <=10f){
//             tax = tax + 0.05f *(income-2.5f);
//         }
//         else if(income>10.0f){
//              tax = tax + 0.05f *(5.0f-2.5f);
//              tax = tax + 0.2f *(5.0f-2.5f);
//              tax = tax + 0.3f *(income-10.0f);
//         }
//         System.out.println("the total tex paid by the emploee is:" y+ income);

        //   Question 4

        // Scanner sc = new Scanner(System.in);
        //  int day  =sc.nextInt();
        // switch (day) {
        //     case 1-> System.out.println("Monday");
        //     case 2-> System.out.println("Tuesday");
        //     case 3-> System.out.println("Wednesday");
        //     case 4-> System.out.println("Thursday");
        //     case 5-> System.out.println("Friday");
        //     case 6-> System.out.println("Saturday");
        //     case 7-> System.out.println("Sunday");
        
        }
          
            
    }
        
}




            
    






        
    

