#include <stdio.h> // Standard Input Output functions
#include <mpi.h>   // MPI library functions

int main(int argc, char *argv[])
{
    // rank  -> unique ID of each process
    // size  -> total number of processes
    int rank, size;

    // Array to be processed in parallel
    int arr[8] = {10, 20, 30, 40, 50, 60, 70, 80};

    // local_sum -> partial sum calculated by each process
    // total_sum -> final combined result
    int local_sum = 0;
    int total_sum = 0;

    // ---------------------------------------------------
    // STEP 1: Initialize MPI Environment
    // ---------------------------------------------------
    // This starts MPI execution environment.
    // Must be called before using any MPI function.
    MPI_Init(&argc, &argv);

    // ---------------------------------------------------
    // STEP 2: Get Rank (Process ID)
    // ---------------------------------------------------
    // Each process gets unique rank:
    // Process IDs -> 0,1,2,3,...
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);

    // ---------------------------------------------------
    // STEP 3: Get Total Number of Processes
    // ---------------------------------------------------
    // Example:
    // If program runs with:
    // mpiexec -n 4
    // then size = 4
    MPI_Comm_size(MPI_COMM_WORLD, &size);

    // ---------------------------------------------------
    // STEP 4: Divide Work Among Processes
    // ---------------------------------------------------
    // Each process handles 2 elements
    //
    // Rank 0 -> arr[0], arr[1]
    // Rank 1 -> arr[2], arr[3]
    // Rank 2 -> arr[4], arr[5]
    // Rank 3 -> arr[6], arr[7]
    //
    // start -> starting index
    // end   -> ending index
    int start = rank * 2;
    int end = start + 2;

    // ---------------------------------------------------
    // STEP 5: Calculate Local Sum
    // ---------------------------------------------------
    // Each process calculates sum
    // of its assigned portion
    for (int i = start; i < end; i++)
    {
        local_sum += arr[i];
    }

    // ---------------------------------------------------
    // STEP 6: Print Local Sum
    // ---------------------------------------------------
    // Each process prints its own result
    printf("Process %d calculated local sum = %d\n",
           rank,
           local_sum);

    // ---------------------------------------------------
    // STEP 7: Combine All Local Sums
    // ---------------------------------------------------
    // MPI_Reduce collects values from all processes
    // and performs operation on them
    //
    // Parameters:
    //
    // &local_sum   -> value contributed by each process
    // &total_sum   -> final result stored at root process
    // 1            -> number of elements
    // MPI_INT      -> datatype
    // MPI_SUM      -> operation (addition)
    // 0            -> root process rank
    // MPI_COMM_WORLD -> all participating processes
    MPI_Reduce(
        &local_sum,
        &total_sum,
        1,
        MPI_INT,
        MPI_SUM,
        0,
        MPI_COMM_WORLD);

    // ---------------------------------------------------
    // STEP 8: Root Process Prints Final Result
    // ---------------------------------------------------
    // Only process with rank 0
    // receives and prints total sum
    if (rank == 0)
    {
        printf("\nTotal Sum = %d\n", total_sum);
    }

    // ---------------------------------------------------
    // STEP 9: Finalize MPI Environment
    // ---------------------------------------------------
    // Ends MPI execution environment
    MPI_Finalize();

    return 0;
}