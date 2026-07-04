// import java.util.ArrayList;
// import java.util.HashSet;
// import java.util.Iterator;
// import java.util.Collection;
import java.util.HashMap;
// import java.util.List;
import java.util.Map;
// import java.util.Set;
// import java.util.TreeSet;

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



public class collection01 {
    public static void main(String[] args) {
        Map<String,Integer> Students = new HashMap<>();

        Students.put("shehbaz",95);
        Students.put("raj",53);
        Students.put("sonu",75);
        Students.put("minto",25);

        System.out.println(Students.get("raj"));
        System.out.println(Students.keySet());
        System.out.println(Students.toString());

        // System.out.println(Students.get("raj"));

        for (String name : Students.keySet()) {
            System.out.println(name);
        }
    }
}
