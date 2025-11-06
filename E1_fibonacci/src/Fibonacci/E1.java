package Fibonacci;

import java.util.Scanner;

public class E1 {
    public static void main(String[] args) {
        System.out.println("Sigue los pasos solicitados para ejecutar de manera correcta el programa.");
        System.out.println("Código realizado por Gaona Alcantar Diego Angel\n");

        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el número de términos: ");
        int n = sc.nextInt();
        sc.nextLine(); // <-- consume el '\n' que queda después de nextInt()

        System.out.println("Serie de Fibonacci:");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }

        // Pausa al final para que el programa no se cierre inmediatamente
        System.out.println("\n\nPresiona Enter para salir...");
        sc.nextLine(); // ahora sí espera que el usuario presione Enter

        sc.close();
        System.out.println("Continuando con el programa...");
    }

    public static int fibonacci(int n) {
        if (n <= 1)
            return n;
        else
            return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
