/*

Zadanie3_7. Tablice 2D – transpozycja macierzy

Wczytaj wymiary n i m, a następnie macierz n×m liczb całkowitych. Wypisz macierz transponowaną m×n, np.

Wejście:

n=2 m=3

1 2 3

4 5 6



Wyjście:

1 4

2 5

3 6



*/

import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    System.out.print("Type x: ");
    Scanner scanner = new Scanner(System.in);
    int x = scanner.nextInt();
    System.out.print("Type y: ");
    int y = scanner.nextInt();

    int[][] tab = new int[x][y];
    System.out.println("Type numbers in a matrix: ");
    for (int i = 0; i < x; i++)
      for (int j = 0; j < y; j++)
        tab[i][j] = scanner.nextInt();

    System.out.println("Matrix: ");
    for (int i = 0; i < x; i++)
    {
      for (int j = 0; j < y; j++)
        System.out.print(tab[i][j] + " ");
      System.out.println();
    }

    System.out.println("Transposed matrix: ");
    for (int i = 0; i < y; i++)
    {
      for (int j = 0; j < x; j++)
        System.out.print(tab[j][i] + " ");
      System.out.println();
    }

  }

}