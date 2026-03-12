package Søking;
import java.io.*;
import java.util.*;

public class SearchTest
{
    // Performance comparison of sequential, binary and interpolation
    // search, by counting average number of iterations

    long n_iter;  // Used for counting iterations

    // Sequential search
    boolean seqSearch(int A[], int x)
    {
        int n = A.length;
        n_iter = 0;

        for (int i = 0; i < n; i++, n_iter++)
            if (A[i] == x)
                return true;
        return false;
    }


    // Iterative binary search
    boolean binSearch(int A[], int x)
    {
        int n = A.length;
        int min = 0, max = n - 1, mid = 0;

        n_iter = 0;
        while (max >= min)
        {
            n_iter++;
            mid = (min + max) / 2;
            if (A[mid] == x)
                return true;
            if (x < A[mid])
                max = mid - 1;
            else
                min = mid + 1;
        }
        return false;
    }


    // Interpolation search
    boolean interSearch(int A[], int x)
    {
        int n = A.length;
        int min = 0, max = n - 1, mid = 0;
        double percent, step;

        n_iter = 0;
        while (max >= min)
        {
            n_iter++;
            if (x < A[min] || x > A[max])
                return false;
            percent = ((double) (x - A[min]))/((double) (A[max] - A[min]));
            step = (max - min) * percent;
            mid = min + (int) (step + 0.5);
            if (A[mid] == x)
                return true;
            if (x < A[mid])
                max = mid - 1;
            else
                min = mid + 1;
        }
        return false;
    }


    // Test program
    public static void main(String args[])
    {
        final int MAX_N   = 50000000; // Max. length of search array
        final int N_TESTS = 100;      // No. of tests for computing averages

        // Read n from command line - set to 1000
        int n = Integer.parseInt(args[0]);
        if (n < 1 || n > MAX_N)
        {
            System.out.println("Use  1 <= n <= " + MAX_N);
            System.exit(1);
        }

        // Creating test array with sorted random numbers
        int A[] = new int[n];
        Random r = new Random();
        for (int i = 0; i < n; i++)
            A[i] = r.nextInt(n);
        Arrays.sort(A);

        // Searching the array using random keys, several times with
        // each method. Computing average number of iterations.

        int x, test;
        long N_iter_seq = 0, N_iter_bin = 0, N_iter_int = 0;
        int N_not_found = 0;
        SearchTest sT = new SearchTest();

        for (test = 0; test < N_TESTS; test++)
        {
            x = r.nextInt(n);

            if (!sT.seqSearch(A, x))
                N_not_found++;
            N_iter_seq += sT.n_iter;

            sT.binSearch(A, x);
            N_iter_bin += sT.n_iter;

            sT.interSearch(A, x);
            N_iter_int += sT.n_iter;
        }

        System.out.println("\nSearching " + n + " numbers " + N_TESTS +
                " times (" + N_not_found + " failed)");
        System.out.println("Average number of iterations:\n");

        System.out.printf("Sequential   : %8d\n",   N_iter_seq/N_TESTS);
        System.out.printf("Binary       : %8d\n",   N_iter_bin/N_TESTS);
        System.out.printf("Interpolation: %8d\n\n", N_iter_int/N_TESTS);
    }
}

