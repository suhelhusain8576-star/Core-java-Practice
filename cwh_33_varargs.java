public class cwh_33_varargs {
    static int sum(int a, int b){
        return a+b;
    }
    public static void main(String [] args){
        // System.out.println("Welcome to Varargs Tutorial ");
        // System.out.println("The sum of 4 and 5 id :" + sum(4,5));
        static int sum(int ...arr){
            int[  ] arr;
            int result = 0;
            for(int a: arr){
             result +=a;
            


            }
   // public static void main(String[] args){
        System.out.println("Welcome to Varargs Tutorial");
        System.out.println("The sum of 4 and 5 is: sum(..arr.4, 5");
        

            
        }
    }

    
}
