
public class AdapterExample {
    public static void main(String[] args) {
        Printer printer = new PrinterAdapter(new OldPrinter());
        printer.print("Hello, adapter pattern!");
    }
}