class Printer {
  public void print(String message) {
    this.whoAmI();
    System.out.println(message);
  }
  
  protected void whoAmI() {
    System.out.println("Je suis un objet de la classe Printer");
  }
}
