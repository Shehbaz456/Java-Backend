
// import java.util.Scanner;

// public class Demo {
//   public static void main(String a[]) {
//     int arr[] = new int[5];
//     Scanner sc = new Scanner(System.in);

//     for (int i = 0; i < arr.length; i++) {
//        System.out.println("Provide input for Index : " + i);
//       arr[i] = sc.nextInt();
//     }
//     System.out.println("array Contains ");
//     for(int val : arr){
//       System.out.println(val);
//     } 
//   }
// }

// public class Demo {
//   public static void main(String a[]) {
//    int arr[] = new int[50];
//    int arr1[] = new int[]{2,4,2,5,7,4,5,4,7,6,9,9,4,5,3,6,7,8,1};  
//    int max = 0;
//    int min = arr1[0];
//    int sum = 0;
//    int countEvenElem=0;
//    //occurrences
//    int findNum = 9;
//    int countAccurrenceOfnumber = 0;
//    // linear search;
//    for(int value : arr1){
//     if(value>max){
//       max=value;
//     }
//     if(value<min){
//       min=value;
//     }
//     if(value%2==0){
//       countEvenElem++;
//     }
//     if(findNum==value){
//       countAccurrenceOfnumber++;
//     }
//     sum+=value;
//   }
//   System.out.println("max value : " + max);
//   System.out.println("min value : " + min);
//   System.out.println("countEvenElem : " + countEvenElem);
//   System.out.println("occurrences of number : " + countAccurrenceOfnumber);
//   System.out.println("sum :  " + sum);  
//   }
// }

// Reverse the array in place.
// public class Demo {
//   public static void main(String a[]) {
//    int arr1[] = new int[]{2,4,7,8,1};  
//        for(int val : arr1){
//       System.out.print(val + " " );   
//     }
//   // reverce array.
//   int i = 0;
//   int j = arr1.length -1;
//   while (i<j) {
//       int temp=arr1[i];
//       arr1[i] = arr1[j];
//       arr1[j] = temp;
//       i++;j--;
//     }
//     for(int val : arr1){
//       System.out.print( val +" " );   

//     }
//   };
// }

// public static boolean isSorted(array){
//     if (array == null || array.length <= 1) {
//       return true;
//     }
//     boolean increasing = true;
//     boolean decreasing = true;

//     for (int i = 0; i < array.length - 1; i++) {
//         if (array[i] > array[i + 1]) {
//             increasing = false;
//         }
//         if (array[i] < array[i + 1]) {
//             decreasing = false;
//         }
//     }
//     // It is sorted if it matches either pattern
//     return increasing || decreasing;
// }

// public class Demo {
//   public static void main(String a[]) {
//    int arr[] = new int[]{2,4,7,8};  

//             System.out.println("Is sorted descending: " + isSorted(arr));

//   };
// }

// public class Demo {
//   public static void main(String a[]) {
//   int arr[] = new int[]{2,4,7,8};     
//   int max = Integer.MIN_VALUE;
//   int secondMax = Integer.MIN_VALUE;

//     for(int value : arr){
//         if(value > max){
//           secondMax = max;
//           max = value;
//         }else if(value > secondMax && value != max){
//             secondMax = value;
//         }
//     }
//     if(secondMax == Integer.MIN_VALUE){
//     System.out.println("Second largest doesn't exist");
//     }
//     System.out.println("second max " + secondMax);
//   };
// }

// Move all zeros to the end.

// import java.util.Arrays;

// public class Demo {
//   public static void moveZero(int[] arr) {
//         int inserPos = 0;
//     for (int i = 0; i < arr.length; i++) {
//       if(arr[i]!= 0){
//         arr[inserPos] = arr[i];
//         inserPos++;
//       }
//     }
//     for (int i = inserPos; i < arr.length; i++) {
//       arr[i] = 0;
//     }
//   }
//   public static void main(String a[]) {
//     int[] arr = new int[]{0,1,3,0,5,0,6,0,5,6,7};
//     moveZero(arr);
//     System.out.println(Arrays.toString(arr));
//   };
// }

// // Remove duplicates from a sorted array.
// import java.util.Arrays;
// public class Demo {
//   public static void main(String a[]) {
//     int[] arr = new int[]{-4,-3,-2,-1,0,1,2,2,2,3,5,5,6,6,7,8};
//     int uniqueIndex=0;
//     for (int i = 1; i < arr.length; i++) {
//       if(arr[i]!=arr[i-1]){
//         uniqueIndex++;
//         arr[uniqueIndex]=arr[i];
//       }
//     }
//     // Calculate the total number of unique elements found
//     int uniqueCount = uniqueIndex + 1;
//     // Step 2: Create a clean array containing ONLY the unique numbers
//     int[] uniqueArr = Arrays.copyOf(arr, uniqueCount);
//     System.out.println("Clean Array: " + Arrays.toString(uniqueArr));
//   };
// }















// import java.util.Arrays;

// public class BITDSA {
//     public static boolean isPalindrome(String str) {
//         // Handle null or empty string boundary cases
//         if (str == null || str.isEmpty()) {
//             return true;
//         }
//         str = str.toLowerCase();

//         int i = 0;
//         int j = str.length() - 1;
//         while (i < j) {
//             char leftChar = str.charAt(i);
//             char RightChar = str.charAt(j);

//             if (Character.toLowerCase(leftChar) != Character.toLowerCase(RightChar)) {
//                 return false;
//             }
//             i++;
//             j--;
//         }
//         return true;
//     }

//     public static void main(String[] args) {
//         // String str = "Shehbaz";
//         // String[] arr = str.split(" ");
//         // System.out.print(Arrays.toString(arr));

//         // for (int i = 0; i < str.length(); i++) {
//         // System.out.print(str.charAt(i));
//         // }

//         // String revstr = "";
//         // for (int i = str.length() - 1; i >= 0; i--) {
//         // revstr = revstr + str.charAt(i);
//         // }
//         // System.out.println(revstr);

//         // char[] arr = str.toCharArray();
//         // System.out.println(Arrays.toString(arr));
//         // int i=0;
//         // int j=arr.length - 1;
//         // while (i<j) {
//         // // swap
//         // char temp = arr[i];
//         // arr[i] = arr[j] ;
//         // arr[j] = temp;
//         // i++;j--;
//         // }
//         // String revstr = new String(arr);
//         // System.out.println(revstr);

//         // // count vowel in a string;
//         // String str = "Shehbaz";
//         // String vowels = "aeiouAEIOU";
//         // int vowelCount = 0;
//         // for (int i = 0; i < str.length(); i++) {
//         // if(vowels.indexOf(str.charAt(i))!= -1){
//         // vowelCount++;
//         // }
//         // }
//         // System.out.println(vowelCount);

//         // check string is Palindrome or Not;
//         String str = "NooN";

//         System.out.println(checkPalindrome(str));

//     }
// }

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * BITDSA
 */


// public class BITDSA {
// public static void main(String[] args) {

//     // Comparator<Integer> com = new Comparator<Integer>() {

//     //     public int compare(Integer i, Integer j) {
//     //             if(i%10 > j%10){
//     //                 return 1;
//     //             }else{
//     //                 return -1;
//     //             }
//     //     }
        
//     // };
//     // List<Integer> nums = new ArrayList<>();
//     // nums.add(29);
//     // nums.add(27);
//     // nums.add(24);
//     // nums.add(23);
//     // nums.add(25);
//     // nums.add(22);

//     // Collections.sort(nums,com);

    // Comparator<String> com = new Comparator<String>() {
    //     public int compare(String i, String j){
    //         if(i.length() > j.length()){
    //             return 1;
    //         }else{
    //             return -1;
    //         }
    //     }
    // };

    // List<String> names = new ArrayList<>();

    // names.add("shehbaz");
    // names.add("sonu");
    // names.add("akib");
    // names.add("afroz");
    // names.add("Amit");
    // names.add("ultimo");
    // names.add("Amir khan");

    // Collections.sort(names,com);
    // System.out.println(names);
// }    
// }



class Students implements Comparable<Students> {
    int age;
    String name;

    public Students(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Students [age=" + age + ", name=" + name + "]";
    }


    public int compareTo(Students that){
        if(this.age > that.age){
            return 1;
        }else{
            return -1;
        }
    }
    
}

public class BITDSA {
public static void main(String[] args) {

    // Comparator<Students> com = (Students i,Students j)-> i.age>j.age ? 1 : -1;
    Comparator<Students> com = ( i, j)-> i.age>j.age ? 1 : -1;

    List<Students> studs = new ArrayList<>();
    studs.add(new Students(33, "shehbaz"));
    studs.add(new Students(13, "sonu"));
    studs.add(new Students(53, "Raja"));
    studs.add(new Students(73, "Minto"));

    // Collections.sort(studs,com);
    Collections.sort(studs);
    for (Students s : studs) {
        System.out.println(s);
    }

}    
}