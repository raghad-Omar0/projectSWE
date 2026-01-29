package projectswe;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class CreateEvent {

    public static void CreateEvent() {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Event Title:");
        String title = s.nextLine().trim();

        String date;
        do {
            System.out.println("Enter Event Date (yyyy-mm-dd):");
            date = s.nextLine().trim();

            if (!isValidDate(date)) {
                System.out.println("Invalid date format!");
            }

        } while (!isValidDate(date));

        String time;
        do {
            System.out.println("Enter Event Time (hh:mm):");
            time = s.nextLine().trim();

            if (!isValidTime(time)) {
                System.out.println("Invalid time format!");
            }

        } while (!isValidTime(time));

        try (PrintWriter writer = new PrintWriter(
                new FileWriter("C:\\Users\\Dalal.Co\\Desktop\\events.txt", true))) {

            writer.println(title + "," + date + "," + time);
            System.out.println("Event saved successfully!");

        } catch (Exception e) {
            System.out.println("Error saving event");
        }
    }

    private static boolean isValidDate(String date) {

        if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return false;
        }

        String[] parts = date.split("-");
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);

        if (month < 1 || month > 12) return false;
        if (day < 1 || day > 31) return false;

        return true;
    }
    
    private static boolean isValidTime(String time) {

        if (!time.matches("\\d{2}:\\d{2}")) {
            return false;
        }

        String[] parts = time.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        if (hour < 0 || hour > 23) return false;
        if (minute < 0 || minute > 59) return false;

        return true;
    }
}

