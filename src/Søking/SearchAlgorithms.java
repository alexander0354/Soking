package Søking;

public class SearchAlgorithms
{
    // Sequential, binary, and interpolation search of integer arrays

    boolean seqSearch(int A[], int x)
    {
        // Standard sequential search
        int n = A.length;
        for (int i = 0; i < n; i++)
            if (A[i] == x)
                return true;
        return false;
    }

    boolean binSearch(int A[], int x)
    {
        // Iterative binary search
        int n = A.length;
        int min = 0, max = n - 1, mid = 0;

        while (max >= min)
        {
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

    boolean interSearch(int A[], int x)
    {
        // Interpolation search
        int n = A.length;
        int min = 0, max = n - 1, mid = 0;
        double percent, step;

        while (max >= min)
        {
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
}

