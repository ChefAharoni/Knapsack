/*
The famous knapsack problem.
You are packing for a vacation on the seaside, and you are going to carry
only one bag with capacity S (1 <= S <= 2000).
You also have N (1<= N <= 2000) items that you might
want to take with you to the seaside.

Unfortunately you can not fit all of them in the knapsack
so you will have to choose. For each item you are given its size and its value.

You want to maximize the total value of all the items you are going to bring.
What is this maximum total value?

Input
On the first line you are given S (Capacity) and N (# of Items).
N lines follow with two integers on each line describing one of your items.
The first number is the size of the item and
the next is the value of the item.

Output
You should output a single integer on one like -
the total maximum value from the best choice of items for your trip.

Example
Input:
4 5
1 8
2 4
3 0
2 5
2 3


Output:
13
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main
{
    static int[] values, weights;

    public static int knapsackSolver(int capacity) throws IOException
    {
        int n = values.length;
        int[][] F = new int[n][capacity + 1];

        for (int i = 1; i < n; i++)
        {
            for (int j = 1; j <= capacity; j++)
            {
                int lose_it = F[i - 1][j];
                if (j >= weights[i])
                    F[i][j] = Math.max(values[i] + F[i-1][j - weights[i]],
                            lose_it);
                else
                    F[i][j] = lose_it;
            }
        }

        return F[n - 1][capacity];
    }

    public static void main(String[] args) throws IOException
    {
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in));
        String[] parts = reader.readLine().split(" ");
        int capacity = Integer.parseInt(parts[0]),
            numItems = Integer.parseInt(parts[1]);

        values = new int[numItems + 1];
        weights = new int[numItems + 1];

        for (int i = 1; i <= numItems; i++)
        {
            parts = reader.readLine().split(" ");
            weights[i] = Integer.parseInt(parts[0]);
            values[i] = Integer.parseInt(parts[1]);
        }

        System.out.println(knapsackSolver(capacity));
    }
}
