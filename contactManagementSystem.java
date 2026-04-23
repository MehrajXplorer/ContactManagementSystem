import java.util.*;

class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}

public class ContactManagementSystem {
    static ArrayList<Contact> contacts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n📱 Contact Management System");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addContact();
                    break;
                case 2:
                    viewContacts();
                    break;
                case 3:
                    searchContact();
                    break;
                case 4:
                    deleteContact();
                    break;
                case 5:
                    System.out.println("👋 Exiting...");
                    break;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        } while (choice != 5);
    }

    static void addContact() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        contacts.add(new Contact(name, phone));
        System.out.println("✅ Contact added!");
    }

    static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }

        System.out.println("\n📋 Contact List:");
        for (Contact c : contacts) {
            System.out.println("Name: " + c.name + " | Phone: " + c.phone);
        }
    }

    static void searchContact() {
        System.out.print("Enter name to search: ");
        String search = sc.nextLine();

        boolean found = false;
        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(search)) {
                System.out.println("Found → " + c.name + " : " + c.phone);
                found = true;
            }
        }

        if (!found) {
            System.out.println("❌ Contact not found.");
        }
    }

    static void deleteContact() {
        System.out.print("Enter name to delete: ");
        String name = sc.nextLine();

        Iterator<Contact> it = contacts.iterator();
        boolean removed = false;

        while (it.hasNext()) {
            Contact c = it.next();
            if (c.name.equalsIgnoreCase(name)) {
                it.remove();
                removed = true;
                System.out.println("🗑️ Contact deleted!");
            }
        }

        if (!removed) {
            System.out.println("❌ Contact not found.");
        }
    }
}
