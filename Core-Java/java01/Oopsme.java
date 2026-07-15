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

// class BankService {

//     public BankAccount createAccount(int number, String name, int balance) {
//     BankAccount account = new BankAccount(number, name, balance);
//     return account;
//     }

//     public String printAccount(BankAccount account){
//         return account.toString();
//     }

//     BankAccount findRichAccount(BankAccount a,BankAccount b){
//         if(a.balance >= b.balance ){   
//             return a;
//         }
//         return b;
//     }
// }

// class BankAccount {
//     int accountNumber;
//     int balance;
//     String holderName;

//     public BankAccount(){
//         System.out.println("here in default");
//     }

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

//     public void resetBalance(){
//         this.balance = 0;
//     }

//     public void checkBalance() {
//         System.out.println(this.balance);
//     }

//     @Override
//     public String toString() {
//         return "BankAccount [accountNumber=" + accountNumber + ", balance=" + balance + ", holderName=" + holderName
//                 + "]";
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
//         BankService service = new BankService();
//         BankService obj1 = new BankService();
//         BankService obj2 = new BankService();
//         BankService obj3 = new BankService();

//         BankAccount obj4 = new BankAccount();
//         System.out.println("obj4 : "+obj4);

//         BankAccount  someAccount = obj1.createAccount(11100001, "Shehbaz Ultimo", 9000);
//         obj2.createAccount(11100002, "moto", 9000);
//         obj3.createAccount(11100003, "salu", 9000);

//         someAccount.deposit(90900);
//         System.out.println("Obj1 Account : "+ someAccount);

//         BankAccount[] std = new BankAccount[5];

//         BankAccount acc1 = new BankAccount(101, "Shehbaz khan", 1000);

//         std[0] = new BankAccount(100001, "Shehbaz", 10000);
//         std[1] = new BankAccount(100002, "Sonu", 10000);
//         std[2] = new BankAccount(100003, "Salman", 10000);
//         std[3] = new BankAccount(100004, "Amit", 10000);
//         // std[4] = new BankAccount(100005, "Amit", 10000);
//         // std[0].transfar(500, std[3]);
//         // std[0].printAccount(std[0]);
//         // System.out.println(std.getClass().getName());

//         // std[2].resetBalance();

//         // BankAccount rich = service.findRichAccount(std[0],std[1]);
//         // System.out.println("rich : "+rich);

//         // BankAccount acc2 = acc1;
//         // System.out.println(acc1);
//         // System.out.println(acc2);

//         // acc2.deposit(500);
//         // System.out.println(acc1);
//         // acc2=null;
//         // service.printAccount(acc1);

//         for (BankAccount account : std) {
//             if (account != null) {
//                 System.out.println(account);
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

// class Employee{
//     int id;
//     String name;
//     double  salary;
//     public Employee() {
//     // constructor Chaining 
//     this(0, "Unknown", 0);
//     System.out.println("Default pass Conn 1");
//     }
//     public Employee(int id, String name) {
//         this(id, name,10000);
//         System.out.println("id name Con 2");

//         // this.id = id;
//         // this.name = name;
//         // this.salary = 10000;
//     }
//     public Employee(int id, double salary) {
//         this(id, "Unknown", 0);

//         System.out.println("id name Con 2");

//         // this.id = id;
//         // this.salary = salary;
//     }

//     public Employee(int id, String name,double  salary) {
//         this.id = id;
//         this.name = name;
//         this.salary = salary;
//     }

//     public Employee(Employee other){
//         this.id = other.id;
//         this.name = other.name;
//         this.salary = other.salary;
//     }

//     public String display(){
//         return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
//     }

//     @Override
//     public String toString() {
//         return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
//     }
// }

// public class Oopsme {
//     public static void main(String[] args) {
//         Employee[] emps = new Employee[5];
//         emps[0] = new Employee();
//         emps[1] = new Employee(100001, "shehbaz", 10000);
//         emps[4] = new Employee(emps[1]);
//         // emps[2] = new Employee(100004, "Sonu", 10000);
//         // emps[3] = new Employee(100003,  10000);
//         // emps[4] = new Employee(100002, "shehbaz");

//         System.out.println("emp2 : "+emps[4].display());

//         for (Employee employee : emps) {
//             System.out.println(employee);
//         }

//     }
// } 

// // Student name Address

// class Address{
//     String city;
//     Address(String city){
//         this.city = city;
//     }
//     @Override
//     public String toString() {
//         return "Address [city=" + city + "]";
//     }

// }

// class Student{
//     String name;
//     Address address;
//     Student(String name, Address address){
//         this.name = name;
//         this.address = address;
//     }
//     @Override
//     public String toString() {
//         return "Student [name=" + name + ", address=" + address + "]";
//     }

// }

// public class Oopsme {
//     public static void main(String[] args) {
//         Address a = new Address("Delhi");
//         System.out.println(a);
//         Student s = new Student("Shehbaz", a);
//         System.out.println(s);
//     }   
// }

// import java.util.Arrays;

// class Engine {
//    int horsePower;
//    String fuelType;

//    public Engine(int horsePower, String fuelType) {
//       this.horsePower = horsePower;
//       this.fuelType = fuelType;
//    }

//    @Override
//    public String toString() {
//       return "Engine [horsePower=" + horsePower + ", fuelType=" + fuelType + "]";
//    }

// }

// class Owner {
//    int ownerId;
//    String ownerName;

//    public Owner(int ownerId, String ownerName) {
//       this.ownerId = ownerId;
//       this.ownerName = ownerName;
//    }

//    @Override
//    public String toString() {
//       return "[ID=" + ownerId + ", Name=" + ownerName + "]";
//    }
// }

// class Vehicle {
//    int vehicleId;
//    String brand;
//    int pricePerDay;
//    Engine engine;
//    Owner owner;

//    // Default constructor
//    public Vehicle() {
//       System.out.println("Default constructor");
//    }

//    // Parameterized constructor
//    public Vehicle(int vehicleId, String brand, int pricePerDay) {
//       this(vehicleId,brand,pricePerDay,null, null);
//    }

//    public Vehicle(int vehicleId, String brand, int pricePerDay, Engine engine, Owner owner) {
//       this.vehicleId = vehicleId;
//       this.brand = brand;
//       this.pricePerDay = pricePerDay;
//       this.engine = engine;
//       this.owner = owner;
//    }

//    public Vehicle(Vehicle other) {
//       this.vehicleId = other.vehicleId;
//       this.brand = other.brand;
//       this.pricePerDay = other.pricePerDay;
//       this.engine = new Engine( other.engine.horsePower, other.engine.fuelType );
//       this.owner = new Owner( other.owner.ownerId, other.owner.ownerName );
//    }

//    public int calculateRental(int days) {
//       return pricePerDay * days;
//    }

//    public String display() {
//       return "Vehicle [vehicleId=" + vehicleId + ", brand=" + brand + ", pricePerDay=" + pricePerDay + ", engine="
//             + engine
//             + ", owner=" + owner + "]";
//    }

//    @Override
//    public String toString() {
//       return "Vehicle [vehicleId=" + vehicleId + ", brand=" + brand + ", pricePerDay=" + pricePerDay + ", engine="
//             + engine
//             + ", owner=" + owner + "]";
//    }

// }

// class Car extends Vehicle {
//    int numberOfDoors;
//    boolean automatic;

//    public Car(int numberOfDoors, boolean automatic) {
//       this.numberOfDoors = numberOfDoors;
//       this.automatic = automatic;
//    }

//    public Car(int vehicleId, String brand, int pricePerDay, Engine engine, Owner owner, int numberOfDoors,
//          boolean automatic) {
//       super(vehicleId, brand, pricePerDay, engine, owner); // Calls Vehicle constructor
//       this.numberOfDoors = numberOfDoors;
//       this.automatic = automatic;
//    }

//    public Car(Vehicle other, int numberOfDoors, boolean automatic) {
//       super(other);
//       this.numberOfDoors = numberOfDoors;
//       this.automatic = automatic;
//    }

//    @Override
//    public String toString() {
//       return "Car [ID=" + vehicleId + ", Brand=" + brand + ", Price/Day=" + pricePerDay + ", Doors=" + numberOfDoors
//             + ", Auto=" + automatic + ", Engine=" + engine + ", Owner=" + owner + "]";
//    }
// }

// class SportsCar extends Car {
//    int topSpeed;

//    // super
//    public SportsCar(int vehicleId, String brand, int pricePerDay, Engine engine, Owner owner, int numberOfDoors,
//          boolean automatic, int topSpeed) {
//       super(vehicleId, brand, pricePerDay, engine, owner, numberOfDoors, automatic);
//       this.topSpeed = topSpeed;
//    }

//    // public SportsCar(int topSpeed) {
//    // this.topSpeed = topSpeed;
//    // }

//    @Override
//    public String toString() {
//       return "SportsCar [ID=" + vehicleId + ", Brand=" + brand + ", Price/Day=" + pricePerDay + ", TopSpeed=" + topSpeed
//             + "km/h, Engine=" + engine + ", Owner=" + owner + "]";
//    }
// }

// class VehicleService {
//    private Vehicle[] store;
//    private int currentCount = 0;

//    public VehicleService(Vehicle[] store) {
//       this.store = store;
//    }

//    public String addVehicle(Vehicle vehicle) {
//       if (currentCount >= store.length) {
//          return "Error: Storage capacity full!";
//       }
//       store[currentCount] = vehicle;
//       currentCount++;
//       return "Success: Added " + vehicle.getClass().getSimpleName() + " (" + vehicle.brand + ")";
//    }

//    @Override
//    public String toString() {
//       return "VehicleService [store=" + Arrays.toString(store) + ", currentCount=" + currentCount + "]";
//    }

//    public void printVehicles() {
//       System.out.println("VehicleService [store=" + Arrays.toString(store) + ", currentCount=" + currentCount + "]");
//    }

//    public Vehicle findMostExpensive() {
//       int mostExpensive = 0;
//       Vehicle obj1 = null;
//       for (Vehicle prtstore : store) {
//          if (prtstore != null) {
//             if (prtstore.pricePerDay > mostExpensive) {
//                mostExpensive = prtstore.pricePerDay;
//                obj1 = prtstore;
//             }
//          }
//       }
//       System.out.println("Most Expensive Car : " + obj1);
//       return obj1;
//    }

//    public Vehicle findCheapest() {
//       int minExpensive = Integer.MAX_VALUE;
//       Vehicle obj1 = null;
//       for (Vehicle prtstore : store) {
//          if (prtstore != null) {
//             if (prtstore.pricePerDay < minExpensive) {
//                minExpensive = prtstore.pricePerDay;
//                obj1 = prtstore;
//             }
//          }
//       }
//       System.out.println("Most Cheapest Car : " + obj1);
//       // Null-safe print statement in case the array was completely empty
//       if (obj1 != null) {
//          System.out.println("Cheapest Vehicle: " + obj1);
//       } else {
//          System.out.println("No vehicles found in storage.");
//       }
//       return obj1;
//    }

//    public int averageRentalPrice() {
//       if (currentCount == 0)
//          return 0;
//       int totalPrice = 0;
//       for (Vehicle prtstore : store) {
//          if (prtstore != null) {
//             totalPrice += prtstore.pricePerDay;
//          }
//       }
//       return totalPrice / currentCount;
//    }

//    @SuppressWarnings("null")
//    public Vehicle[] searchByBrand(String Brand) {
//       Vehicle[] brandList = new Vehicle[store.length];
//       int i = 0;
//       for (Vehicle prtstore : store) {
//          if (prtstore != null) {
//             if (prtstore.brand.equalsIgnoreCase(Brand)) {
//                brandList[i] = prtstore;
//                i++;
//             }
//          }
//       }
//       return brandList;
//    }

//    public Vehicle[] searchByOwner(String ownerName) {
//       Vehicle[] ownerMatches = new Vehicle[store.length];
//       int i = 0;
//       for (Vehicle prtstore : store) {
//          // Look inside the embedded Owner object safely
//          if (prtstore != null && prtstore.owner != null) {
//             if (prtstore.owner.ownerName.equalsIgnoreCase(ownerName)) {
//                ownerMatches[i] = prtstore;
//                i++;
//             }
//          }
//       }
//       return ownerMatches;
//    }

//     public int countAutomaticCars() {
//    int count = 0;
//    for (Vehicle prtstore : store) {
//       // 1. Check if the object is actually a Car (or a SportsCar subclass)
//       if (prtstore instanceof Car) {
//          // 2. Explicitly cast the generic Vehicle pointer down to a Car object
//          Car myCar = (Car) prtstore;
//          if (myCar.automatic) {
//             count++;
//          }
//       }
//    }
//    return count;
// }
// }

// class Oopsme {
//    public static void main(String[] args) {
//       Vehicle[] vehicles = new Vehicle[10];
//       VehicleService service = new VehicleService(vehicles);

//       // vehicles[0] = new Vehicle(1122,"BMW",50000, horsePower, engine, Owner owner);
//       System.out.println(
//             service.addVehicle(new Vehicle(101, "BMW", 5000, new Engine(300, "Petrol"), new Owner(1, "Shehbaz"))));
//       System.out.println(
//             service.addVehicle(new Car(102, "Audi", 6000, new Engine(250, "Diesel"), new Owner(2, "Sonu"), 4, true)));
//       System.out.println(service.addVehicle(
//             new SportsCar(103, "Ferrari", 15000, new Engine(700, "Petrol"), new Owner(3, "Salman"), 2, false, 320)));
//       System.out.println(
//             service.addVehicle(new Vehicle(104, "BMW", 15000, new Engine(3000, "Petrol"), new Owner(1, "Amit Rao"))));
//       System.out.println(service
//             .addVehicle(new Vehicle(105, "BMW", 55000, new Engine(3000, "Petrol"), new Owner(1, "Shehbaz Khan"))));

//       Vehicle ss = service.findMostExpensive();
//       System.out.println(ss);
//       int avgCost = service.averageRentalPrice();
//       System.out.println(avgCost);

//       System.out.println("Search By Brand ");

//       Vehicle[] searchBrandList = service.searchByBrand("BMW");
//       // System.out.println(" OKK : " + searchBrandList);

//       for (Vehicle obj : searchBrandList) {
//          if (obj != null) {
//             System.out.println("Found match: " + obj);
//          }
//       }

//       System.out.println("\n--- Stored Vehicles Info ---");
//       for (Vehicle v : vehicles) {
//          if (v != null) {
//             System.out.println(v); // Polymorphism displays the correct customized string per child class
//          }
//       }
//    }
// }


interface Authentication{
    void login();
}

interface Attendance{
    void markAttendance();
}



abstract class Employee {
   int employeeId;
   String name;
   double basicSalary;

   public Employee(int employeeId, String name, double basicSalary) {
      this.employeeId = employeeId;
      this.name = name;
      this.basicSalary = basicSalary;
   }

   abstract double calculateBonus();
   abstract double calculateTax();

   public String display() {
      return "Employee [employeeId=" + employeeId + ", name=" + name + ", basicSalary=" + basicSalary + "]";
   }

   public double annualSalary() {
      return basicSalary * 12;
   }

   @Override
   public String toString() {
      return display();
   }
}

class Developer extends Employee implements Authentication,Attendance {
   String programmingLanguage;

   public Developer(int employeeId, String name, double basicSalary, String programmingLanguage) {
      super(employeeId, name, basicSalary);
      this.programmingLanguage = programmingLanguage;
   }

   @Override
   public double calculateBonus() {
      return basicSalary * 0.15;
   }

   public double calculateTax() {
      return annualSalary() * 0.10;
   }

   @Override
   public String display() {
      return super.display() + ", Language=" + programmingLanguage;
   }

   @Override
   public void markAttendance() {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'markAttendance'");
   }

   @Override
   public void login() {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'login'");
   }
}

class Tester extends Employee {
   String automationTool;

   public Tester(int employeeId, String name, double basicSalary, String automationTool) {
      super(employeeId, name, basicSalary);
      this.automationTool = automationTool;
   }

   @Override
   double calculateBonus() {
      return basicSalary * 0.10; // 10% Bonus
   }

   @Override
   double calculateTax() {
      return annualSalary() * 0.08; // 8% Tax
   }

   @Override
   public String display() {
      return super.display() + ", Tool=" + automationTool;
   }
}

class Manager extends Employee {
   int teamSize;

   public Manager(int employeeId, String name, double basicSalary, int teamSize) {
      super(employeeId, name, basicSalary);
      this.teamSize = teamSize;
   }

   @Override
   double calculateBonus() {
      return basicSalary * 0.25; // 25% Bonus
   }

   @Override
   double calculateTax() {
      return annualSalary() * 0.15; // 15% Tax
   }

   @Override
   public String display() {
      return super.display() + ", Team Size=" + teamSize;
   }
}

class EmployeeService {

   private Employee[] employees;
   private int currentCount = 0;

   public EmployeeService(int capacity) {
      this.employees = new Employee[capacity];
   }

   public String addEmployee(Employee e) {
      if (currentCount >= employees.length) {
         return "Error: Database is full!";
      }
      employees[currentCount] = e;
      currentCount++;
      return "Success: Added " + e.name;
   }

   public void printEmployees() {
      System.out.println("\n--- All Employees ---");
      for (Employee employee : employees) {
         if(employee!=null){
            System.out.println(employee.display());
         }
      }
   }

   public void highestSalary() {
      if (currentCount == 0)
         return;
      Employee highest = employees[0];
      for (int i = 1; i < currentCount; i++) {
         if (employees[i].basicSalary > highest.basicSalary) {
            highest = employees[i];
         }
      }
      System.out.println("\nHighest Salary: " + highest.name + " (" + highest.basicSalary + ")");
   }

   public void searchByName(String name) {
      System.out.println("\n--- Search Results for '" + name + "' ---");
      boolean found = false;
      for (int i = 0; i < currentCount; i++) {
         if (employees[i].name.equalsIgnoreCase(name)) {
            System.out.println(employees[i].display());
            found = true;
         }
      }
      if (!found)
         System.out.println("No employee found with name: " + name);
   }

   public void calculateTotalBonus() {
      double totalBonus = 0;
      for (int i = 0; i < currentCount; i++) {
         totalBonus += employees[i].calculateBonus(); // Polymorphism
      }
      System.out.println("\nTotal Bonus Paid: $" + totalBonus);
   }

   public void calculateTotalTax() {
      double totalTax = 0;
      for (int i = 0; i < currentCount; i++) {
         totalTax += employees[i].calculateTax();
      }
      System.out.println("Total Tax Collected: $" + totalTax);
   }

   public void countDevelopers() {
      int devCount = 0;
      for (int i = 0; i < currentCount; i++) {
         if (employees[i] instanceof Developer) { // Instanceof check
            devCount++;
            // Developer dev = (Developer) employees[i]; // Downcasting example
         }
      }
      System.out.println("\nTotal Developers: " + devCount);
   }

   public void countManagers() {
      int mgrCount = 0;
      for (int i = 0; i < currentCount; i++) {
         if (employees[i] instanceof Manager) {
            mgrCount++;
         }
      }
      System.out.println("Total Managers: " + mgrCount);
   }
}

/**
 * Oopsme
 */
public class Oopsme {
   public static void main(String[] args) {
       EmployeeService ser = new EmployeeService(10);

        // Instantiate concrete classes
        Developer dev1 = new Developer(101, "Shehbaz", 15000, "Java");
        Developer dev2 = new Developer(102, "Amit", 16000, "Python");
        Tester test1 = new Tester(201, "Sonu", 12000, "Selenium");
        Manager mgr1 = new Manager(301, "Minto", 50000, 13);

        // Add to service array
        ser.addEmployee(dev1);
        ser.addEmployee(dev2);
        ser.addEmployee(test1);
        ser.addEmployee(mgr1);

        // Run Operations
        ser.printEmployees();
        ser.highestSalary();
        ser.searchByName("Shehbaz");
        ser.calculateTotalBonus();
        ser.calculateTotalTax();
        ser.countDevelopers();
        ser.countManagers();
   }

}