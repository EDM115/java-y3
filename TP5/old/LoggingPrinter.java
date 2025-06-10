class LoggingPrinter extends Printer {
  @Override
  public void print(String message) {
    // Add logging before printing
    System.out.println("[LOG] Printing: " + message);
    super.print(message);  // Calls the superclass print method
  }

  @Override
    protected void whoAmI() {
    System.out.println("Je suis un objet de la classe LoggingPrinter");
  }
}
