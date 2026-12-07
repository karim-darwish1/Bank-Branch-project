// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID

import java.util.Scanner;

/** Member 6: safe input helpers. None of these may ever throw or crash the program. */
public class Input {
    private static Scanner in = new Scanner(System.in);

    /** Reads a line; returns "" if input ended. */
    public static String readLine() {
        try {
            return in.hasNextLine() ? in.nextLine().trim() : "";
        } catch (Exception e) {
            return "";
        }
    }

    /** Reads an integer. Returns Integer.MIN_VALUE if the input is not a valid integer. */
    public static int readInt() {
        try {
            return Integer.parseInt(readLine());
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }

    /** Reads a positive integer. Returns -1 if invalid or <= 0. */
    public static int readPositiveInt() {
        int v = readInt();
        return v > 0 ? v : -1;
    }

    /** Reads a non-empty name. Returns null if empty. */
    public static String readName() {
        String s = readLine();
        return s.isEmpty() ? null : s;
    }

    public static void pressAnyKey() {
        System.out.println("Press Enter to continue...");
        readLine();
    }
}
