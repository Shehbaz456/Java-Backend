
// class A extends Thread{
//     public void run(){
//         for (int i = 0; i < 100; i++) {
//             System.out.println("HI");
//             try {
//                 Thread.sleep(5);
//             } catch (InterruptedException e) {
//                 e.printStackTrace();
//             }
//         }
//     }
// }

// class B extends Thread{
//     public void run(){
//         for (int i = 0; i < 100; i++) {
//             System.out.println("Hello");
//              try {
//                 Thread.sleep(5);
//             } catch (InterruptedException e) {
//                 e.printStackTrace();
//             }
//         }
//     }
// }

// public class ThreadsRun {
//     public static void main(String[] args) {
//         A obj1 = new A();
//         B obj2 = new B();

//         // Set Priority -  
//         // System.out.println(obj1.getPriority());
//         // obj2.setPriority(Thread.MAX_PRIORITY);

//         obj1.start();
//         try {
//             Thread.sleep(2);
//         }  catch (InterruptedException e) {
//             e.printStackTrace();
//         }
//         obj2.start();
//     }    
// }

// class A implements Runnable{
//     public void run(){
//         for (int i = 0; i < 10; i++) {
//             System.out.println("HI");
//         }
//     }
// }

// class B implements Runnable{
//     public void run(){
//         for (int i = 0; i < 10; i++) {
//             System.out.println("Hello");
//         }
//     }
// }


// public class ThreadsRun {
//     public static void main(String[] args) {
//         // Lamda expression
//         Runnable obj1 = () -> {
//             for (int i = 0; i < 10; i++) {
//                 System.out.println("HI");
//             }
//         };

//         Runnable obj2 = new Runnable() {
//             public void run() {
//                 for (int i = 0; i < 10; i++) {
//                     System.out.println("Hello");
//                 }
//             }
//         };
//         // Runnable obj2 = new B();

//         Thread t1 = new Thread(obj1);
//         Thread t2 = new Thread(obj2);

//         t1.start();
//         t2.start();
//     }
// }








class Counter{
    int count;
    public synchronized void increment(){
        count++;
    }
}

public class ThreadsRun {
    public static void main(String[] args) throws InterruptedException {
        // Lamda expression
        Counter co = new Counter();

        Runnable obj1 = () -> {
            for (int i = 0; i < 1000; i++) {
               co.increment();
            }
        };

        Runnable obj2 = () -> {
            for (int i = 0; i < 1000; i++) {
               co.increment();
            }
        };
        // Runnable obj2 = new B();

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println(co.count);
    }
}
