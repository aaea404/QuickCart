import java.util.Scanner;

/**
 * Base identity and session behavior shared by store users (inheritance and abstraction).
 */
public abstract class User {
  private int id;
  private String name;
  private static int nextId = 1000;

  User(String name) {
    this.id = nextId++;
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public int getId() {
    return id;
  }

  public int getTotalUsers() {
    return (nextId - 1000);
  }

  public abstract String getRole();

  public abstract void runSession(Scanner input, Inventory inventory);

  @Override
  public String toString() {
    return String.format("%s: %s (ID: %d)", getRole(), name, id);
  }
}
