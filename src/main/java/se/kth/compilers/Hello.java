// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package se.kth.compilers;

public class Hello {
  public static void main(String[] args) {
    if (args.length > 0) {
      System.out.printf("Hello %s!", args[0]);
      return;
    }
    System.out.print("Hello World!");
  }
}
