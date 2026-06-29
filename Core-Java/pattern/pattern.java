
public class pattern {
    public static void main(String a[]) {

        // ******
        // ******
        // ******
    
        // int row =4;
        // int colum = 5;
        // for (int i = 0; i < row; i++) {
        //     for (int j = 0; j < colum; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        // *
        // **
        // ***

        // int row =6;
        // // int colum = 5;
        // for (int i = 1; i <= row; i++) {
        //     for (int j = 1; j <=i; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        // ***
        // **
        // *
        // int row =4;
        // // int colum = 5;
        // for (int i = 0; i < row; i++) {
        //     for (int j = row; j > i; j--) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        // int row =5;
        // int colum = 5;
        // int n=5;

        // for (int row = 1; row <= n; row++) {
          
        //     for (int col = 1; col <= n-row; col++) {
        //         System.out.print("_");
        //     }
        //     for (int col = 0; col < n; col++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }
        
        //  *
        // ***
        //*****
        // int n=5;

        // for (int row = 1; row <= n; row++) {
          
        //     for (int space = 1; space <= n-row; space++) {
        //         System.out.print(" ");
        //     }
        //     for (int i = 0; i < (2*row)-1; i++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }



        int n=5;

        for (int row = 1; row <= n; row++) {
          
            for (int space = 1; space <= row-1; space++) {
                System.out.print(" ");
            }
            // 2*n-row-row-1
            for (int i = 0; i < (2*n-2*row+1); i++) {
                System.out.print("*");
            }
            System.out.println();
        }
  }
}
