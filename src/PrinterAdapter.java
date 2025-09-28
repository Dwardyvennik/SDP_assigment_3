import java.util.Objects;

public class PrinterAdapter implements Printer {
    private final OldPrinter oldPrinter;

    public PrinterAdapter(OldPrinter oldPrinter) {
        this.oldPrinter = Objects.requireNonNull(oldPrinter, "oldPrinter must not be null");
    }
    @Override
    public void print(String message) {
        oldPrinter.printUppercase(message == null ? "" : message);
    }
}
