import java.util.Scanner;


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of employees ");
        int n = input.nextInt();
        input.nextLine();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println(" Employee " + (i + 1) + " ---");
            System.out.print("Enter name: ");
            String name = input.nextLine();

            System.out.print("Enter ID: ");
            int id = input.nextInt();

            System.out.print("Enter salary: ");
            double salary = input.nextDouble();
            input.nextLine();

            employees[i] = new Employee(name, id, salary);
        }

        if (n > 0) {
            System.out.print("Enter index (1 to " + n + ") of employee to give a raise: ");
            int id2 = input.nextInt() - 1;
            System.out.print("Enter percentage increase: ");
            double p = input.nextDouble();

            if (idx >= 0 && idx < n) {
                employees[idx].increaseSalary(pct);
            }
        }

        System.out.println(" All Employees ");
        for (Employee emp : employees) {
            System.out.println(
                "ID: " + emp.getEmployeeID() +
                "  Name: " + emp.getEmployeeName() +
                " Salary: " + emp.getSalary() +
                " Salary > 10000: " + emp.isHighSalary()
            );
        }
    }
