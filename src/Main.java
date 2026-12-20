import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int kolichestvoShkafov = sprositPolozhitelnoeChislo(scanner, "Введите количество шкафов:");
        if (kolichestvoShkafov < 1) {
            return;
        }

        LockerRoom room = new LockerRoom(kolichestvoShkafov);

        int dobavleno = 0;
        System.out.println("Введите " + kolichestvoShkafov + " размеров шкафов:");
        while (dobavleno < kolichestvoShkafov && scanner.hasNextLine()) {
            String stroka = scanner.nextLine().trim();
            if (stroka.isEmpty()) {
                continue;
            }
            String[] chasti = stroka.split("\\s+");
            for (int i = 0; i < chasti.length && dobavleno < kolichestvoShkafov; i++) {
                try {
                    int razmer = Integer.parseInt(chasti[i]);
                    String otvet = room.addLocker(razmer);
                    if (otvet.startsWith("Error:")) {
                        System.out.println(otvet);
                    } else {
                        dobavleno++;
                    }
                } catch (NumberFormatException ex) {
                    System.out.println("Error: некорректный размер шкафа");
                }
            }
        }

        System.out.println(room.getStatus());

        while (scanner.hasNextLine()) {
            String stroka = scanner.nextLine().trim();
            if (stroka.isEmpty()) {
                continue;
            }

            String[] slova = stroka.split("\\s+");
            String komanda = slova[0];

            if (komanda.equals("exit")) {
                break;
            } else if (komanda.equals("put")) {
                if (slova.length != 3) {
                    System.out.println("Error: неверная команда put");
                    continue;
                }
                String imya = slova[1];
                try {
                    int razmerSumki = Integer.parseInt(slova[2]);
                    Student student = new Student(imya, razmerSumki);
                    System.out.println(room.put(student));
                } catch (NumberFormatException ex) {
                    System.out.println("Error: размер сумки должен быть целым числом");
                } catch (IllegalArgumentException ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
            } else if (komanda.equals("take")) {
                if (slova.length != 2) {
                    System.out.println("Error: неверная команда take");
                    continue;
                }
                System.out.println(room.take(slova[1]));
            } else if (komanda.equals("where")) {
                if (slova.length != 2) {
                    System.out.println("Error: неверная команда where");
                    continue;
                }
                System.out.println(room.where(slova[1]));
            } else if (komanda.equals("status")) {
                System.out.println(room.getStatus());
            } else if (komanda.equals("report")) {
                System.out.println(room.getReport());
            } else {
                System.out.println("Error: неизвестная команда");
            }
        }

        scanner.close();
    }

    private static int sprositPolozhitelnoeChislo(Scanner scanner, String zapros) {
        System.out.println(zapros);
        while (scanner.hasNextLine()) {
            String stroka = scanner.nextLine().trim();
            if (stroka.isEmpty()) {
                continue;
            }
            try {
                int chislo = Integer.parseInt(stroka);
                if (chislo < 1) {
                    System.out.println("Error: число должно быть не меньше 1");
                    continue;
                }
                return chislo;
            } catch (NumberFormatException ex) {
                System.out.println("Error: введите целое число");
            }
        }
        return -1;
    }
}