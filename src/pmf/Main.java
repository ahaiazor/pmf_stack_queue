package pmf;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Main {

    // da li je izraz pravilan ili ne
    public static boolean zagrade(String izraz) {
        Stack<Character> stack = new Stack<>();
        for(int i = 0; i < izraz.length(); i++) {
            char c = izraz.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c); // dodaj u stack
            } else {
                if(stack.empty()) return false;
                if(c == ')' && stack.peek() != '(') return false;
                if(c == '}' && stack.peek() != '{') return false;
                if(c == ']' && stack.peek() != '[') return false;
                stack.pop();
            }
        }

        /*
        System.out.println(stack.peek());
        System.out.println(stack.peek());
        System.out.println(stack.peek());
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.peek());*/
        if (stack.empty()) return true; // ako stack je prazan, to znaci da je pravilan jer je za svaku otvorenu zagradu nasao odgovarajucu zatvorenu
        return false;
    }

    public static int djelilac(int n) {
        Queue<Integer> red = new LinkedList<>();
        red.offer(1);

        while(red.peek() % n != 0) {
            int broj = red.poll(); // uzme broj i izbacuje ga sa reda
            int broj1 = broj*10;
            int broj2 = broj*10 + 1;
            red.offer(broj1);
            red.offer(broj2);
        }

        return red.peek();
    }

    public static void main(String[] args) {
        System.out.println(zagrade("{["));
        System.out.println(djelilac(15));
    }
}
