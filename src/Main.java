import java.util.Scanner;

public class Main {

    private static LockerRoom defaultRoom() {
        int[] sizes = {10, 20, 20, 30, 50, 80};

        LockerRoom room = new LockerRoom(sizes.length);

        for (int size : sizes) {
            room.addLocker(size);
        }

        return room;
    }

    public static void main(String[] args) {

        LockerRoom room;

        try {
            room = defaultRoom();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        System.out.print(room.status());

        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {

            String[] words = scanner.nextLine()
                    .trim().split("\\s+");

            String command = words[0];

            try {
                if (command.equals("put") && words.length == 3) {

                    int size = Integer.parseInt(words[2]);

                    Student student = new Student(words[1], size);

                    System.out.println(room.put(student));

                } else if (command.equals("take")
                        && words.length == 2) {

                    System.out.println(room.take(words[1]));

                } else if (command.equals("where")
                        && words.length == 2) {

                    System.out.println(room.where(words[1]));

                } else if (command.equals("status")
                        && words.length == 1) {

                    System.out.print(room.status());

                } else if (command.equals("report")
                        && words.length == 1) {

                    System.out.println(room.report());

                } else if (command.equals("reset")
                        && words.length == 1) {

                    room = defaultRoom();

                    System.out.print(room.status());

                } else if (command.equals("exit")
                        && words.length == 1) {

                    break;

                } else {
                    System.out.println(
                            "Error: invalid command or arguments");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Error: size must be a whole number");

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}