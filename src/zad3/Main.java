package zad3;

import zadaci.Osoba;

import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        int[] arr = {4, 5, 2 ,25};
        int[] result = new int[4];
        nextGreater(arr, result);
    }


    private static void nextGreater(int[] arr, int[] result) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < arr.length; i++) {
            while(!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
                int indeks = stack.pop();
                result[indeks] = arr[i];
            }
            stack.push(i);
        }

        while(!stack.isEmpty()) {
            result[stack.pop()] = -1;
        }

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
