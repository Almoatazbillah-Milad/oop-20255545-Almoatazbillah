public class JavaApplication1 {
    public static void main(String[] args) {
        
        Lecturer lecturer = new Lecturer(101, "Alm", 12000, "CS", 3);
        AdministrativeEmployee admin = new AdministrativeEmployee(202, "Abd", 7000, "idk HR", 40);

       
        lecturer.displayInfo();

        
        admin.displayInfo();

       
        System.out.println("lect salary " + lecturer.calculateSalary());
        System.out.println("admin salary " + admin.calculateSalary());

        
        System.out.println("lec salary with bonus of 2k " + lecturer.calculateSalary(2000));
        System.out.println("admin salary with bonus of 1.5k" + admin.calculateSalary(1500));
      
        System.out.println(lecturer);
        System.out.println(admin);

        
        Employee emp2 = new Lecturer(102, "another", 14000, "eng", 4);
        System.out.println(empRef.calculateSalary());
    }
}
