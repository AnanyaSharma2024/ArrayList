package arrayList;

import java.util.ArrayList;
import java.util.Collections;

public class addTwoArrays {
    public static void main(String[] args) {
        int arr1[] = {1, 2, 3, 4, 5};
        int arr2[] = {6, 7, 8, 9, 10};

        addArrays(arr1, arr2);
    }

    public static void addArrays(int arr1[], int arr2[]) {
        ArrayList<Integer> list = new ArrayList<>();
        int i = arr1.length - 1;
        int j = arr2.length - 1;
        int carry = 0;

        while (i >= 0 || j >= 0 || carry != 0) {
            int x = (i >= 0) ? arr1[i] : 0;
            int y = (j >= 0) ? arr2[j] : 0;

            int sum = carry + x + y;
            list.add(sum % 10);
            carry = sum / 10;

            i--;
            j--;
        }

        Collections.reverse(list);
        System.out.print("Sum: ");
        for (int num : list) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
