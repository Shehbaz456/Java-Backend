// package java01;
// import java.util.Calendar;

// public class hello {
//     public static void main(String[] args) {
//         // int num = 22;
//         // System.out.println("hello");
//         // System.out.println(3+6);
//         // System.out.println(num);

//         // int num = 1;
//         // byte by= 124;
//         // short sh = 588;
//         // long l = 34234l;
//         // float fl = 34234f;

//         // char c = 'k';
//         // String mo = "hello";

//         // System.out.println(0b101);
//         // int num2 = 1_00_00_000;
//         // System.out.println(num2);

//         // char ch= 'a';
//         // ch++;
//         // System.out.println(ch);

//     }
// }

// class Calculator{
//     public int add(int num1,int num2){
//         return num1+num2;
//     }
// }  

// public class Demo {
//     public static void main(String a[]){
//         int num1 = 4;
//         int num2 = 5;
//         Calculator calc = new Calculator();
//         System.out.println(new Calculator());
//        int result = calc.add(num1,num2);
//        System.out.println(result);
//     }

// }

// public class Demo {
//     public static void main(String a[]){
//     //     int num[]= {2,4,5,6};
//     //     num[2]=100;

//     //    System.out.println(num);

//     int nums[][] = new int[3][4];

//     for(int i=0;i<3;i++){
//     for(int j=0;j<4;j++){
//         nums[i][j] = (int)(Math.random()*100);
//     }
//     }

//     for(int i=0;i<3;i++){
//         for(int j=0;j<4;j++){
//         System.out.print(nums[i][j] + " ");
//     }
//     System.out.println();
//     }

//     for(int n[]:nums){
//         for(int m:n){
//             System.out.println( m + " ");
//         }
//         System.out.println();  v 
//     }

//     }

// }

// class Student {
//     int roleno;
//     String name;
//     int marks;

// }

// public class Demo {
//     public static void main(String a[]){
//         // Student  s1 = new Student();
//         // s1.name="Shehbaz";
//         // s1.marks=88;
//         // s1.roleno=104;

//         // Student  s2 = new Student();
//         // s2.name="Saba";
//         // s2.marks=88;
//         // s2.roleno=104;

//         // Student  s3 = new Student();
//         // s3.name="Salman";
//         // s3.marks=88;
//         // s3.roleno=104;

//         // Student students[] = new Student[3]; 
//         // students[0]=s1;
//         // students[1]=s2;
//         // students[2]=s3;
//         // System.out.println("Name " + "Marks " + " ROllno " );
//         // for (int i = 0; i < students.length; i++) {
//         //     System.out.println(students[i].name + " " + students[i].marks+ " "+students[i].roleno);
//         // }

//         // for(Student stud: students){
//         //     System.out.println(stud.name + " " + stud.marks+ " "+ stud.roleno);       
//         // }

//         // Imutable string

//         // String name = new String("shehbaz");
//         // System.out.println(name);
//         // System.out.println(name.hashCode());
//         // System.out.println(name.charAt(2));
//         // System.out.println(name.concat(" sonu"));
//         // System.out.println(name+" ".repeat(3));

//         // StringBuffer str = new StringBuffer("hello");
//         // str.append(" shehbaz");
//         // str.deleteCharAt(2);
//         // str.ensureCapacity(100);
//         // String strg = str.toString();

//         // // System.out.println(str.capacity()); 
//         // System.out.println(str);
//         // System.out.println(strg);
//     }    
// }

// class Student {
//     private int age;
//     private String name;

//     // public Student(){
//     // System.out.println("In constructor");
//     // }

//     // public Student(int a, String n){
//     // age=a;
//     // name=n;
//     // // System.out.println("In constructor");
//     // }

//     public Student() {
//     }

//     public Student(String name) {
//         this.age = 11;
//         this.name = name;
//     }
//     public Student(int age, String name) {
//         this.age = age;
//         this.name = name;
//     }

//     public int getAge() {
//         return age;
//     }

//     public void setAge(int age, Student obj) {
//         obj.age = age;
//     }

//     public void setAge(int age) {
//         this.age = age;
//     }

//     public String getName() {
//         return name;
//     }

//     public void setName(String name) {
//         this.name = name;
//     }

// }

// public class Demo {
//     public static void main(String a[]) {
//         Student obj = new Student();
//         Student obj1 = new Student(18, "sonu");
//         // obj.age=33;
//         // obj.setAge(23, obj);
//         // obj.setName("shehbaz_yami");
//         // obj.name="shehbaz";

//         System.out.println(obj.getName() + " " + obj.getAge());
//         System.out.println(obj1.getAge() + " " + obj1.getName());
//     }

// }

// //static
// class Mobile {
//     int price;
//     String brand;
//     static String name;
//     static{
//         name="Phone";
//     }
//    public Mobile(){
//         brand="";
//         price=200;

//     }
//     public void show(){
//         System.out.println(brand+ " "+name+" "+price);
//     }
//     public static void show1(Mobile obj){
//         System.out.println(obj.brand+ " " + name + " "+ obj.price);
//     }
// }

// public class Demo {
//     public static void main(String a[]) throws classNotFoundException {
//         // Mobile obj1 = new Mobile();
//         // obj1.brand="Yamaha";
//         // obj1.price = 1100;
//         // Mobile.name = "R15 bike";          
//         // // obj1.show();
//         // Mobile.show1(obj1);

//         Class.forName(className:"Mobile");
//     }

// }

//static

// public class Demo {
//     public static void main(String a[]) {
//     AdvClac obj = new AdvClac();
//       int r1 = obj.add(2, 5);   
//       int r2 = obj.sub(2, 5);   
//       int r4 = obj.multi(2, 5);   
//       int r3 = obj.div(2, 5);   

//       System.out.println("hello");
//         System.out.println(r1 + " " + r2 + " "+r3 + " " + r4 );
//     }

// }


// // super keyword class explain
// class  A {
//   public A() {
//     System.out.println("A here");
//   }
//   public A(int n) {
//     System.out.println("int A here");
//   }
// }
// class B extends A {
//   public B(){
//     System.out.println("B here");
//   }

//   public B(int n){
//     this();
//     System.out.println("int B here ");
//   }
//   // public B(int n){
//   //   super(n);
//   //   System.out.println("int B here ");
//   // }
  
// }
// public class Demo {
//   public static void main(String a[]) {
//     // B obj = new B();
//     B obj = new B(22);  
//   }

// }






// // Method overiding. class explain
// class  A {
//   public void show() {
//     System.out.println(" A Show");
//   }
// }
// class B extends A {
//   public void show() { // this show is overriding 
//     System.out.println(" B Show");      
//   }
// }
// public class Demo {
//   public static void main(String a[]) {
//     A obj = new A();
//     obj.show();
//     // B obj = new B(22);  

//     obj = new B();
//     obj.show();

//     // which method is running in which class - identify in run time - Called (runtime polymorfism.)
//     // this method called dynamic metod dispatch

//   }
// }









// import java.util.ArrayList;

// import tool.*;
// // import tool.Clac;

// public class Demo {
//   public static void main(String a[]) {
//     Clac obj = new Clac();
//     System.out.println("dsfdsfdsf");
//   }

// }



// // stop inheritance of class 
// class Calc {
//     // stop mehod overriding
//   public final void show(){
//     System.out.println("by Navin");
//   } 
// }
// // // stop inheritance of class 
// // final class Calc {
// //     // stop mehod overriding
// //   public final void show(){
// //     System.out.println("by Navin");
// //   } 
// // }

// // class AdvCalc extends Calc { // The type AdvCalc cannot subclass the final class Calc 
// //   // stop inheritance of class
// //   public void show(){
// //     System.out.println("by Navin");
// //   } 
// // }

// class AdvCalc extends Calc { 
//   // stop inheritance of class
//   public void show(){
//     System.out.println("by Navin");
//   } 
// }

// public class Demo {
//   public static void main(String a[]) {
//     // final double pi = 3.14;
//     // pi=33;
//     AdvCalc obj = new AdvCalc();
//     obj.show();

//   }

// }



// // Object Class - 
// class Laptop{
//   String model;
//   int price;

//   public void show(){
//     System.out.println("hello");
//   }

//   // public String toString(){
//   //   System.out.println("hello tostring");
//   //   return model + " " + price ;
//   // }

//   public int hashCode() {
//     final int prime = 31;
//     int result = 1;
//     result = prime * result + ((model == null) ? 0 : model.hashCode());
//     result = prime * result + price;
//     return result;
//   }

  
//   public String toString() {
//     return "Laptop [model=" + model + ", price=" + price + "]";
//   }


//   public boolean equals(Object obj) {
//     if (this == obj)
//       return true;
//     if (obj == null)
//       return false;
//     if (getClass() != obj.getClass())
//       return false;
//     Laptop other = (Laptop) obj;
//     if (model == null) {
//       if (other.model != null)
//         return false;
//     } else if (!model.equals(other.model))
//       return false;
//     if (price != other.price)
//       return false;
//     return true;
//   }

//   // public boolean equals(Laptop that){
//   //   return this.model.equals(that.model) && this.price == that.price;
//   // }

  
// } 



// public class Demo {
//   public static void main(String a[]) {
//     Laptop obj = new Laptop();
//     obj.price = 23;
//     obj.model = "Yamha";

//     Laptop obj1 = new Laptop();
//     obj1.price = 23;
//     obj1.model = "Yamha!!";
//     // obj.show();
//     System.out.println(obj.equals(obj1));
//     System.out.println(obj1.toString());

//   }
// }




// // Type Casting.
// class A {
//   public void show1(){
//     System.out.println("show1");
//   }
// } 
// class B extends A {
//   public void show2(){
//     System.out.println("show1");
//   }
// }

// public class Demo {
//   public static void main(String a[]) {
//     // double d = 4.80;
//     // int i = (int) d;
//     // System.out.println(i);

//     //A obj = (A) new B();  // upcasting.
//     A obj = new B();  // upcasting.
//     obj.show1();

//     B obj1 = (B) obj;  // downcasting
//     obj1.show2();
    
//   }
// }





// public class Demo {
//   public static void main(String a[]) {
//     // int num = 4;
//     // Integer num1  = new Integer(num);  // boxing - taking premitive value and storing that in a object.
//     // Integer num1  = num  // Autoboxing - taking premitive value convert to object is call Autoboxing.
//     // Integer num1  = new Integer(22);
//     // System.out.println(num1);
//     // System.out.println(num);

//     int num = 4;
//     Integer num1 = num;            // Auotboxing taking premitive value shore in object.
//     int num2 = num1.intValue();    // Unboxing - take up the value from the object.
//     System.out.println(num2);     

//     String str = "13";
//     int num12 = Integer.parseInt(str);
//     System.out.println(num12*3);
//   }
// }



// abstarct class

// abstract class Car {
//   public abstract void drive();
//   public abstract void fly();
//   public void playMusic(){
//     System.out.println("play music");
//   }
// }

// // note need to have all abstrat method in WagonR 
// abstract class WagonR extends Car  {
//   public void drive(){
//     System.out.println("Driving");
//   }
// }

// class updatedWegnoR extends WagonR {           // concrete class 
//   public void fly() {
//     throw new UnsupportedOperationException("Unimplemented method 'fly'");
//   }  
// }

// public class Demo {
//   public static void main(String a[]) {
//     Car obj = new updatedWegnoR();
//     obj.drive();
//     obj.fly();
//     obj.playMusic();
//   }
// }








// // inner Class. 
// class A {
//     public void show(){
//         System.out.println("A hello");
//     }
// }

// public class Demo {
//   public static void main(String a[]) {

//     A obj = new A(){
//         // anonimus class 
//         public void show(){
//             System.out.println("new Hello");  
//         }
//     };
//     obj.show();
//   }
// }







// inner Class , abstarct. 
// abstract class A {
//     abstract void show();
// }

// public class Demo {
//   public static void main(String a[]) {

//     A obj = new A(){
//         // anonimus class 
//         public void show(){
//             System.out.println("new Hello");  
//         }
//     };
//     obj.show();
//   }
// }






// // interface 
// interface A {
//     // final and static variable
//     int age = 44;
//     String area = "Mumbai";
//     void show();
//     void config();
// }
// interface X{
//     void run();
// }
// interface Y extends X{

// }

// class B implements A,Y{
//     public void show(){
//         System.out.println("Helo");
//     }
//     public void config(){
//         System.out.println("config");
//     }
//     public void run(){
//         System.out.println("hello");
//     }
// }

// public class Demo {
//   public static void main(String a[]) {
//       A obj = new B();
//       obj.show();
//       obj.config();

//       X obj1 = new B();
//       obj1.run();

//       System.out.println(A.area);
   
//   }
// }









// // interface 
// interface Computer{
//     void Code();
// }
// class Desktop implements Computer {
//     public void Code(){
//         System.out.println("code compile run Desktop");
//     }

// }
// class Laptop implements Computer {
//     public void Code(){
//         System.out.println("code compile Laptop");
//     }
// }
// class developer{
//     public void DeveApp(Computer div){
//     div.Code();
//     }

// }

// public class Demo {
//   public static void main(String a[]) {
//     Computer lap = new Laptop();
//     Computer desk = new Desktop();

//     developer shehbaaz = new developer();
//     shehbaaz.DeveApp(desk);
//   }
// }



// // Enums
// enum Status{
//     Hold,Pending,Inprogress,Completed
// };

// public class Demo {
//   public static void main(String a[]) {
// //    Status ss =  Status.Hold;
// //    System.out.println(ss.toString());

//     // Status[] ss =  Status.values();
//     // for(Status sst : ss){
//     //     System.out.println(sst +" " + sst.ordinal());
//     // }


//     Status s = Status.Pending;
//     if(s == Status.Completed){
//         System.out.println("Complted task well done");
//     }
//   }
// }







// // Enums
// enum Laptop{
//   Mackbook(2000),ThinkPad(1000),XSP,AsusTUF(2000);

//   private int price;
    
//   private Laptop() {
//     price = 500;
//   }
//   private Laptop(int price) {
//     this.price = price;
//     System.out.println("IN laptop" + this.name());
//   }
//   public int getPrice() {
//     return price;
//   }
//   public void setPrice(int price) {
//     this.price = price;
//   }

// };

// public class Demo {
//   public static void main(String a[]) {
//    Laptop lap = Laptop.Mackbook;
//    lap.setPrice(50000);
//   //  System.out.println(" laptop "+lap +" Price " + lap.getPrice());

//   for(Laptop lap : Laptop.values()){
//     System.out.println("Laptop : "+ lap +"   Price : " + lap.getPrice());
//   }

//   }
// }












// anotation
// class A{
//   public void show(){
//     System.out.println("In A class");
//   }
// };
// class B extends A{
//   @Override
//   public void show(){
//     System.out.println("In A class");
//   }
// };
// public class Demo {
//   public static void main(String a[]) {

//   }
// }




// interface A{
//   void show();
// };
// class B implements A{
//   public void show(){
//     System.out.println("In B class");
//   }
// };
// public class Demo {
//   public static void main(String a[]) {
//     A obj = new B();

//     obj.show();
//   }
// }



// // Lambda Expression. 

// @FunctionalInterface
// interface A {
//   void show();
//   // void show1();
// }

// public class Demo {
//   public static void main(String[] args) {
//     A obj = ()->System.out.println("In show of A");
//     obj.show();
//   }
// }




// class ShehbazExcepton extends Exception{
//   public ShehbazExcepton(String string){
//     super(string);
//   } 
// }

// public class Demo {
//   public static void main(String[] args) {
//     int i = 0;
//     int j=0;
//     try {
//       // j=14/i;
//       if(j==0){
//         throw new ShehbazExcepton("issue occure");
//       }
//     } catch (ArithmeticException e){
//       System.out.println("some went wrong Arthmatic" + e);
//     }
//     catch (ShehbazExcepton e) {
//       System.out.println(e.getMessage());
//     }
//     catch (Exception e) {
//       System.out.println("something went wrong Exception" + e);
//     }
//     System.out.println( "value of j : " + j);
//   }
// }



// class A {
//   public void Show() throws ClassNotFoundException {
//     System.out.println("hello");
//     Class.forName("Dem");
//     // try {
//       //   Class.forName("Dem");
//     // } catch (ClassNotFoundException e) {
//     //   System.out.println("Class Not Found Exception " + e.getMessage());
//     // }
//   }
// }

// public class Demo {
//   public static void main(String[] args) {
//     A obj = new A();

//     try {
//       obj.Show();
//     } catch (ClassNotFoundException e) {
//       e.printStackTrace();
//     }
//   }
// }

// // import java.io.BufferedReader; 
// import java.io.IOException;
// // import java.io.InputStreamReader;
// import java.util.Scanner;

// public class Demo{
//   public static void main(String[] a) throws IOException, ClassNotFoundException{
//     System.out.println("enter a number");

//   //   InputStreamReader in = new InputStreamReader(System.in);
//   //   BufferedReader bf = new BufferedReader(in);
//   // //  int num = System.in.read();
//   // //   System.out.println(num);
//   //   int num = Integer.parseInt(bf.readLine());
//   //   System.out.println(num);

//   //   bf.close();
//     // Class.forName("demo");  

//     Scanner sc = new Scanner(System.in);
//     long num = sc.nextLong();
//     System.out.println(num);

//   }
// }



// import java.io.BufferedReader;
// import java.io.IOException;
// // import java.io.InputStream;
// import java.io.InputStreamReader;

// class Demo{
//   public static void main(String[] args) throws IOException , NullPointerException {
//     int num = 0;
//     // BufferedReader bf = null;
//     // try {
//     //   bf = new BufferedReader(new InputStreamReader(System.in));  
//     //   System.out.print("Enter a number : ");
//     //   num = Integer.parseInt(bf.readLine());
//     //   System.out.println(num);
//     // } catch (Exception e) {
//     //   System.out.println(e.getMessage());
//     // } finally{
//     //  bf.close();  
//     // }
//     try(BufferedReader bf = new BufferedReader(new InputStreamReader(System.in)) ) {
//       System.out.print("Enter a number : ");
//       num = Integer.parseInt(bf.readLine());
//       System.out.println(num);
//     }
//   }   
// }