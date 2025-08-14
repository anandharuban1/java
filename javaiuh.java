#include <stdio.h>
#include <stdlib.h>

int main() {
    int r1, c1, r2, c2, i, j, k;

    // Input dimensions of matrices
    printf("Enter rows and columns for first matrix: ");
    scanf("%d %d", &r1, &c1);
    printf("Enter rows and columns for second matrix: ");
    scanf("%d %d", &r2, &c2);

    // Check if multiplication is possible
    if (c1 != r2) {
        printf("Matrix multiplication not possible.\n");
        return 0;
    }

    // Allocate memory for matrices
    int **mat1 = (int **)malloc(r1 * sizeof(int *));
    int **mat2 = (int **)malloc(r2 * sizeof(int *));
    int **result = (int **)malloc(r1 * sizeof(int *));
    for (i = 0; i < r1; i++) mat1[i] = (int *)malloc(c1 * sizeof(int));
    for (i = 0; i < r2; i++) mat2[i] = (int *)malloc(c2 * sizeof(int));
    for (i = 0; i < r1; i++) result[i] = (int *)malloc(c2 * sizeof(int));

    // Input elements of first matrix
    printf("Enter elements of first matrix:\n");
    for (i = 0; i < r1; i++)
        for (j = 0; j < c1; j++)
            scanf("%d", &mat1[i][j]);

    // Input elements of second matrix
    printf("Enter elements of second matrix:\n");
    for (i = 0; i < r2; i++)
        for (j = 0; j < c2; j++)
            scanf("%d", &mat2[i][j]);

    // Initialize result matrix to 0
    for (i = 0; i < r1; i++)
        for (j = 0; j < c2; j++)
            result[i][j] = 0;

    // Perform matrix multiplication
    for (i = 0; i < r1; i++)
        for (j = 0; j < c2; j++)
            for (k = 0; k < c1; k++)
                result[i][j] += mat1[i][k] * mat2[k][j];

    // Print result matrix
    printf("Resultant matrix:\n");
    for (i = 0; i < r1; i++) {
        for (j = 0; j < c2; j++)
            printf("%d ", result[i][j]);
        printf("\n");
    }

    // Free allocated memory
    for (i = 0; i < r1; i++) free(mat1[i]);
    for (i = 0; i < r2; i++) free(mat2[i]);
    for (i = 0; i < r1; i++) free(result[i]);
    free(mat1);
    free(mat2);
    free(result);

    return 0;
}



