#include <stdio.h>
#include <mpi.h>

int main(int argc, char *argv[])
{
    int rank, size;

    int arr[8] = {10,20,30,40,50,60,70,80};

    int local_sum = 0;
    int total_sum = 0;

    // Initialize MPI Environment
    MPI_Init(&argc, &argv);

    // Get process ID
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);

    // Get total number of processes
    MPI_Comm_size(MPI_COMM_WORLD, &size);

    // Divide work among processes
    int start = rank * 2;
    int end = start + 2;

    // Calculate local sum
    for(int i = start; i < end; i++)
    {
        local_sum += arr[i];
    }

    // Print local sum
    printf("Process %d calculated local sum = %d\n",
           rank,
           local_sum);

    // Combine all local sums
    MPI_Reduce(
        &local_sum,
        &total_sum,
        1,
        MPI_INT,
        MPI_SUM,
        0,
        MPI_COMM_WORLD
    );

    // Root process prints final result
    if(rank == 0)
    {
        printf("\nTotal Sum = %d\n", total_sum);
    }

    // End MPI Environment
    MPI_Finalize();

    return 0;
} 