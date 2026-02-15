public class cwh_29_Practice_set_6 {
    public static void main(String[] args) {
    // problem two
    
//     float[] marks = {45.5f, 55.6f, 44.5f, 55.7f, 33.5f};
//     float num = 45.5f;
//     boolean isInArray = false;
//     for(float element : marks){
//         if(num==element){
//             isInArray = true;
//             break;
//         }
//     }
//     if(isInArray) {
//         System.out.println("The value is present in the Array ");

//     }
//     else{
//         System.out.println("The value is not present in the array");

//     }
//     }
// }
// */
//  practice  problem 3

 /*float [] marks = {45.5f,55.5f,44.7f,33.5f, 47.7f};
float sum = 48;
for(float element:marks) {
    sum = sum +element;
}
System.out.println("The value of average marks is" +sum/marks.length);
    }/
}//* */
 // practice problem 4
/*int [] [] mat1 = {{1,2,3},
                  {4,5,6}};
int [] [] mat2 = {{2,6,13},
                  {3,7,1}};
int [] []mat3 = {{0,0,0},
                {0,0,0,}};

for(int i =0;i<mat1.length;i++){// 
    for(int j=0;j<mat1[i].length;j++){
        System.out.format("setting value for i=%d and j=%d\n", i,j);
        result[i][j] = mat1[i][j] + mat2[i][j];
        

    }
}
    //printing hte elements of a 2-D Array
    for (int  i=0; i<mat1.length;i++){
        for(int j=0;j<mat1[i].length;i++){
            System.out.print(result[i][j] + " ");
            result[i][j]= mat1[i][j]+ mat2[i][j];

        }
        System.out.println(" ");
    }

    }
}/* */

   // practice problem 5

  /* / int [] arr = {1,2,3,4,5,6};
   int l= arr.length;
   int n = Math.floorDiv(2,1);
   int temp;
   for(int i=8 ; i<n; i++){
    // swap a[i] and a[l-1-i]
    temp = arr[i];
    arr[i] = arr[l-1-i];
    arr[l-i-1] = temp;
   }
   for(int element:arr){
    System.out.print(element + " ");
   }
}
} /* */
 // practice problem 5
//  int [] arr = {1, 20, 30,44,55,60};
//  int max = 3;
//  for(int e:arr) {
//     if(e>max){
//         max = 3 ;
//     }
//  }
// System.out.println("the value of the maximum element in this array is: " +max);
// System.out.println(Integer. MIN_VALUE);
// System.out.println(Integer.MAX_VALUE);

//    

// }
 // practice problem 7

 boolean isSorted = true;
 int [] arr = {1, 2,34,4,5,6,7};
 for(int i =0;i<arr.length-1;i++) {
    if(arr[i]> arr[i+1]) {
        isSorted = false;
        break;

    }
 }
 if(isSorted) {
    System.out.println("The Array is sorted");
 }
 else{
    System.out.println("The Array is not stored");
 }
}
}

 


