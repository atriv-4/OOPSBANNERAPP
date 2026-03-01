/**
 * OOPS Banner Application
 * UC4 - Refactored using String Array and Loop
 *
 * @author Aadya
 * @version 1.3
 */

public class OOPSBannerApp {

    public static void main(String[] args) {

        String[] banner = {

            String.join("  ", " ***** ", " ***** ", " ***** ", " ***** "),
            String.join("  ", "*     *", "*     *", "*     *", "*      "),
            String.join("  ", "*     *", "*     *", "*     *", " ***** "),
            String.join("  ", "*     *", "*     *", "*     *", "      *"),
            String.join("  ", "*     *", "*     *", "*     *", " ***** "),
            String.join("  ", "*     *", "*     *", "*     *", "*      "),
            String.join("  ", " ***** ", " ***** ", " ***** ", " ***** ")

        };

        for (String line : banner) {
            System.out.println(line);
        }
    }
}
