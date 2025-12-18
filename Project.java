
import java.util.*;
import java.io.*;

interface Schedulable {
    String getName();
    String getDay();
    String getTime();
}

abstract class AbstractCourse implements Schedulable {
    private String name;
    private String day;
    private String time;

    public AbstractCourse(String name, String day, String time) {
        this.name = name;
        this.day = day;
        this.time = time;
    }

    @Override
    public String getName() { return name; }

    @Override
    public String getDay() { return day; }

    @Override
    public String getTime() { return time; }

    public abstract String toString();
}

class Course extends AbstractCourse {
    public Course(String name, String day, String time) {
        super(name, day, time);
    }

    @Override
    public String toString() {
        return getName() + " - " + getDay() + " at " + getTime();
    }
}

public class Project {

    private static List<Schedulable> timetable = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    // 1. Add Course
    private static void addCourse() {
        try {
            System.out.print("Enter course name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) throw new IllegalArgumentException("Course name cannot be empty!");

            System.out.print("Enter day: ");
            String day = sc.nextLine().trim();
            if (day.isEmpty()) throw new IllegalArgumentException("Day cannot be empty!");

            System.out.print("Enter time (e.g., 10:00AM): ");
            String time = sc.nextLine().trim();
            if (time.isEmpty()) throw new IllegalArgumentException("Time cannot be empty!");

            // Clash check
            for (Schedulable c : timetable) {
                if (c.getDay().equalsIgnoreCase(day) &&
                    c.getTime().equalsIgnoreCase(time)) {
                    System.out.println("Clash detected! Another class already exists.\n");
                    return;
                }
            }

            timetable.add(new Course(name, day, time));
            System.out.println("Course added successfully!\n");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    // 2. Detect Class
    private static void detectClass() {
        try {
            System.out.print("Enter day: ");
            String day = sc.nextLine();

            System.out.print("Enter time: ");
            String time = sc.nextLine();

            boolean found = false;
            for (Schedulable c : timetable) {
                if (c.getDay().equalsIgnoreCase(day) &&
                    c.getTime().equalsIgnoreCase(time)) {
                    System.out.println("Class found: " + c);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No class scheduled at this time.");
            }
            System.out.println();

        } catch (Exception e) {
            System.out.println("Error detecting class.\n");
        }
    }

    // 3. Display Timetable
    private static void displayTimetable() {
        if (timetable.isEmpty()) {
            System.out.println("Timetable is empty.\n");
            return;
        }

        System.out.println("Course Timetable:");
        for (Schedulable c : timetable) {
            System.out.println(" - " + c);
        }
        System.out.println();
    }

    // 4. Save to File
    private static void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("timetable.txt"))) {
            for (Schedulable c : timetable) {
                writer.write(c.getName() + "," + c.getDay() + "," + c.getTime());
                writer.newLine();
            }
            System.out.println("Timetable saved to timetable.txt\n");

        } catch (IOException e) {
            System.out.println("Error saving timetable.\n");
        }
    }

    // 5. Load from File
    private static void loadFromFile() {
        timetable.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader("timetable.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    timetable.add(new Course(parts[0], parts[1], parts[2]));
                }
            }
            System.out.println("Timetable loaded successfully.\n");

        } catch (IOException e) {
            System.out.println("File not found. Save timetable first.\n");
        }
    }

    // ⭐ 6. Reschedule Course (NEW FEATURE)
    private static void rescheduleCourse() {
        try {
            System.out.print("Enter course name to reschedule: ");
            String name = sc.nextLine().trim();

            Schedulable target = null;
            for (Schedulable c : timetable) {
                if (c.getName().equalsIgnoreCase(name)) {
                    target = c;
                    break;
                }
            }

            if (target == null) {
                System.out.println("Course not found!\n");
                return;
            }

            System.out.print("Enter new day: ");
            String newDay = sc.nextLine().trim();

            System.out.print("Enter new time: ");
            String newTime = sc.nextLine().trim();

            // Clash check
            for (Schedulable c : timetable) {
                if (c != target &&
                    c.getDay().equalsIgnoreCase(newDay) &&
                    c.getTime().equalsIgnoreCase(newTime)) {

                    System.out.println("Clash detected! Cannot reschedule.\n");
                    return;
                }
            }

            timetable.remove(target);
            timetable.add(new Course(name, newDay, newTime));

            System.out.println("Course rescheduled successfully!\n");

        } catch (Exception e) {
            System.out.println("Error while rescheduling.\n");
        }
    }

    // MAIN MENU
    public static void main(String[] args) {
        while (true) {
            try {
                System.out.println("===== Course Timetable Menu =====");
                System.out.println("1. Add Course");
                System.out.println("2. Detect Class");
                System.out.println("3. Display Timetable");
                System.out.println("4. Save Timetable to File");
                System.out.println("5. Load Timetable from File");
                System.out.println("6. Reschedule Course");
                System.out.println("7. Exit");
                System.out.print("Choose an option: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1: addCourse(); break;
                    case 2: detectClass(); break;
                    case 3: displayTimetable(); break;
                    case 4: saveToFile(); break;
                    case 5: loadFromFile(); break;
                    case 6: rescheduleCourse(); break;
                    case 7: System.out.println("Exiting..."); return;
                    default: System.out.println("Invalid choice!\n");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.\n");
            }
        }
    }
}
