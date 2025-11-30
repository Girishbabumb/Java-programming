public class array {
    public static void main(String[] args) {
        int[][] a = {{10, 20}, {30, 40}};
        int[][] b = {{50, 60}, {70, 80}};
        int[][] sum = new int[2][2];
        int[][] product = new int[2][2];

        for(int i = 0;i < 2;i++) {
            for(int j = 0;j < 2;j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("adiition of matrix");
        for(int i = 0;i < 2;i++) {
            for(int j = 0;j < 2;j++) {
                System.out.println(sum[i][j]);
            }
        }
        for(int i = 0;i < 2;i++) {
            for(int j = 0;j < 2;j++) {
                product[i][j]=0;
                product[i][j] = a[i][j] * b[i][j];
            }
        }
        System.out.println("multiplication of matrix");
        for(int i = 0;i < 2;i++) {
            for(int j = 0;j < 2;j++) {
                System.out.println(product[i][j]);
            }
        }
    }
}