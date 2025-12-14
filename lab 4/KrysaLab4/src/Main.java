import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<Taxi> fleet = new ArrayList<>();
        Scanner scan = new Scanner(System.in);
        while (true) {
            System.out.println("\nТаксопарк: " + fleet);
            System.out.print("[1] Додати [2] Редагувати [3] Видалити: ");

            try {
                int cmd = scan.nextInt();
                if (cmd == 1) {
                    System.out.print("Номер і Водій: ");
                    fleet.add(new Taxi(scan.next(), scan.next()));
                }
                else if (cmd == 2) {
                    System.out.print("Індекс і новий Водій: ");
                    int index = scan.nextInt();
                    if (index >= 0 && index < fleet.size()) fleet.get(index).driver = scan.next();
                }
                else if (cmd == 3) {
                    System.out.print("Індекс для видалення: ");
                    int index = scan.nextInt();
                    if (index >= 0 && index < fleet.size()) fleet.remove(index);
                }

            } catch (InputMismatchException e) {
                System.out.println(">>> Помилка: Введіть число!");
                scan.next();
            }
        }
    }
}