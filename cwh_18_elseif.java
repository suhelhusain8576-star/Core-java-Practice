import java.util.Scanner;

public class cwh_18_elseif {
    public static void main(String[] args) {
        int age;

        System.out.println("Enter your Age :");
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();
        switch(age){
            System.out.println("You are going to become an Adoult !");
            break;
            case 23:
                System.out.println("You are going to  join a job !");
                break;
            case 60:
                System.out.println("you are going to get retired!");
                break;
            default:
                System.out.println("Thanks for using to get to retired!");
                break;
        }
        System.out.println("Thanks for using my java code!");

    }



        }



//         if  (age>56){
//         System.out.println("you are experienced!");
    
//     }
//     else if(age>46){
//         System.out.println("you are semi -experienced!");

//     }
//     else if(age>36) {
//         System.out.println("you are semi - semi- experienced!");
//     }
//     else{
//         System.out.println("You are not experienced!");
//     }

//     }


// }
       
    

