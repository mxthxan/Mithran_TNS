import com.assignment1.employee.Employee;
import com.assignment1.employee.Manager;
import com.assignment1.employee.Developer;
import com.assignment1.utilities.Employeesutilities;

public class assignment1 {
    public static void main(String[] args) {
        Employeesutilities.showInfo("Employee System");
        
        Manager mgr = new Manager("John", 101, 5);
        Developer dev = new Developer("Alice", 201, "Java");
        
        Employeesutilities.displayEmployee(mgr);
        Employeesutilities.displayEmployee(dev);
        
        System.out.println("Done!");
    }
}
