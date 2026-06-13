import java.util.Scanner;

public class Recursividade {

    static int[] memo = new int[1000];

    public static int subirEscada(int n){
        if (n <= 2) return n;

        if (memo[n] != 0) return memo[n];

        memo[n] = subirEscada(n-1) + subirEscada(n-2);
        return memo[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0){
            System.out.println("Digite um numero positivo");
        } else if (n >= 1000) {
            System.out.println("Digite um numero menor que 1000");
        } else  {
            System.out.println(subirEscada(n));
        }

        sc.close();

    }

}
