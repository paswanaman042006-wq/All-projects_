import java.util.*;
import java.io.*;

public class Steganography {

    static String END = "###";

    static void encode(String cover, String output, String msg)
            throws Exception {

        Scanner sc = new Scanner(new File(cover));
        String data = "";

        while (sc.hasNextLine())
            data += sc.nextLine() + "\n";

        sc.close();

        String hide = "";

        for (char ch : (msg + END).toCharArray()) {

            String bin = String.format("%8s",
                    Integer.toBinaryString(ch)).replace(' ', '0');

            for (char b : bin.toCharArray())
                hide += (b == '0') ? " " : "\t";
        }

        FileWriter fw = new FileWriter(output);
        fw.write(data + hide);
        fw.close();

        System.out.println("Message Hidden");
    }

    static void decode(String file) throws Exception {

        Scanner sc = new Scanner(new File(file));
        String text = "";

        while (sc.hasNextLine())
            text += sc.nextLine() + "\n";

        sc.close();

        String bin = "", msg = "";

        for (char ch : text.toCharArray()) {

            if (ch == ' ')
                bin += "0";
            if (ch == '\t')
                bin += "1";
        }

        for (int i = 0; i + 8 <= bin.length(); i += 8) {

            msg += (char) Integer.parseInt(
                    bin.substring(i, i + 8), 2);

            if (msg.endsWith(END)) {
                msg = msg.replace(END, "");
                break;
            }
        }

        System.out.println("Hidden Message: " + msg);
    }

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Cover File: ");
        String cover = sc.nextLine();

        System.out.print("Output File: ");
        String output = sc.nextLine();

        System.out.print("Secret Message: ");
        String msg = sc.nextLine();

        encode(cover, output, msg);

        decode(output);

        sc.close();
    }
}
