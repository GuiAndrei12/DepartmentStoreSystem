/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Employee;
import model.EmployeeRepository;
import model.EmployeeTree;
import view.ConsoleView;

/**
 * Controller class that connects the View (UI) with the Repository and Tree models
 * Controls the main application execution flow and menu selection
 * @author guilh
 */
public class MainController {
    
    private final EmployeeRepository repository;
    private final ConsoleView view;

    public MainController() {
        this.repository = new EmployeeRepository();
        this.view = new ConsoleView();
    }
    
    //Starts the main application loop
    // Carga inicial do arquivo padrao para teste
    public void start() {  
        repository.loadEmployeesFromFile("Applicants_Form.txt");
        
        boolean running = true;
        while (running) {
            view.displayMenu();
            int option = view.readOption();
            
            switch (option) {
                case 1: //SORT (QuickSort)
                    repository.sortEmployeesByName();
                    view.displayMessage("\n[✓] Employees sorted alphabetically by name using QuickSort O(n log n).");
                    view.displayEmployees(repository.getEmployees(), 20);
                    break;
                    
                case 2: //SEARCH (Binary Search)
                    String searchName = view.readSearchName();
                    if (searchName.isEmpty()) {
                        view.displayMessage("\n[!] Name cannot be empty.");
                        break;
                    }
                    
                    Employee found = repository.searchEmployeeByName(searchName);
                    if (found != null) {
                        view.displayMessage("\n[✓] EMPLOYEE FOUND (Binary Search O(log n)):");
                        view.displayMessage(" Name: " + found.getName());
                        view.displayMessage(" Position: " + found.getPosition());
                        view.displayMessage(" Department: " + found.getDepartment());
                    } else {
                        view.displayMessage("\n[X] Employee '" + searchName + "' not found in records.");
                    }
                    break;
                    
                case 3: //ADD RECORDS
                    String[] details = view.readNewEmployeeDetails();
                    
                    Employee newEmp = new Employee(details[0], details[1], details[2]);
                    
                    boolean added = repository.addEmployee(newEmp);
                    
                    if (added) {
                        view.displayMessage("\n[✓] New employee added successfully!");
                    } else {
                        view.displayMessage("\n[X] Failed to add employee. Department must be one of the 9 valid store departments: Accounting, Customer Service, Finance, HR, IT Development, Marketing, Operations, Sales or Technical Support");
                    }
                    break;
                    
                case 4: // BINARY TREE (Organogram)
                    EmployeeTree tree = new EmployeeTree();
                    tree.buildTreeFromList(repository.getEmployees());
                    tree.printLevelOrder();
                    break;
                        
                case 5: // BINARY TREE (Organogram)
                    view.displayMessage("\nExiting Department Store Management System. Goodbye!");
                    running = false;
                    break;
                
                default:
                    view.displayMessage("\n[!] Invalid option. Please select a number between 1 and 5.");
                    break;
                        
            }                        
        }
    }
}
    