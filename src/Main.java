import org.w3c.dom.ls.LSOutput;
import java.lang.management.OperatingSystemMXBean;

/*
  a u t h o r (a b a);

──▒▒▒▒▒────▒▒▒▒▒────▒▒▒▒▒────▄████▄─────
─▒─▄▒─▄▒──▒─▄▒─▄▒──▒─▄▒─▄▒──███▄█▀───────
─▒▒▒▒▒▒▒──▒▒▒▒▒▒▒──▒▒▒▒▒▒▒─▐████─────────
─▒▒▒▒▒▒▒──▒▒▒▒▒▒▒──▒▒▒▒▒▒▒──█████▄───────
─▒─▒─▒─▒──▒─▒─▒─▒──▒─▒─▒─▒───▀████▀─────
*/

public class Main {
    public static void main1(String[] args) {
        System.out.println("Task 1");
        NumberStack1 stack = new NumberStack1();
        stack.push(1);
        stack.push(2);
        stack.push(3);

        stack.set(0, 999);

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        // Because in stack we can not change the value at the bottom
    }
    public static void main2(String[] args) {
        System.out.println("Task 1");

    }

}