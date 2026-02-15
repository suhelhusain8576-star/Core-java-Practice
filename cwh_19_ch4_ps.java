//public class cwh_19_ch4_ps {
    import java.util.Scanner;
   
    public static void main(String[] args) {
    //    int a = 10;
    //    System.out.println("I am 11");
    // //  } else {
    //      System.out.println("I am not 11");



    //Questiom 2;



    //    }
    // }
    byte m1, m2, m3;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your makrs in physices");
    m1 = sc.nextByte();
    System.out.println("Enter your marks Chemistry");
    m2 = sc.nextByte();
    System.out.println("Enter your marks in Matheamtics");
    m3 = sc.nextByte();
    float avg = (m1+m2+m3)/3.0f;
    if(avg>= 40 && m1>= 33&& m2 >= 33 && m3>=33) 

        System.out.println("Congratulations, you have been promoted");
    }
    else{
        System.out.println("Sorry , you have not been promoted ! please try again");
    }
}




