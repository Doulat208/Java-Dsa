public class pattern {
    public static void main(String[] args) {
        pattern9(5);
    }

    static void pattern1(int n){
        for(int row = 1; row <= n; row++){
            for (int col =1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern2(int n){
        for(int row = 1; row<=n; row++){
            for (int col =1; col <= n-row+1; col++) {

                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern3(int n){
        for(int row = 1; row<=n; row++){
            for (int col =1; col <= row; col++) {
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }

    static void pattern4(int n){
        for(int row = 1; row<= 2*n-1; row++){
            int m = row;
            if(row > n) 
                m = 2*n-row;
            for (int col =1; col <= m; col++) {
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }

    static void pattern5(int n){
        for(int row = 1; row<= 2*n-1; row++){

            int m = row > n ? 2*n-row : row;
            int space = n-m;

            for (int col =1; col <= space; col++) {
                System.out.print(" ");
            }
            
            for (int col =1; col <= m; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern6(int n){
        for(int row = 1; row<= n; row++){

            for(int space = 0; space < n-row; space++){
                System.out.print("  ");
            }

            for (int col =row; col >= 1; col--) {
                System.out.print(col + " ");
            }
            
            for (int col = 2; col <= row; col++) {
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }

    static void pattern7(int n){
        for(int row = 1; row<= 2*n-1; row++){

            int m = row > n ? 2*n-row : row;
            int space = n-m;

            for (int col =1; col <= space; col++) {
                System.out.print("* ");
            }
            
            for (int col =1; col < m; col++) {
                System.out.print("    ");
            }

            for (int col =1; col <= space; col++) {
                System.out.print("* ");
            }
            
            System.out.println();
        }
    }

    static void pattern8(int n){
        for(int row = 1; row<= 2*n-1; row++){

            int m = row > n ? 2*n-row : row;
            int space = row > n ? row - n : n - row;

            for (int col = 1; col <= space; col++) {
                System.out.print("  ");
            }
            
            for (int col = m; col >= 1; col--) {
                System.out.print(col+" ");
            }
            for (int col = 2; col <= m; col++) {
                System.out.print(col+" ");
            }
            
            System.out.println();
        }
    }

    static void pattern9(int n){
        int org = n;
        n = 2*n;
        for(int row = 1; row < n; row++){
            for (int col = 1; col < n; col++) {
                int index = 1 + org - Math.min(Math.min(row, col), Math.min(n-col, n-row));
                System.out.print(index+" ");
            }
            System.out.println();
        }
    }

}
