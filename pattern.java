public class pattern {
    public static void main(String[] args) {
        //solid rectangle
        // int n = 4;
        // int m = 5;

        // //outer loop
        // for(int i = 1; i <= n; i++) {
        //     //inner loop
        //     for(int j = 1; j <= m; j++) {
        //         System.out.print(" * ");
        //     }
        //     System.out.println();
        // }



        // hollow rectangle
        // int n = 4;
        // int m = 5;

        // for(int i = 1; i <= 4; i++) {
        //     for(int j = 1; j <= m; j++) {

        //         if(i == 1 || j == 1 || i == n || j == m) {
        //             System.out.print(" * ");
        //         } else {
        //             System.out.print("   ");
        //         }
        //     }
        //     System.out.println();



        // // half pyramid
        // int n = 4;
        // for(int i = 1; i <= n; i++) {
        //     for(int j = 1; j <= i; j++) {
        //         System.out.print(" * ");
        //     }
        //     System.out.println();
        // }



        //inverted half pyramid
        // int n = 4;
        // for(int i = n; i >= 1; i--) {
        //     for(int j = 1; j <= i; j++) {
        //         System.out.print(" * ");
        //     }
        //     System.out.println();
        // }


        // inverted half pyramid rotated 180 degree
        int n = 4;
        for(int i = 1; i <= n; i++) {
            
            for(int j = 1; j <=n-i; j++) {
                System.out.print(" ");
            }
            for(int j = 1; j <= i; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
