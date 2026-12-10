// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
import java.util.Scanner;

/** Safe console input helpers. */
public class Input {
    private static final Scanner IN = new Scanner(System.in);
    private static boolean endOfInput;
    private Input() { }

    public static String readLine() {
        if (!IN.hasNextLine()) { endOfInput = true; return ""; }
        try { return IN.nextLine().trim(); }
        catch (Exception exception) { endOfInput = true; return ""; }
    }
    public static int readInt() {
        try { return Integer.parseInt(readLine()); }
        catch (NumberFormatException exception) { return Integer.MIN_VALUE; }
    }
    public static int readChoice(String prompt, int... validChoices) {
        while (!endOfInput) {
            System.out.print(prompt);
            int value = readInt();
            if (endOfInput) return Integer.MIN_VALUE;
            for (int i = 0; i < validChoices.length; i++) {
                if (value == validChoices[i]) return value;
            }
            System.out.println("Invalid choice");
            pressAnyKey();
        }
        return Integer.MIN_VALUE;
    }

    public static int readPositiveInt() {
        int value = readInt();
        return value > 0 ? value : -1;
    }
    public static String readName() {
        String value = readLine();
        return value.isEmpty() ? null : value;
    }
    public static boolean isEndOfInput() { return endOfInput; }
    public static void pressAnyKey() {
        if (endOfInput) return;
        System.out.println("Press Enter to continue...");
        readLine();
    }
}
