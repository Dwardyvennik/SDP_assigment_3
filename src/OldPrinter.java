import java.util.Locale;

// Adaptee
public class OldPrinter {
    public void printUppercase(String text) {
        if (text == null) {
            System.out.println();
            return;
        }
        System.out.println(text.toUpperCase(Locale.ROOT));
    }
}