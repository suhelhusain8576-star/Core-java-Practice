public class cwh_32_method_overloading {
    static void  foo(){
        System.out.println("Good morning bro!");
    }
    static void foo(int a){
        System.out.println("Good morning" + a +"bro!");

    }
    static void foo(int a , int b){
        System.out.println("Good morning" + a + "bro!");
        System.out.println("Good morning"+ a + "bro!");
    }


    static void change(int a){
        a = 98;
    }
    static void change2(int [] arr){
        arr[0] = 98;
    }
    
    static void  telljoke(){
         System.out.println("I invented a new word!\n" + 
                                            "Plagiarism");
    }
    
    
    public static void main(String [] args){

        foo();
        foo(3000);
        foo(3000,4000);
       // tellJoke();
    //    int [] marks = {52, 73, 77, 89, 94};
    //    int x = 45;
    //    change(x);
    //    System.out.println("The value of x after running change is :" + x);
    // int [] marks = {52,43,56,7,88,55};
    // change2(marks);
    // System.out.println("The value of x after running change is: "  +marks[0]);



    
    }
}

    

//     static  int logic(int x, int y){
//         int z;
//         if(x>y){
//             z = x+y;
//         }
//         else{
//             z = (x+y)*5;

//         }
//         return z;

//     }
//     public static void main(String[] args) {
//         int a = 5;
//         int b =7;
//         int c;
        
//         // Metohd invocation using object creation
//         // 
//         c =logic  (a,b);
//         int a1 = 2;
//         int b1 = 1;
//         int c1;
//         // Metohd invocation using object creation  
//         if(a1>b1){
//             c1 = a1+b1;
//         }
//         else {
//             c1 = (a1 +b1)*5;

//         }
//         System.out.println(c);
//         System.out.println(c1);
//         }
        
    
// }
