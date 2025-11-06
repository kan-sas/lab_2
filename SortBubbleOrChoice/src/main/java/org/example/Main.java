package org.example;

public class Main {
    public static void main(String[] args) {
        int mass[] = {2, 34, 5, 5, 7, 2, 3, 1, 0, 4, 9, 11, 32, 15, 8, 7, 4, 20, 19, 17};

        int n = mass.length;
        for (int j = 1; j < n; j++) {
            boolean isSorted = true;
            for (int i = 0; i < n - j; i++) {
                if (mass[i] > mass[i + 1]) {
                    int tmp = mass[i];
                    mass[i] = mass[i + 1];
                    mass[i + 1] = tmp;
                    isSorted = false;
                }
            }
            if (isSorted) {
                break;
            }
        }


        for (int m : mass) {
            System.out.println(m);
        }

        int arr[] = {2, 34, 5, 5, 7, 2, 3, 1, 0, 4, 9, 11, 32, 15, 8, 7, 4, 20, 19, 17};

        for (int i = 0; i < arr.length; i++) {
            // Находим индекс минимального элемента в неотсортированной части
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Меняем местами найденный минимальный элемент с первым неотсортированным
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        System.out.println("\nВывод сортировки выбором:\n");
        for(int m : arr){
            System.out.println(m);
        }
    }
}