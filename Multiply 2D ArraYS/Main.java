
public class Main{
    public static void main(String[] args){

        int[][] mtrx1 = {{1, 2, 3}, {4, 5, 6}};
        int[][] mtrx2 = {{1, 2}, {3, 4}, {5, 6}};

        if (mtrx1[0].length != mtrx2.length) {
            System.out.println("Multiplication undefined");
        }
        else {
            int[][] result = multiply(mtrx1, mtrx2);
            System.out.println();

            for (int row = 0; row < result.length; row++) {
                for (int column = 0; column < result[0].length; column++) {
                    System.out.print(result[row][column] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public static int[][] multiply(int[][] mt1, int[][] mt2){
        int[][] answer = new int[mt1.length][mt2[0].length];
        for (int row = 0; row < mt1.length; row++) {
            for (int column = 0; column < mt2[0].length; column++) {
                for (int i = 0; i < mt2.length; i++) {
                    answer[row][column] += mt1[row][i] * mt2[i][column];
                }
            }
        }
        return answer;
    }
}