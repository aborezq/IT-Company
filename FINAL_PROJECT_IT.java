/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.final_project_it;

/**
 *
 * @author MSI
 */
import java.util.*;
import java.io.*;

public class FINAL_PROJECT_IT {

    private static Manager manager;
    private static ArrayList<Engineer> engineers;
    private static ArrayList<Customers> customers;
    private static ArrayList<Projects> projects;
    private static boolean isManagerAdded = false;

    public static void main(String[] args) {
        manager = new Manager();
        engineers = new ArrayList<>();
        customers = new ArrayList<>();
        projects = new ArrayList<>();

        readDataFromFile();
        Scanner in = new Scanner(System.in);
        display(in);
    }

    public static void display(Scanner in) {
        int choice;
        do {
            System.out.println("\n**===== IT Company Management System =====**");
            System.out.println("1. Add Employee");
            System.out.println("2. Add Customer");
            System.out.println("3. Add Project");
            System.out.println("4. Show Engineers");
            System.out.println("5. Show Projects for a specific customer");
            System.out.println("6. Show Employees Salaries");
            System.out.println("7. Delete Project");
            System.out.println("8. Count of Projects for a specific customer");
            System.out.println("9. Save data in a binary file");
            System.out.println("10. Exit");
            System.out.print("Enter your choice (1-10): ");
            choice = in.nextInt();

            switch (choice) {
                case 1:
                    addEmployee(in);
                    break;
                case 2:
                    addCustomer(in);
                    break;
                case 3:
                    addProject(in);
                    break;
                case 4:
                    showEngineers(in);
                    break;
                case 5:
                    showProjectsForCustomer(in);
                    break;
                case 6:
                    showEmployeesSalaries(in);
                    break;
                case 7:
                    deleteProject(in);
                    break;
                case 8:
                    countProjectsForCustomer(in);
                    break;
                case 9:
                    saveDataToFile();
                    break;
                case 10:
                    System.out.println("Exiting the program...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while (choice != 10);

        in.close();
    }

    private static void addEmployee(Scanner in) {
        System.out.println("Add Employee:");
        System.out.println("1. Add Manager");
        System.out.println("2. Add Engineer");
        System.out.println("3. Back to the main menu");
        System.out.print("Enter your choice (1-3): ");
        int choice = in.nextInt();

        switch (choice) {
            case 1:
                addManager(in);
                break;
            case 2:
                addEngineer(in);
                break;
            case 3:
                System.out.println("Returning to the main menu...");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                break;
        }
    }

    private static void addManager(Scanner in) {
        if (isManagerAdded) {
            System.out.println("A manager has already been added.");
            return;
        }
        in.nextLine(); // Consume newline character

        System.out.print("Enter the Manager's name: ");
        String name = in.nextLine();

        System.out.print("Enter the Manager's ID: ");
        int id = in.nextInt();

        in.nextLine(); // Consume newline character

        System.out.print("Enter the Manager's address: ");
        String address = in.nextLine();

        System.out.print("Enter the Manager's phone number: ");
        String phone = in.nextLine();

        System.out.print("Enter the Manager's email: ");
        String email = in.nextLine();

        String gender;
        while (true) {
            System.out.print("Enter the Manager's gender (male/female): ");
            gender = in.nextLine().toLowerCase();
            if (gender.equals("male") || gender.equals("female")) {
                break;
            } else {
                System.out.println("Invalid gender. Please enter 'male' or 'female'.");
            }
        }

        System.out.print("Enter the Manager's basic salary: ");
        double basicSalary = in.nextDouble();

        in.nextLine(); // Consume newline character

        System.out.print("Enter the Manager's hire date: ");
        String hireDate = in.nextLine();

        System.out.print("Enter the Manager's bonus: ");
        double managerBonus = in.nextDouble();

        manager = new Manager(name, id, address, phone, email, gender, basicSalary, hireDate, managerBonus);
        System.out.println("Manager added successfully.");
        isManagerAdded = true;

    }

    private static boolean check_id_Engineer = false;

    private static void addEngineer(Scanner in) {
        in.nextLine(); // Consume newline character
        boolean repeat = true;
        while (repeat) {
            System.out.print("Enter the Engineer's name: ");
            String name = in.nextLine();

            System.out.print("Enter the Engineer's ID: ");
            int id = in.nextInt();
            do {
                for (int i = 0; i < engineers.size(); i++) {
                    if (id == engineers.get(i).getId()) {
                        System.out.println("The ID is already exist try to enter a new one: ");
                        id = in.nextInt();
                        check_id_Engineer = true;
                    } else {
                        check_id_Engineer = false;
                    }
                }
            } while (check_id_Engineer);

            in.nextLine(); // Consume newline character

            System.out.print("Enter the Engineer's address: ");
            String address = in.nextLine();

            System.out.print("Enter the Engineer's phone number: ");
            String phone = in.nextLine();

            System.out.print("Enter the Engineer's email: ");
            String email = in.nextLine();

            String gender;
            while (true) {
                System.out.print("Enter the Engineer's gender (male/female): ");
                gender = in.nextLine().toLowerCase();
                if (gender.equals("male") || gender.equals("female")) {
                    break;
                } else {
                    System.out.println("Invalid gender. Please enter 'male' or 'female'.");
                }
            }

            System.out.print("Enter the Engineer's basic salary: ");
            double basicSalary = in.nextDouble();

            in.nextLine(); // Consume newline character

            System.out.print("Enter the Engineer's hire date: ");
            String hireDate = in.nextLine();

            int completedProjects = 0;
            System.out.println(" The number of completed projects is ( 0 ) for now ");

            int department = 0;
            while (department != 1 && department != 2) {
                System.out.println("Enter the department (1 for Design, 2 for Programming): ");
                department = in.nextInt();

                if (department != 1 && department != 2) {
                    System.out.println("Invalid department. Please try again.");
                }
            }

            Engineer engineer = new Engineer(name, id, address, phone, email, gender, basicSalary, hireDate, completedProjects, department);
            engineers.add(engineer);
            System.out.println("Engineer added successfully.");

            in.nextLine();// Consume newline character

            System.out.print("Do you want to add another Engineer? (y/n): ");
            String choice = in.nextLine();
            if (!choice.equalsIgnoreCase("y")) {
                repeat = false;
                display(in);
            }
        }

    }

    private static boolean check_id_Customer = false;

    private static void addCustomer(Scanner in) {
        in.nextLine(); // Consume newline character
        boolean repeat = true;
        while (repeat) {
            System.out.print("Enter the Customer's name: ");
            String name = in.nextLine();

            System.out.print("Enter the Customer's ID: ");
            int id = in.nextInt();
            do {
                for (int i = 0; i < customers.size(); i++) {
                    if (id == customers.get(i).getId()) {
                        System.out.println("The ID is already exist try to enter a new one: ");
                        id = in.nextInt();
                        check_id_Customer = true;
                    } else {
                        check_id_Customer = false;
                    }
                }
            } while (check_id_Customer);

            in.nextLine(); // Consume newline character

            System.out.print("Enter the Customer's address: ");
            String address = in.nextLine();

            System.out.print("Enter the Customer's phone number: ");
            String phone = in.nextLine();

            System.out.print("Enter the Customer's email: ");
            String email = in.nextLine();

            String gender;
            while (true) {
                System.out.print("Enter the Customer's gender (male/female): ");
                gender = in.nextLine().toLowerCase();
                if (gender.equals("male") || gender.equals("female")) {
                    break;
                } else {
                    System.out.println("Invalid gender. Please enter 'male' or 'female'.");
                }
            }
            int projectsOrder = 0;
            System.out.println("the number of projects ordered is 0 for now. ");

            Customers customer = new Customers(name, id, address, phone, email, gender, projectsOrder);
            customers.add(customer);
            System.out.println("Customer added successfully.");

            System.out.print("Do you want to add another Customer? (y/n): ");
            String choice = in.nextLine();
            if (!choice.equalsIgnoreCase("y")) {
                repeat = false;
                display(in);
            }
        }

    }

    private static void addProject(Scanner in) {
        System.out.println("Add Project:");
        System.out.println("1. Design Project");
        System.out.println("2. Programming Project");
        System.out.println("3. Back to the main menu");
        System.out.print("Enter your choice (1-3): ");
        int choice = in.nextInt();

        switch (choice) {
            case 1:
                addDesignProject(in);
                break;
            case 2:
                addProgrammingProject(in);
                break;
            case 3:
                System.out.println("Returning to the main menu...");
                display(in);
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                break;
        }
    }

    private static boolean check_id_Design = false;

    private static void addDesignProject(Scanner in) {
        in.nextLine(); // Consume newline character

        System.out.print("Enter the project type: ");
        String projectType = in.nextLine();

        System.out.print("Enter the project ID: ");
        int projectId = in.nextInt();
        do {
            for (int i = 0; i < projects.size(); i++) {
                if (projectId == projects.get(i).getProjectId()) {
                    System.out.println("The ID is already exist try to enter a new one: ");
                    projectId = in.nextInt();
                    check_id_Design = true;
                } else {
                    check_id_Design = false;
                }
            }
        } while (check_id_Design);

        in.nextLine(); // Consume newline character

        System.out.print("Enter the project date: ");
        String projectDate = in.nextLine();

        System.out.println("Select an engineer for the project:");
        int engineerIndex = selectEngineer(in, 1); // 1 for Design department
        int customerIndex = selectCustomer(in);
        Engineer engineer = engineers.get(engineerIndex);
        Customers customer = customers.get(customerIndex);

        Projects project = new Projects(projectType, projectId, projectDate, 1, engineer, customer);
        projects.add(project);
        customer.increaseProjectsOrder();
        engineer.increaseProjectsOrder();

        System.out.println("Design project added successfully.");
    }

    private static boolean check_id_Programming = false;

    private static void addProgrammingProject(Scanner in) {
        in.nextLine(); // Consume newline character

        System.out.print("Enter the project type: ");
        String projectType = in.nextLine();

        System.out.print("Enter the project ID: ");
        int projectId = in.nextInt();
        do {
            for (int i = 0; i < projects.size(); i++) {
                if (projectId == projects.get(i).getProjectId()) {
                    System.out.println("The ID is already exist try to enter a new one: ");
                    projectId = in.nextInt();
                    check_id_Programming = true;
                } else {
                    check_id_Programming = false;
                }
            }
        } while (check_id_Programming);

        in.nextLine(); // Consume newline character

        System.out.print("Enter the project date: ");
        String projectDate = in.nextLine();

        System.out.println("Select an engineer for the project:");
        int engineerIndex = selectEngineer(in, 2); // 2 for Programming department
        int customerIndex = selectCustomer(in);

        Engineer engineer = engineers.get(engineerIndex);
        Customers customer = customers.get(customerIndex);

        Projects project = new Projects(projectType, projectId, projectDate, 2, engineer, customer);
        projects.add(project);
        customer.increaseProjectsOrder();
        engineer.increaseProjectsOrder();

        System.out.println("Programming project added successfully.");
    }

    private static int selectEngineer(Scanner in, int department) {
        int count = 0;

        System.out.println("Available Engineers:");
        for (Engineer engineer : engineers) {
            if (engineer.getDepartment() == department) {
                System.out.println("ID: " + engineer.getId() + ", Name: " + engineer.getName() + ", Department: " + engineer.getDepartment());
                count++;
            }

        }

        if (count == 0) {
            System.out.println("No engineer available. Please add an engineer first");
            display(in);

            return -1;
        }

        int engineerId;
        boolean isValidId = false;
        do {
            System.out.print("Enter the engineer's ID: ");
            engineerId = in.nextInt();
            in.nextLine(); // Consume newline character

            for (Engineer engineer : engineers) {
                if (engineer.getId() == engineerId && engineer.getDepartment() == department) {
                    isValidId = true;
                    break;
                }
            }

            if (!isValidId) {
                System.out.println("Invalid ID. Please choose a valid ID.");
            }
        } while (!isValidId);

        int index = -1;
        for (int i = 0; i < engineers.size(); i++) {
            Engineer engineer = engineers.get(i);
            if (engineer.getId() == engineerId && engineer.getDepartment() == department) {
                index = i;
                break;
            }
        }

        return index;
    }

    private static int selectCustomer(Scanner in) {
        int count = 0;

        System.out.println("Available Customers:");
        for (Customers customer : customers) {
            System.out.println("ID: " + customer.getId() + ", Name: " + customer.getName());
            count++;
        }

        if (count == 0) {
            System.out.println("No customer available. Please add a customer first.");
            display(in);
            return -1;
        }

        int customerId;
        boolean isValidId = false;
        do {
            System.out.print("Enter the customer's ID: ");
            customerId = in.nextInt();
            in.nextLine(); // Consume newline character

            for (Customers customer : customers) {
                if (customer.getId() == customerId) {
                    isValidId = true;
                    break;
                }
            }

            if (!isValidId) {
                System.out.println("Invalid ID. Please choose a valid ID.");
            }
        } while (!isValidId);

        int index = -1;
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId() == customerId) {
                index = i;
                break;
            }
        }

        return index;
    }

    private static void showEngineers(Scanner in) {
        System.out.println("Show Engineers:");
        System.out.println("1. Design Employees");
        System.out.println("2. Programming Employees");
        System.out.println("3. All Employees");
        System.out.println("4. Back to the main menu");
        System.out.print("Enter your choice (1-4): ");
        int choice = in.nextInt();

        switch (choice) {
            case 1:
                showDesignEngineers();
                break;
            case 2:
                showProgrammingEngineers();
                break;
            case 3:
                showAllEngineers();
                break;
            case 4:
                System.out.println("Returning to the main menu...");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                break;
        }
    }

    private static void showDesignEngineers() {
        System.out.println("Available Engineers at (department 1 -> Design): ");
        boolean found = false; // Flag to track if any engineers are found

        for (int i = 0; i < engineers.size(); i++) {
            Engineer engineer = engineers.get(i);
            if (engineer.getDepartment() == 1) {
                System.out.println("Name: " + engineer.getName() + ", ID: " + engineer.getId() + ", Completed Projects: " + engineer.getCompletedProjects());
                found = true; // Set the flag to true since at least one engineer is found
            }
        }

        if (!found) {
            System.out.println("No engineers found in the Design department.");
        }
    }

    private static void showProgrammingEngineers() {
        System.out.println("Available Engineers at (department 2 -> Programming): ");
        boolean found = false; // Flag to track if any engineers are found

        for (int i = 0; i < engineers.size(); i++) {
            Engineer engineer = engineers.get(i);
            if (engineer.getDepartment() == 2) {
                System.out.println("Name: " + engineer.getName() + ", ID: " + engineer.getId() + ", Completed Projects: " + engineer.getCompletedProjects());
                found = true; // Set the flag to true since at least one engineer is found
            }
        }

        if (!found) {
            System.out.println("No engineers found in the Programming department.");
        }
    }

    private static void showAllEngineers() {
        System.out.println("All Engineers:");
        if (engineers.isEmpty()) {
            System.out.println("No engineers found.");
        } else {
            for (int i = 0; i < engineers.size(); i++) {
                Engineer engineer = engineers.get(i);
                System.out.println("Name: " + engineer.getName() + ", ID: " + engineer.getId() + ", Completed Projects: " + engineer.getCompletedProjects());
            }
        }
    }

    private static void showProjectsForCustomer(Scanner in) {
        int customerIndex = selectCustomer(in);
        if (customerIndex == -1) {
            System.out.println("No customer available with the given index. Please add or choose a customer first.");
            return;
        }

        Customers customer = customers.get(customerIndex);
        System.out.println("Projects for Customer " + customer.getName() + ":");

        for (int i = 0; i < projects.size(); i++) {
            Projects project = projects.get(i);
            if (project.getCustomer().equals(customer)) {
                System.out.println(project);
            }
        }
    }

    private static void ManagerSalary() {
        if (!isManagerAdded) {
            System.out.println("There is no manager");
        } else {
            // Print salary of the manager
            System.out.println("Manager: " + manager.getName() + " - Salary: " + manager.getSalary());
        }
    }

    private static void allEngineerSalaries() {
        if (engineers.isEmpty()) {
            System.out.println("No engineers available. Please add an engineer first.");
        } else {
            // Print salary of engineers
            System.out.println("Engineers Salaries:");
            for (int i = 0; i < engineers.size(); i++) {
                Engineer engineer = engineers.get(i);
                System.out.println("eng." + engineer.getName() + " Salary: " + engineer.getSalary());
            }
        }
    }

    private static void SpecificEngineerSalaries(Scanner in, ArrayList<Engineer> engineers) {
        if (engineers.isEmpty()) {
            System.out.println("No engineers found. Please add engineers to the list.");
            return;
        }
        System.out.println("Available Engineers:");
        for (Engineer engineer : engineers) {
            System.out.println("ID: " + engineer.getId() + ", Name: " + engineer.getName());
        }
        System.out.print("Enter the engineer's ID: ");
        int engineerId;
        try {
            engineerId = in.nextInt();
            in.nextLine(); // Consume the newline character
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid ID.");
            in.nextLine(); // Consume the invalid input
            return;
        }

        boolean engineerExists = false;
        for (Engineer engineer : engineers) {
            if (engineer.getId() == engineerId) {
                engineerExists = true;
                System.out.println("Salary for Engineer " + engineer.getName() + ": " + engineer.getSalary());
                break;
            }
        }

        if (!engineerExists) {
            System.out.println("No engineer found with the specified ID. Please add or choose a valid engineer.");
        }
    }

    private static void showEmployeesSalaries(Scanner in) {
        System.out.println("Show Salaries:");
        System.out.println("1. Manager salary");
        System.out.println("2. Specific Engineer Salary");
        System.out.println("3. All Engineer Salaries");
        System.out.println("4. Back to the main menu");
        System.out.print("Enter your choice (1-4): ");
        int choice = in.nextInt();

        switch (choice) {
            case 1:
                ManagerSalary();
                break;
            case 2:
                SpecificEngineerSalaries(in, engineers);
                break;
            case 3:
                allEngineerSalaries();
                break;
            case 4:
                System.out.println("Returning to the main menu...");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                break;
        }
    }

    private static void deleteProject(Scanner in) {
        boolean repeat = true;
        while (repeat) {
            System.out.println("Available Projects:");
            for (int i = 0; i < projects.size(); i++) {
                Projects project = projects.get(i);
                System.out.println("ID: " + project.getProjectId() + ", project type: " + project.getProjectType());
            }

            System.out.print("Enter the project ID to delete: ");
            int projectId = in.nextInt();
            in.nextLine(); // Consume the newline character

            boolean found = false;

            for (int i = 0; i < projects.size(); i++) {
                Projects project = projects.get(i);
                if (project.getProjectId() == projectId) {
                    // Display information of the project
                    System.out.println("Project Information:");
                    System.out.println("ID: " + project.getProjectId());
                    System.out.println("Type: " + project.getProjectType());
                    System.out.println("Date: " + project.getProjectDate());
                    System.out.println("Department: " + project.getDepartment());
                    System.out.println("Engineer: " + project.getEngineer());
                    System.out.println("Customer: " + project.getCustomer());

                    projects.remove(i);
                    project.getCustomer().decreaseProjectsOrder();
                    project.getEngineer().decreaseProjectsOrder();
                    System.out.println("Project deleted successfully.");
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Project not found.");
                display(in);
            }

            System.out.print("Do you want to delete another project? (y/n): ");
            String choice = in.nextLine();
            if (!choice.equalsIgnoreCase("y")) {
                repeat = false;
            }
        }
    }

    private static void countProjectsForCustomer(Scanner in) {
        int customerIndex = selectCustomer(in);
        Customers customer = customers.get(customerIndex);
        int count = 0;

        for (int i = 0; i < projects.size(); i++) {
            Projects project = projects.get(i);
            if (project.getCustomer() == customer) {
                count++;
            }
        }
        System.out.println("Number of projects for Customer " + customer.getName() + ": " + count);
    }

    private static void saveDataToFile() {
        try {
            FileOutputStream fileOut = new FileOutputStream("data.ser");
            ObjectOutputStream objectOut = new ObjectOutputStream(fileOut);
            objectOut.writeObject(engineers);
            objectOut.writeObject(customers);
            objectOut.writeObject(projects);
            objectOut.writeObject(manager);
            objectOut.writeBoolean(isManagerAdded);
            objectOut.close();
            fileOut.close();
            System.out.println("Data saved to file: data.ser");
        } catch (IOException e) {
            System.out.println("Error occurred while saving data to file: " + e.getMessage());
        }
    }

    private static void readDataFromFile() {
        try {
            FileInputStream fileIn = new FileInputStream("data.ser");
            ObjectInputStream objectIn = new ObjectInputStream(fileIn);
            engineers = (ArrayList<Engineer>) objectIn.readObject();
            customers = (ArrayList<Customers>) objectIn.readObject();
            projects = (ArrayList<Projects>) objectIn.readObject();
            manager = (Manager) objectIn.readObject();
            isManagerAdded = objectIn.readBoolean();
            objectIn.close();
            fileIn.close();
            System.out.println("Data loaded from file: data.ser");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error occurred while loading data from file: " + e.getMessage());
        }
    }
}
