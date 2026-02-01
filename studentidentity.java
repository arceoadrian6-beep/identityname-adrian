   phone = p;
        email = e;
    }

    public String toString() {
        return "ID: " + id + " | FullName: " + name +
               " | Phone: " + phone + " | Email: " + email;
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);
    static String getPhone() {
        while (true) {
            System.out.print("Phone: ");
            String p = sc.nextLine();
            if (p.matches("\\d+")) return p;
            System.out.println("Invalid phone! Numbers only.");
        }
    }
    static String getEmail() {
        while (true) {
            System.out.print("Email: ");
            String e = sc.nextLine();
            if (e.contains("@")) return e;
            System.out.println("Invalid email! Must contain '@'.");
        }
    }

    public static void main(String[] args) {
        ArrayList<Contact> contacts = new ArrayList<>();
        int id = 1;

        while (true) {
            System.out.println("\n1. Add | 2. View | 3. Exit");
            System.out.print("Choose: ");

            int c;
            try {
                c = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Numbers only.");
                continue;
            }

            if (c == 1) {
                System.out.print("FullName: ");
                String n = sc.nextLine();

                contacts.add(new Contact(id++, n, getPhone(), getEmail()));
                System.out.println("Added!");

            } else if (c == 2) {
                if (contacts.isEmpty()) System.out.println("No contacts.");
                else contacts.forEach(System.out::println);

            } else if (c == 3) {
                System.out.println("Bye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
