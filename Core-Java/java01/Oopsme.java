// Student Management
// Create a Student class with:
// name rollNo marks
// Methods: // display()  isPass()
// Create 5 students and print who passed.

// class Student {
//     String name;
//     int rollNo;
//     int marks;
//     public Student(int rollNo,int marks,String name){
//     this.rollNo = rollNo;
//     this.marks = marks;
//     this.name = name;
//    }

//    public String display(){
//         return "Student [name=" + name + ", rollNo=" + rollNo + ", marks=" + marks + "]";
//     }

//    public boolean isPass(){
//     return this.marks > 35;
//    }
// }

// public class Oopsme{
//     public static void main(String[] args) {
//         Student[] std = new Student[5];

//         std[0] = new Student(13, 53, "shehbaz");
//         std[1] = new Student(17, 43, "Rahaman");
//         std[2] = new Student(16, 93, "Akib zaved");
//         std[3] = new Student(19, 83, "Sonu");
//         std[4] = new Student(23, 30, "Salman");

//         // std.isPass(33, 87, "shehbaz khan");
//         // std.isPass(13, 97, "Sonu");
//         // std.isPass(43, 77, "Akib");
//         // std.isPass(43, 86, "Salman");
//         // std.isPass(43, 99, "Rahaman");

//         for (Student student : std) {
//             if(student.isPass()){
//                 System.out.println(student.display());
//             }
//         }
//     }
// } 

// Question 2: Bank Account
// Fields: accountNumber holderName balance
// Methods: deposit() withdraw() checkBalance()

// Rules:
// Cannot withdraw more than balance.
// Cannot deposit negative money.

// class Bank {
//     public String createAccount() {

//     }

//     public void deleteAccount() {

//     }

//     public String findAccount() {

//     }

//     public String displayAccounts() {

//     }

//     public void transfar(BankAccount FromHolder,int amount, BankAccount ToHolder) {
//         System.out.println(this + " amount  : " + amount + "  ToHolder   : " + ToHolder);

//         if (amount <= 0) {
//             System.out.println("Error: Invalid Transfer amount.");
//             return;
//         }

//         if (FromHolder.balance < amount) {
//             System.out.println("Not able to transfer insufficient balance.");
//             return;
//         }

//         FromHolder.balance -= amount;
//         ToHolder.balance += amount;
//         System.out.println("Amount transfer succfully to this Account : " + ToHolder.holderName);
//     }

//     public String displayAccounts(BankAccount account) {
//         return "BankAccount [accountNumber=" + account.accountNumber + ", balance=" + account.balance + ", holderName="
//                 + account.holderName
//                 + "]";
//     }
    
    

//     @Override
//     public String toString(Bank account) {
//         return "BankAccount [accountNumber=" + account.accountNumber + ", balance=" + account.balance + ", holderName="
//                 + account.holderName
//                 + "]";
//     }

//         @Override
//         public String toString() {
//             return "Bank []";
//         }

// }

// class BankAccount {
//     int accountNumber;
//     int balance;
//     String holderName;

//     public BankAccount(int accountNumber, String holderName, int balance) {
//         this.accountNumber = accountNumber;
//         this.holderName = holderName;
//         this.balance = balance;
//     }

//     public void deposit(int amount) {
//         if (amount <= 0) {
//             System.out.println("Error: Cannot deposit negative money or zero.");
//         } else {
//             this.balance += amount;
//             System.out.println("Successfully deposited " + amount + " to " + holderName);
//         }
//     }

//     public void withdraw(int amount) {
//         if (balance >= amount) {
//             this.balance -= amount;
//         } else if (amount <= 0) {
//             System.out.println("Error: Invalid withdrawal amount.");
//         } else {
//             System.out.println("Error: Insufficient balance for " + holderName);
//         }
//     }

//     public void transfar(int amount, BankAccount ToHolder) {
//         System.out.println(this + " amount  : " + amount + "  ToHolder   : " + ToHolder);

//         if (amount <= 0) {
//             System.out.println("Error: Invalid Transfer amount.");
//             return;
//         }

//         if (this.balance < amount) {
//             System.out.println("Not able to transfer insufficient balance.");
//             return;
//         }

//         this.balance -= amount;
//         ToHolder.balance += amount;
//         System.out.println("Amount transfer succfully to this Account : " + ToHolder.holderName);
//     }

//     public void checkBalance() {
//         System.out.println(this.balance);
//     }




// }

// class Customer {
//     int id;
//     String name;
//     long phone;
//     String BankAccount;
// }

// public class Oopsme {
//     public static void main(String[] args) {
//         BankAccount[] std = new BankAccount[5];

//         std[0] = new BankAccount(100001, "Shehbaz", 10000);
//         std[1] = new BankAccount(100002, "Sonu", 10000);
//         std[2] = new BankAccount(100003, "Salman", 10000);
//         std[3] = new BankAccount(100004, "Amit", 10000);
//         // std[4] = new BankAccount(100005, "Amit", 10000);

//         // std[0].transfar(500, std[3]);
//         // std[0].printAccount(std[0]);

//         // System.out.println(std.getClass().getName());

//         for (BankAccount account : std) {
//             if (account != null) {
//                 System.out.println(account.printAccount(account));
//             }

//             // if (account != null) {
//             // System.out.println("accountNumber : " + account.accountNumber + " balance : "
//             // + account.balance
//             // + " holderName : " + account.holderName);
//             // } else {
//             // System.out.println("Empty Account");
//             // }
//         }
//     }
// }





// Question 2: Bank Account
// Fields: accountNumber holderName balance
// Methods: deposit() withdraw() checkBalance()

// Rules:
// Cannot withdraw more than balance.
// Cannot deposit negative money.

class BankService {

    public BankAccount createAccount(int number, String name, int balance) {
    BankAccount account = new BankAccount(number, name, balance);
    return account;
    }

    public String printAccount(BankAccount account){
        return account.toString();
    }

    BankAccount findRichAccount(BankAccount a,BankAccount b){
        if(a.balance >= b.balance ){   
            return a;
        }
        return b;
    }
}


class BankAccount {
    int accountNumber;
    int balance;
    String holderName;

    public BankAccount(int accountNumber, String holderName, int balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public void deposit(int amount) {
        if (amount <= 0) {
            System.out.println("Error: Cannot deposit negative money or zero.");
        } else {
            this.balance += amount;
            System.out.println("Successfully deposited " + amount + " to " + holderName);
        }
    }

    public void withdraw(int amount) {
        if (balance >= amount) {
            this.balance -= amount;
        } else if (amount <= 0) {
            System.out.println("Error: Invalid withdrawal amount.");
        } else {
            System.out.println("Error: Insufficient balance for " + holderName);
        }
    }

    public void transfar(int amount, BankAccount ToHolder) {
        System.out.println(this + " amount  : " + amount + "  ToHolder   : " + ToHolder);

        if (amount <= 0) {
            System.out.println("Error: Invalid Transfer amount.");
            return;
        }

        if (this.balance < amount) {
            System.out.println("Not able to transfer insufficient balance.");
            return;
        }

        this.balance -= amount;
        ToHolder.balance += amount;
        System.out.println("Amount transfer succfully to this Account : " + ToHolder.holderName);
    }

    public void resetBalance(){
        this.balance = 0;
    }



    public void checkBalance() {
        System.out.println(this.balance);
    }

    @Override
    public String toString() {
        return "BankAccount [accountNumber=" + accountNumber + ", balance=" + balance + ", holderName=" + holderName
                + "]";
    }
    

}

class Customer {
    int id;
    String name;
    long phone;
    String BankAccount;
}

public class Oopsme {
    public static void main(String[] args) {
        BankService service = new BankService();
        BankService obj1 = new BankService();
        BankService obj2 = new BankService();
        BankService obj3 = new BankService();
        BankAccount  someAccount = obj1.createAccount(11100001, "Shehbaz Ultimo", 9000);
        obj2.createAccount(11100002, "moto", 9000);
        obj3.createAccount(11100003, "salu", 9000);

        someAccount.deposit(90900);
        System.out.println("Obj1 Account : "+ someAccount);

        BankAccount[] std = new BankAccount[5];

        BankAccount acc1 = new BankAccount(101, "Shehbaz khan", 1000);

        std[0] = new BankAccount(100001, "Shehbaz", 10000);
        std[1] = new BankAccount(100002, "Sonu", 10000);
        std[2] = new BankAccount(100003, "Salman", 10000);
        std[3] = new BankAccount(100004, "Amit", 10000);
        // std[4] = new BankAccount(100005, "Amit", 10000);
        // std[0].transfar(500, std[3]);
        // std[0].printAccount(std[0]);
        // System.out.println(std.getClass().getName());
        
        // std[2].resetBalance();

        // BankAccount rich = service.findRichAccount(std[0],std[1]);
        // System.out.println("rich : "+rich);

        // BankAccount acc2 = acc1;
        // System.out.println(acc1);
        // System.out.println(acc2);
        
        // acc2.deposit(500);
        // System.out.println(acc1);
        // acc2=null;
        // service.printAccount(acc1);

        

        for (BankAccount account : std) {
            if (account != null) {
                System.out.println(account);
            }

            // if (account != null) {
            // System.out.println("accountNumber : " + account.accountNumber + " balance : "
            // + account.balance
            // + " holderName : " + account.holderName);
            // } else {
            // System.out.println("Empty Account");
            // }
        }
    }
}
