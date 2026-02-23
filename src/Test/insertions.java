package Test;

public class insertions {
    public static void main(String[] args) {
        int[] arr={14,39,12,74,52};
        for (int i = 1; i <arr.length; i++)
        {
            for (int j = 0; j <=i; j++)
            {
                System.out.print(j+ " " + (j));
            }
            System.out.println();
        }
    }
}
