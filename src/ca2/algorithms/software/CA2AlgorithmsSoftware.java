/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ca2.algorithms.software;
import java.io.*;       //Calls File, PrintWriter
import java.util.*;     //Calls Scanner, List, ArrayList, Random, Queue

/**
 *
 * @author alvar
 */

    //****************************
    //PARENT 1: EMPLOYEE
    //****************************
    class Employee{
        String name;                  //Employee's name
        Manager manager;              //Reference to Employee's manager
        Department department;        //Reference to the Employee's department 
        
        //Constructor - receives name, manager, department and stores them
        public Employee(String name, Manager manager, Department department){ 
            this.name = name;
            this.manager = manager;
            this.department = department;
        }
        //Returns the type of employee, overridden by each subclass
        public String getType(){
            return "Employee";
        }
        
        //Computes the hierarchy level from the manager's level.
        //Lower number = higher seniority.
        public int getHierarchyLevel(){
            return manager.getLevel(); //*************
        }
    }
    
    //CHILD EMPLOYEE
    //Extends inherits from another class (Parent)
    //Super accesses and modifies values from the parent class
    //getType(): The Son Class overrides the Parent Class version ("Employee")
    //For instance, now Doctor.getType() returns "Doctor" instead of "Employee". (Polymorphism)
    class Doctor extends Employee {
        public Doctor(String name, Manager m, Department d){ super(name, m, d);}
        public String getType(){ return "Doctor";}
    }
    class Nurse extends Employee{        
        public Nurse(String name, Manager m, Department d){ super(name, m, d);}
        public String getType(){return "Nurse";}
    }
    class Receptionist extends Employee{
        public Receptionist(String name, Manager m, Department d){ super(name, m, d);}
        public String getType(){return "Receptionist";}
    }
    
    //****************************
    //PARENT 2: MANAGER
    //****************************
    class Manager{
        String role;
        public Manager(String role){ 
            this.role=role;
        }
        
        public int getLevel(){
            if (role.equalsIgnoreCase("Hospital Director")) {
                return 1;
            } else if (role.equalsIgnoreCase("Department Manager")) {
                return 2;
            } else if (role.equalsIgnoreCase("Assistant Manager")) {
                return 3;
            } else if (role.equalsIgnoreCase("Team Leader")) {
                return 4;
            } else {
                return 5;   //None.
            }
        }
    }
   
    //CHILD MANAGER
    class HospitalDirector extends Manager{
        public HospitalDirector() { super("Hospital Director");}
    }
    class DepartmentManager extends Manager{ 
        public DepartmentManager() { super("Department Manager");}
    }
    class AssistantManager extends Manager{ 
        public AssistantManager() { super("Assistant Manager");}
    }
    class TeamLeader extends Manager{
           public TeamLeader() { super("Team Leader");}
    }
    class NoManager extends Manager {
        public NoManager() { super("None");}
    }

    //****************************
    //PARENT 3: DEPARTMENT
    //****************************
    class Department{
        String name;
        public Department(String name){
            this.name=name;
        }
    }
    
    //CHILD DEPARTMENT
    class Emergency extends Department{
        public Emergency() { super("Emergency");}
    }
    class Surgery extends Department{ 
        public Surgery() { super("Surgery");}
    }
    class Ophthalmology extends Department{
           public Ophthalmology(){ super("Ophtalmology");}
    }
    class HospitalExecutiveManagement extends Department{
           public HospitalExecutiveManagement(){ super("Hospital Executive Management");}
    }
    

    //=======================
    //MENU OPTIONS
    //=======================
    enum menuOption { SORT, SEARCH, ADD_RECORD, CREATE_BINARY_TREE, EXIT}
    
    //==================
    //TREE NODE
    //==================
    class treeNode{
        Employee employee;
        treeNode left;
        treeNode right;
        
        public treeNode(Employee employee){
            this.employee = employee;
        }
    }
    
    //=========================
    //BINARY SEARCH RECURSIVE
    //=========================
    class employeeTree{
        treeNode root;
    }

     
    
    public class CA2AlgorithmsSoftware {
        //Static so all methods in the class can access them
        static Scanner myScan = new Scanner(System.in);    //The keyboard reader, reads what the user types
        static List<Employee> employeeList = new ArrayList<>();  //Create a list that Stores Emloyees objects in memory
        static String database = "database_hospital.txt";   //Create variable that stores the name of the database file
        static employeeTree tree = new employeeTree();     //Creates an employeeTree object that represents the binary tree 

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String option;
       
        loadData(); 
        do{
            showMenu();
            option = myScan.nextLine().trim();
            executeOption(option);
        } while (!option.equals("5"));
        
    }
    
    
    //===========================================
    //LOAD DATA - reads database_hospital.txt into employeeList
    //===========================================
    static void loadData(){
        File file = new File(database);  //Creates a File object named "file" that represents the database_hospital.txt file
        
        if (!file.exists()){
            System.out.println("File '"+ database + "' not found.");
            System.out.println("Generating random data...");
            return;
        }
                
        try{
            Scanner reader = new Scanner(file);
            
            while (reader.hasNextLine()){
                String line = reader.nextLine().trim();
                if (line.isEmpty()){
                    continue;
                }
                        
                String[] parts = line.split(", ");
                if (parts.length == 4){
                    String name = parts[0].trim();
                    String employeeString = parts[1].trim();
                    String roleString = parts[2].trim();
                    String deptString = parts[3].trim();
                    
                    //Convert strings into the correct Manager / Department / Employee subclass
                    
//                    employeeList.add(new Employee(name, m, d));
                }
            }
            reader.close();
            System.out.println("File '" + database + "' loaded successfully.");
            System.out.println("Total records: " + employeeList.size());
        } catch (FileNotFoundException e){
            System.out.println("File '" + database + "' not found.");
            System.out.println("Starting with empty list.");
        }
    }
    
    private static void showMenu(){
        System.out.println("\n=== HOSPITAL MANAGMENT SYSTEM ===");
        System.out.println("===================================");
        for (int i = 0; i < menuOption.values().length; i++){
            System.out.println((i+1) + " - " + menuOption.values()[i]);
        }
        System.out.println("===================================");
        System.out.print("Select an option from 1 to 5: ");
    }
    private static void executeOption(String option){
        try {
            switch (option){
                case "1" -> {
                    sortName();
                    break;
                }
                case "2" -> {
                    searchName();
                    break;
                }
                case "3" -> {
                    addRecord();
                    break;
                }
                case "4" -> { 
                    createTree();
                    break;
                }
                case "5" -> {
                    System.out.println("\nGoodbye!");
                    return;
                }
                default -> {
                    System.out.println("Invalid input.");
                    System.out.print("Please enter a number (1-5): ");
                    break;
                }       
            }   
        } catch(Exception e){
            System.out.println("\nError: " + e.getMessage());
        }
    }
    
    
    //ALGORITHMS METHODS
    
    //SORT
    static void sortName(){
    }
   
    //SEARCH
    static void searchName(){
        
    }
    
    //ADD RECORD
    static void addRecord(){
        
    }
    
    //CREATE BINARY TREE
    static void createTree(){
        
    }
    }
    

