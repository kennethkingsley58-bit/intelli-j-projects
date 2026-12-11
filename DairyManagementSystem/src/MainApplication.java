
import java.util.Scanner;

public class MainApplication {

    private Diary diary;
    private Diaries diaries = new Diaries();
    private Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        MainApplication application = new MainApplication();
        application.start();
    }

    public void start() {

        System.out.println("Welcome to My Diary!");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        Diary existingDiary = diaries.findByUsername(username);

        if (existingDiary == null) {
            diaries.add(username, password);
            diary = diaries.findByUsername(username);
            System.out.println("Diary created successfully!");
        } else {
            if (!existingDiary.getPassword().equals(password)) {
                System.out.println("Incorrect password!");
                return;
            }

            diary = existingDiary;
            System.out.println("Welcome back, " + username);
        }

        showMenu();
    }

    public void showMenu() {

        int choice = 0;

        while (choice != 7) {

            if (diary.isLocked()) {
                System.out.println("\nYour diary is locked.");
                System.out.println("1. Unlock Diary");
                System.out.println("7. Exit");

                System.out.print("Choose an option: ");
                choice = Integer.parseInt(input.nextLine());

                if (choice == 1) {
                    unlockDiary();
                } else if (choice == 7) {
                    System.out.println("Goodbye!");
                } else {
                    System.out.println("Invalid choice!");
                }

            } else {

                System.out.println("\n===== DIARY MENU =====");
                System.out.println("1. Create Entry");
                System.out.println("2. Find Entry");
                System.out.println("3. Update Entry");
                System.out.println("4. Delete Entry");
                System.out.println("5. Lock Diary");
                System.out.println("6. Unlock Diary");
                System.out.println("7. Exit");

                System.out.print("Choose an option: ");
                choice = Integer.parseInt(input.nextLine());

                if (choice == 1) {
                    createEntry();
                } else if (choice == 2) {
                    findEntry();
                } else if (choice == 3) {
                    updateEntry();
                } else if (choice == 4) {
                    deleteEntry();
                } else if (choice == 5) {
                    diary.lockDiary();
                    System.out.println("Diary locked!");
                } else if (choice == 6) {
                    unlockDiary();
                } else if (choice == 7) {
                    System.out.println("Goodbye!");
                } else {
                    System.out.println("Invalid choice!");
                }
            }
        }
    }

    public void createEntry() {

        System.out.print("Enter entry title: ");
        String title = input.nextLine();

        System.out.print("Enter entry body: ");
        String body = input.nextLine();

        diary.createEntry(title, body);

        System.out.println("Entry created successfully!");
    }

    public void findEntry() {

        System.out.print("Enter entry ID: ");
        int id = Integer.parseInt(input.nextLine());

        Entry entry = diary.findEntryById(id);

        if (entry != null) {
            System.out.println("Title: " + entry.getTitle());
            System.out.println("Body: " + entry.getBody());
        } else {
            System.out.println("Entry not found!");
        }
    }

    public void updateEntry() {

        System.out.print("Enter entry ID: ");
        int id = Integer.parseInt(input.nextLine());

        Entry entry = diary.findEntryById(id);

        if (entry != null) {

            System.out.print("Enter new title: ");
            String title = input.nextLine();

            System.out.print("Enter new body: ");
            String body = input.nextLine();

            diary.updateEntry(id, title, body);

            System.out.println("Entry updated successfully!");

        } else {
            System.out.println("Entry not found!");
        }
    }

    public void deleteEntry() {

        System.out.print("Enter entry ID: ");
        int id = Integer.parseInt(input.nextLine());

        Entry entry = diary.findEntryById(id);

        if (entry != null) {
            diary.deleteEntry(id);
            System.out.println("Entry deleted successfully!");
        } else {
            System.out.println("Entry not found!");
        }
    }

    public void unlockDiary() {

        System.out.print("Enter your password: ");
        String password = input.nextLine();

        if (diary.getPassword().equals(password)) {
            diary.unlockDiary();
            System.out.println("Diary unlocked successfully!");
        } else {
            System.out.println("Incorrect password!");
        }
    }
}
