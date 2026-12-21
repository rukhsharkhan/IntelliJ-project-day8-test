
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
class Employee {

    int wagePerHour = 20;
    int fullDayHours = 8;
    int partTimeHours = 8;

    int totalHours = 0;
    int totalDays = 0;
    int totalWage = 0;

    ArrayList<String> attendance = new ArrayList<>();
    public boolean checkAttendance() {

        Random random = new Random();

        int attendanceCheck = random.nextInt(2);

        if (attendanceCheck == 1) {
            System.out.println("Present");
            return true;
        } else {
            System.out.println("Absent");
            return false;
        }
    }
    public int calculateDailyWage(int employeeType) {

        int workingHours = 0;

        switch (employeeType) {

            case 1:
                workingHours = fullDayHours;
                System.out.println("Full Time Employee");
                break;

            case 2:
                workingHours = partTimeHours;
                System.out.println("Part Time Employee");
                break;

            default:
                System.out.println("Invalid Employee Type");
                return 0;
        }

        int dailyWage = workingHours * wagePerHour;

        System.out.println("Working Hours: " + workingHours);
        System.out.println("Daily Wage: " + dailyWage);

        return dailyWage;
    }
    public void calculateMonthlyWage(int dailyWage) {

        int workingDays = 20;

        int monthlyWage = dailyWage * workingDays;

        System.out.println("Monthly Wage: " + monthlyWage);
    }
    public void calculateWageTillLimit(int employeeType) {

        totalHours = 0;
        totalDays = 0;
        totalWage = 0;

        attendance.clear();

        int workingHours = 0;

        switch (employeeType) {

            case 1:
                workingHours = fullDayHours;
                break;

            case 2:
                workingHours = partTimeHours;
                break;

            default:
                System.out.println("Invalid Employee Type");
                return;
        }

        while (totalHours < 100 && totalDays < 20) {

            System.out.println("\nDay " + (totalDays + 1));

            if (checkAttendance()) {

                totalHours = totalHours + workingHours;

                int dailyWage = workingHours * wagePerHour;

                totalWage = totalWage + dailyWage;

                totalDays++;

                attendance.add("Present");

            } else {

                attendance.add("Absent");
            }
        }

        System.out.println("\nTotal Working Days: " + totalDays);
        System.out.println("Total Working Hours: " + totalHours);
        System.out.println("Total Monthly Wage: " + totalWage);
    }
}

public class EmployeeWageComputation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee employee = new Employee();

        System.out.println("\nSelect Employee Type:");
        System.out.println("1. Full Time Employee");
        System.out.println("2. Part Time Employee");

        int employeeType = sc.nextInt();
        System.out.println("\nUC1: Attendance Check");

        boolean present = employee.checkAttendance();

        System.out.println("\nUC2 and UC3: Daily Wage");

        if (present) {

            int dailyWage =
                    employee.calculateDailyWage(employeeType);

            System.out.println("\nUC5: Monthly Wage");

            employee.calculateMonthlyWage(dailyWage);

        } else {

            System.out.println("Daily Wage: 0");
        }

        System.out.println("\nUC6: Monthly Wage Calculation");

        employee.calculateWageTillLimit(employeeType);


    }
}
