#include <bits/stdc++.h>
using namespace std;

void findProduct(int arr[], int product[], int n) {
    int totalProduct = 1;
    int zeroCount = 0;

    // Step 1: Compute product of all non-zero elements and count zeros
    for (int i = 0; i < n; i++) {
        if (arr[i] != 0) {
            totalProduct *= arr[i];
        } else {
            zeroCount++;
        }
    }

    // Step 2: Build result based on zero count
    for (int i = 0; i < n; i++) {
        if (zeroCount > 1) {
            // More than one zero → all products will be 0
            product[i] = 0;
        } else if (zeroCount == 1) {
            // Exactly one zero → only the position of zero gets totalProduct
            if (arr[i] == 0)
                product[i] = totalProduct;
            else
                product[i] = 0;
        } else {
            // No zero → divide total product by current element
            product[i] = totalProduct / arr[i];
        }
    }
}

int main() {
    int arr[] = {1,2,3,4};
    int n = sizeof(arr) / sizeof(arr[0]);
    int product[n];

    findProduct(arr, product, n);

    cout << "The product of array except itself is: ";
    for (int i = 0; i < n; i++) {
        cout << product[i] << " ";
    }
    cout << endl;

    return 0;
}



