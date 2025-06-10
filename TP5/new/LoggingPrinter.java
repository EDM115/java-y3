class LoggingPrinter {
  private Printer printer;

  public LoggingPrinter(Printer printer) {
    this.printer = printer;
  }

  public void print(String message) {
    System.out.println("[LOG] Printing: " + message);
    printer.print(message);
  }
}
