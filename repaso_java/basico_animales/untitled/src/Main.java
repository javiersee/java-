import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AnimalManager manager = new AnimalManager();
        int option;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Add Dog");
            System.out.println("2. Add Cat");
            System.out.println("3. List Animals");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            option = sc.nextInt();
            sc.nextLine();

            try {
                switch (option) {
                    case 1:
                        System.out.print("Enter dog's name: ");
                        String dogName = sc.nextLine();
                        manager.addAnimal(new Dog(dogName));
                        break;
                    case 2:
                        System.out.print("Enter cat's name: ");
                        String catName = sc.nextLine();
                        manager.addAnimal(new Cat(catName));
                        break;
                    case 3:
                        manager.listAnimals();
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid option.");

                }
            } catch (InvalidNameException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (option != 4);
        sc.close();

    }
}