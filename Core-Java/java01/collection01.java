// import java.util.ArrayList;
// import java.util.HashSet;
// import java.util.Iterator;
// import java.util.Collection;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
// import java.util.List;
import java.util.Map;
// import java.util.Set;
// import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.stream.Stream;

// public class collection01 {
//     public static void main(String[] args) {
//         // Collection<Integer> nums = new ArrayList<Integer>();
//         // List<Integer> nums = new ArrayList<Integer>();
//         // Set<Integer> nums = new HashSet<Integer>();
//         // Set<Integer> nums = new TreeSet<Integer>();
//         Collection<Integer> nums = new TreeSet<Integer>();
//         nums.add(3);
//         nums.add(14);
//         nums.add(5); 
//         nums.add(5); 
//         nums.add(15);
//         nums.add(54);
//         nums.add(62);
//         nums.add(7);
      
//         Iterator<Integer> values =  nums.iterator();

//         while (values.hasNext()) {
//             System.out.println(values.next());
//         }
        
//         // System.out.println(nums);
//         // System.out.println(nums.indexOf(6));
//         // System.out.println(nums.get(2));

        

//         // for (int num : nums) {
//         //     System.out.println(num);
//         // }
//     }

// }



// public class collection01 {
//     public static void main(String[] args) {
//         Map<String,Integer> Students = new HashMap<>();

//         Students.put("shehbaz",95);
//         Students.put("raj",53);
//         Students.put("sonu",75);
//         Students.put("minto",25);

//         System.out.println(Students.get("raj"));
//         System.out.println(Students.keySet());
//         System.out.println(Students.toString());

//         // System.out.println(Students.get("raj"));

//         for (String name : Students.keySet()) {
//             System.out.println(name);
//         }
//     }
// }



// /**
//  * collection01
//  */
// public class collection01 {
//     public static void main(String[] args) {
//         // List<Integer> nums = Arrays.asList(11,2,3,5,77,6,4);
//         // System.out.println(nums); 

//         // Consumer<Integer> con = new Consumer<Integer>() {
//         //     public void accept(Integer n){
//         //         System.out.println(n);
//         //     }
//         // }; 
//         // @FunctionalInterface - we can implement lamda expression.
//         // Consumer<Integer> con = n -> System.out.println(n); 
//         // nums.forEach(con); 
//         // nums.forEach( n -> System.out.println(n)); 

//         List<Integer> nums = Arrays.asList(11,2,3,5,77,6,4);
//         // System.out.println(nums); 
//         // start streams
//         // Stream<Integer> s1 = nums.stream();
//         // Stream<Integer> s2 = s1.filter(n-> n % 2==0);
//         // Stream<Integer> s3 = s2.map(n->n*2);
//         // int result = s3.reduce(0, (e,c)->e+c);


//         // int result = nums.stream().filter(n-> n%2==0).map(n->n*2).reduce(0,(c,e)-> c + e);
//         // System.out.println(result);


//         Stream<Integer> sortedList = nums.stream().filter(n-> n%2==0).sorted();
//         // System.out.println(result);

//         sortedList.forEach(n->System.out.println(n));        


//         // System.out.println(s1);
//         // s1.forEach(n->System.out.println(n));
//         // s1.forEach(n->System.out.println(s2));    
//         // s3.forEach(n->System.out.println(n));
//     }
    
// }







