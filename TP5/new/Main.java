public class Main {
  public static void main(String[] args) {
    Printer printer = new Printer();
    LoggingPrinter loggingPrinter = new LoggingPrinter(printer);

    loggingPrinter.print("Hello, World!");
  }
}
