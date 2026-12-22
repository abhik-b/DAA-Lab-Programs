def add_matrices(matrix_a, matrix_b):
    """Return the sum of two equally sized square matrices."""
    size = len(matrix_a)
    result = []
    for row in range(size):
        result_row = []
        for column in range(size):
            result_row.append(matrix_a[row][column] + matrix_b[row][column])
        result.append(result_row)
    return result


def subtract_matrices(matrix_a, matrix_b):
    """Return the difference of two equally sized square matrices."""
    size = len(matrix_a)
    result = []
    for row in range(size):
        result_row = []
        for column in range(size):
            result_row.append(matrix_a[row][column] - matrix_b[row][column])
        result.append(result_row)
    return result


def strassen_multiply(matrix_a, matrix_b):
    """Multiply two equally sized square matrices using Strassen's formula."""
    size = len(matrix_a)

    # A 1-by-1 matrix is the base case for the recursion.
    if size == 1:
        return [[matrix_a[0][0] * matrix_b[0][0]]]

    half = size // 2

    # Split each matrix into four equally sized quadrants.
    a11, a12, a21, a22 = [], [], [], []
    b11, b12, b21, b22 = [], [], [], []
    for row in range(size):
        if row < half:
            a11.append(matrix_a[row][:half])
            a12.append(matrix_a[row][half:])
            b11.append(matrix_b[row][:half])
            b12.append(matrix_b[row][half:])
        else:
            a21.append(matrix_a[row][:half])
            a22.append(matrix_a[row][half:])
            b21.append(matrix_b[row][:half])
            b22.append(matrix_b[row][half:])

    # Strassen's formula uses seven recursive multiplications.
    product_1 = strassen_multiply(
        add_matrices(a11, a22), add_matrices(b11, b22)
    )
    product_2 = strassen_multiply(add_matrices(a21, a22), b11)
    product_3 = strassen_multiply(a11, subtract_matrices(b12, b22))
    product_4 = strassen_multiply(a22, subtract_matrices(b21, b11))
    product_5 = strassen_multiply(add_matrices(a11, a12), b22)
    product_6 = strassen_multiply(
        subtract_matrices(a21, a11), add_matrices(b11, b12)
    )
    product_7 = strassen_multiply(
        subtract_matrices(a12, a22), add_matrices(b21, b22)
    )

    # Combine the seven products to form the four result quadrants.
    c11 = add_matrices(product_1, product_4)
    c11 = subtract_matrices(c11, product_5)
    c11 = add_matrices(c11, product_7)
    c12 = add_matrices(product_3, product_5)
    c21 = add_matrices(product_2, product_4)
    c22 = add_matrices(product_1, product_3)
    c22 = subtract_matrices(c22, product_2)
    c22 = add_matrices(c22, product_6)

    # Join the four quadrants into one matrix.
    result = []
    for row in range(half):
        result.append(c11[row] + c12[row])
    for row in range(half):
        result.append(c21[row] + c22[row])
    return result


def main():
    # Change these predefined matrices to multiply different values.
    matrix_a = [
        [1, 2, 3, 4],
        [5, 6, 7, 8],
        [9, 10, 11, 12],
        [13, 14, 15, 16],
    ]
    matrix_b = [
        [16, 15, 14, 13],
        [12, 11, 10, 9],
        [8, 7, 6, 5],
        [4, 3, 2, 1],
    ]

    result = strassen_multiply(matrix_a, matrix_b)
    print("A multiplied by B:")
    for row in result:
        print(*row)


if __name__ == "__main__":
    main()
