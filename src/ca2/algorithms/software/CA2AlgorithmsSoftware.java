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
            return manager.getLevel();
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
        //Assigns a numeric level to the manager's role (job position)
        //'1' is the most senior (Director), 5 is the least (None)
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
           public Ophthalmology(){ super("Ophthalmology");}
    }
    class HospitalExecutiveManagement extends Department{
           public HospitalExecutiveManagement(){ super("Hospital Executive Management");}
    }
    

    //=======================
    //MENU OPTIONS
    //=======================
    //Enum required by the brief so the menu is structured and easy to extend.
    enum menuOption { SORT, SEARCH, ADD_RECORD, CREATE_BINARY_TREE, EXIT}


    //==================
    //TREE NODE
    //==================
    class treeNode{
        Employee employee;              //The employee stored at this node
        treeNode left;                  //Left child (lower hierarchy level or same level, and alphabetically earlier name)
        treeNode right;                 //Right child (higher hierarchy level or same level, and alphabetically later name)
        
        public treeNode(Employee employee){
            this.employee = employee;
        }
    }
    //=========================
    //BINARY TREE RECURSIVE
    //=========================
    class employeeTree{
        treeNode root;              //The starting point of the tree
        
        //LEVEL-ORDER INSERTION
        //Fills the tree level by level, from left to right
        void insertBFS(Employee e){
            treeNode node = new treeNode(e);
            //if the tree is empty, the new node becomes the root
            if (root == null){
                root = node;
                return;
            }
            //Queue is used to keep track of nodes level by level (FIFO)
            Queue<treeNode> queue = new LinkedList<>();
            queue.add(root);
            
            while (!queue.isEmpty()) {
                treeNode current = queue.remove();
                //Check the left child first
                if (current.left == null){
                    current.left = node;
                    return;
                } else {
                    //If occupied, add to queue to check its children later
                    queue.add(current.left);
                }
                //Then check the right child
                if (current.right == null) {
                    current.right = node;
                    return;
                } else {
                    //If occupide, add to queue
                    queue.add(current.right);
                }                    
            }
        }
        
        //-------------------------
        //HEIGHT - number of levels in the tree 
        //-------------------------
        int getHeight() {
            return heightEmployee(root);
        }
        //Recursive method to calculate the height
        int heightEmployee(treeNode node) {
            if (node == null) {   //HEIGHT OF AN EMPTY TREE IS 0
                return 0;
            }
            //RECURSIVE METHOD: get the height of both sides
            int leftHeight = heightEmployee(node.left);
            int rightHeight = heightEmployee(node.right);
            
            //Return the taller side + 1 
            if (leftHeight > rightHeight){
                return leftHeight + 1;
            } else {
                return rightHeight + 1;
            }
        }
        
        //NODE COUNT - total employee stored
        int countNode(){
            return countEmployee(root);
        }
        //countEmployee - Recursive method to count all nodes
        int countEmployee(treeNode node) {
            if (node == null){   //if there is no node, count is 0
                return 0;
            } else {
                return 1 + countEmployee(node.left) + countEmployee(node.right);
                //'1'(current node) + all nodes on the left + all nodes on the right
            }
        }
        //---------------------------------------
        //LEVEL-ORDER TRAVERSAL
        //Prints all nodes level by level using a queue (so we visit nodes in arrival order FIFO)
        void printLevelOrder() {
            if (root == null) {
                System.out.println("Tree is empty.");
                return;
            }
            
            Queue<treeNode> queue = new LinkedList<>();
            queue.add(root);
            int level = 1;
            
            while (!queue.isEmpty()) {
                int size = queue.size(); //Get the number of nodes at the current level
                System.out.println("\n---- Level " + level + " ----");
                
                //Process all nodes at the current level
                for (int i = 0; i < size; i++) {
                    treeNode node = queue.remove();
                    
                    System.out.println(
                            node.employee.name 
                            + " | " + node.employee.getType() 
                            + " | Manager: " + node.employee.manager.role
                            + " | Hierarchy Level: " + node.employee.getHierarchyLevel()
                            + " | Department: " + node.employee.department.name);
                    
                    //Add children to the queue for the next level
                    if (node.left != null) {
                        queue.add(node.left);
                    }
                    if (node.right != null) {
                        queue.add(node.right);
                    }
                }
                level++; 
            }
        }
    }

     
    //****************************
    // MAIN PROGRAM
    //****************************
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
       
        loadData(); //load data from file (or generate if missing) before showing the menu
        do{ //Main loop keeps the program running until the user chooses Exit ('5')
            showMenu();
            option = myScan.nextLine().trim();
            executeOption(option);
        } while (!option.equals("5"));      // LOOP EXITS WHEN USER TYPES "5"   
    }
    
    //****************************
    //LOAD DATA - reads database_hospital.txt into employeeList
    //****************************
    static void loadData(){
        File file = new File(database);  //Creates a File object named "file" that represents the database_hospital.txt file
        
        if (!file.exists()){    //If the file does not exist, generate random data and save it 
            System.out.println("File '"+ database + "' not found.");
            System.out.println("Generating random data...");
            generateData();
            saveData();
            return;
        }
                
        try{
            Scanner reader = new Scanner(file);
            
            while (reader.hasNextLine()){
                String line = reader.nextLine().trim(); //Scanner reading line
                if (line.isEmpty()){                //Skip blank lines
                    continue;
                }
                //Split the line by commas
                String[] parts = line.split(",");   //"," includes with spaces or not  (x,y / x, y / x , y)
                if (parts.length == 4){                 //Format: name, type, manager, department
                    String nameString       = parts[0].trim();
                    String typeString       = parts[1].trim();
                    String mgrString        = parts[2].trim();
                    String deptString       = parts[3].trim();
                    
                    //Convert strings into the correct Manager / Department / Employee subclass
                    Manager m    = createManager(mgrString);
                    Department d = createDepartment(deptString);
                    Employee e   = createEmployee(nameString, typeString, m, d);
                    
                    if (e != null) {
                        employeeList.add(e);  //Only add the employee if it was created successfully
                    }
                }
            }
            reader.close();
            
            System.out.println("File '" + database + "' loaded successfully.");
            System.out.println("Total records: " + employeeList.size());
            
        } catch (FileNotFoundException e){
            System.out.println("Error reading file.");
        }
    }
    
    //***************************************
    // FILE IS MISSING
    // GENERATE RANDOM DATA
    //***************************************
    static void generateData(){
        String[] nameGen = {
    "Jessica Collins", "Harry Mitchell", "Emily Cooper", "Benjamin Reed", "Charlotte Evans",
    "Daniel Stewart", "Oliver Bennett", "Lily Foster", "Ethan Bailey", "George Harris",
    "Ava Bennett", "Sophie Turner", "Jack Richardson", "Isabella Parker", "James Walker", 
    "Alexander Campbell", "Grace Morgan", "Lucas Wood", "Amelia Clarke", "Henry Kelly", 
    "William Hughes", "Mia Phillips", "Thomas Edwards", "Olivia Morris", "Ella Price"
        };
        String[] typeGen = {"Receptionist", "Doctor", "Nurse"};
        String[] managerGen = {"Hospital Director", "Department Manager", "Assistant Manager", "Team Leader", "None"};
        String[] departmentGen = {"Emergency", "Surgery", "Ophthalmology", "Hospital Executive Management"};
    
    Random r = new Random();
    for (int i=0; i < 25; i++){  //Loop 25 times to create 25 random records
        String nameString = nameGen[r.nextInt(nameGen.length)];
        String typeString = typeGen[r.nextInt(typeGen.length)];
        String managerString  = managerGen[r.nextInt(managerGen.length)];
        String deptString = departmentGen[r.nextInt(departmentGen.length)];
        
        employeeList.add(createEmployee(nameString, typeString, createManager(managerString), createDepartment(deptString)));
    }
        System.out.println("Generated " + employeeList.size() + " random records.");
    }
    
    //***************************************
    //FACTORY METHODS - Create objects based on String
    //***************************************
    static Manager createManager(String managerString){
        if (managerString.equalsIgnoreCase("Hospital Director")){
            return new HospitalDirector();
        } else if (managerString.equalsIgnoreCase("Department Manager")){
            return new DepartmentManager();            
        } else if (managerString.equalsIgnoreCase("Assistant Manager")){
            return new AssistantManager();            
        } else if (managerString.equalsIgnoreCase("Team Leader")){
            return new TeamLeader();            
        } else {
            return new NoManager();   //Default fallback
        }
    }
    
    static Department createDepartment(String deptString){
        if (deptString.equalsIgnoreCase("Emergency")) {
            return new Emergency();
        } else if (deptString.equalsIgnoreCase("Surgery")) {
            return new Surgery();
        } else if (deptString.equalsIgnoreCase("Ophthalmology")){
            return new Ophthalmology();
        } else if (deptString.equalsIgnoreCase("Hospital Executive Management")){
            return new HospitalExecutiveManagement();
        } else {
            return null;   //Invalid department
        }
    }
    
    static Employee createEmployee(String nameString, String typeString, Manager m, Department d){
        if (d == null){      //Cannot create data without a valid department
            return null;
        }
        if (typeString.equalsIgnoreCase("Doctor")) {
            return new Doctor(nameString, m, d);
        } else if (typeString.equalsIgnoreCase("Nurse")) {
            return new Nurse(nameString, m, d);
        } else if (typeString.equalsIgnoreCase("Receptionist")){
            return new Receptionist(nameString, m, d);
        } else {
            return null; //Invalid employee type
        }
    }

    //***************************************
    // SAVE DATA - writes employeeList back to database_hospital.txt
    //***************************************
    static void saveData(){
        try{
            PrintWriter writer = new PrintWriter(new FileWriter(database));
        
            for (int i = 0; i < employeeList.size(); i++){
                Employee e = employeeList.get(i);
                //Write the employee data separated by commas
                writer.println(
                        e.name + ", "
                        + e.getType() + ", " 
                        + e.manager.role + ", " 
                        + e.department.name);
            }
            writer.close();
        } catch (IOException e){
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
    
    //***************************************
    // DISPLAYS MENU 
    //***************************************
    private static void showMenu(){
        System.out.println("\n=== HOSPITAL MANAGMENT SYSTEM ===");
        System.out.println("===================================");
        for (int i = 0; i < menuOption.values().length; i++){
            System.out.println((i+1) + " " + menuOption.values()[i]);
        }
        System.out.println("===================================");
        System.out.print("Select an option from 1 to 5: ");
    }
    //Redirects the user to the correct method based on their choice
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
                    System.out.print("Please enter a number from 1 to 5.");
                    break;
                }       
            }   
        } catch(Exception e){
            System.out.println("\nError: " + e.getMessage());
        }
    }
    
    //*********************
    //VALIDATORS
    //Validates the search input. Trims spaces and checks if it's empty.
    static String validSearchName(String input){ 
        input = input.trim().replaceAll("\\s+", " ");  //Collapses multiple spaces into one
        if (input.isEmpty()) {
            return null;
        }
        return input;
    }
    //Validates the new name input. Ensures it has at least two words
    static String validName(String input){     
        input = input.trim().replaceAll("\\s+", " ");
        if (!input.contains(" ")) {    //Must contain a space.
            return null;
        }
        return input;
    }
    
    //*********************
    //SORT - CONTROLLER
    //*********************
    static void sortName(){
        if (employeeList.isEmpty()){             //verify if the list is empty
            System.out.println("No employee records to sort.");
            return;                             //back to menu
        }
        
        //Replace list with its sorted copy
        employeeList = mergeSort(employeeList);        
        
        System.out.println("\n First 20 names sorted: ");
        int limit = 20;
        if (employeeList.size() < 20){
            limit = employeeList.size(); //If less than 20, just show all
        }
        //Print each name with its position (Sorted list)
        for (int i = 0; i < limit; i++){
            System.out.println((i + 1) + ". " + employeeList.get(i).name);
        } 
        System.out.println("Total: " + employeeList.size());
    }
    
    //DIVIDE: split list in half, and sort each half recursively (alphabetically)
    static List<Employee> mergeSort(List<Employee> list){   
        if (list.size() <= 1){
            return list;          //'0' or '1' element is already sorted.
        }
        
        int mid = list.size() / 2;        //Find the middle index and split the list
        List<Employee> left = new ArrayList<>();
        List<Employee> right = new ArrayList<>();
        
        for (int i = 0; i < mid; i++){                  //First half
            left.add(list.get(i));
        }
        for (int i = mid; i < list.size(); i++){        //Second half
            right.add(list.get(i));
        }
        //Recursively sort each half
        left = mergeSort(left);
        right = mergeSort(right);
        return merge(left, right);     //Merge the two sorted halves
    }
    
    //MERGE two sorted halves into one sorted list (result)
    static List<Employee> merge(List<Employee> left, List<Employee> right){
        List<Employee> result = new ArrayList<>();
        int i = 0; //Pointer for left list
        int j = 0; //Pointer for right list
        
        //Compare elements and add the smaller one to the result
        while (i < left.size() && j < right.size()){
            if (left.get(i).name.compareToIgnoreCase(right.get(j).name) <= 0){
                result.add(left.get(i)); 
                i++;
            } else {
                result.add(right.get(j)); 
                j++;
            }
        }
        //If one list runs out, copy the remaining elements of the other list
        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }
        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }
        return result;
    }
    
    //*********************
    //SEARCH - recursive binary search
    //*********************
    static void searchName(){
        if (employeeList.isEmpty()){
            System.out.println("No employee records to search.");
            return;
        }
        
        //BINARY SEARCH REQUIRES SORTED DATA
        employeeList = mergeSort(employeeList);
        
        //Loop until a valid "name" is entered
        String target = "";
        while (true) {
            System.out.print("Enter name to search (First and last name): ");
            String input = myScan.nextLine();
            target = validSearchName(input);
            
            if (target == null || !target.contains(" ")) {
                System.out.println("Invalid input. Remember... First and Last name.");
                System.out.println("Try again.");
                continue;
            } else {
                break;
            }
        }
        //Call the recursive search method
        int index = binarySearch(employeeList, 0, employeeList.size() - 1, target);
        
        if (index >= 0) {  //if index >= 0, the employee was found
            Employee e = employeeList.get(index);
            System.out.println("\n------ Record Found -------");
            System.out.println("Name: "             + e.name);
            System.out.println("Type: "             + e.getType());
            System.out.println("Manager: "          + e.manager.role);
            System.out.println("Hierarchy level: "  + e.getHierarchyLevel());
            System.out.println("Department: "       + e.department.name);
        } else {
            System.out.println("No Record found for: " + target);
        }
    }
    //RECURSIVE BINARY SEARCH
    static int binarySearch(List<Employee> list, int low, int high, String target){
        if (low > high) { //Target not found
            return -1;
        }
        //Find the middle point
        int mid = low + (high - low) / 2;
        int compare = list.get(mid).name.compareToIgnoreCase(target);
        
        if (compare == 0){                  //Found
            return mid;
        } else if (compare < 0) {            //Search right half, because target is larger
            return binarySearch(list, mid + 1, high, target);
        } else {                                //Search left half, because target is smaller
            return binarySearch(list, low, mid - 1, target);
        }
    }
    
    //ADD RECORD
    static void addRecord(){
        //1º Input and validate 'Name'
        String name = "";
        while (true) {
            System.out.println("Enter employee full name (first and last name): ");
            String input = myScan.nextLine();
                
            if (input.isBlank()) {
                System.out.println("Name cannot be empty. Try again.");
                continue;
            }
            
            name = validName(input); 
            if (name == null){
                System.out.println("Please enter a correct name (First and Last name):");
                System.out.println("e.g. 'John Wick'");
                continue;
            } else {
                break;
            }
        }
        //2º Input and validate Employee "Type"
        String empType = "";
        while (empType.isEmpty()) {
            System.out.println("Enter Employee type:");
            System.out.println("1. Doctor");
            System.out.println("2. Nurse");
            System.out.println("3. Receptionist");
            System.out.print("Select a number (1-3): ");
        
            String c = myScan.nextLine().trim();
            
            if (c.equals("1")) { 
                empType = "Doctor";
            } else if (c.equals("2")){
                empType = "Nurse";
            } else if (c.equals("3")) {
                empType = "Receptionist";
            } else {
                System.out.println("Invalid choice.");
            }
        }
    
        //3º Input and validate "Manager"
        Manager manager = null;
        while (manager == null) {
            System.out.println("Enter Employee position:");
            System.out.println("1. Hospital Director");
            System.out.println("2. Department Manager");
            System.out.println("3. Assistant Manager");
            System.out.println("4. Team Leader");
            System.out.println("5. None");
            System.out.println("Select position (1-5): ");

            String c = myScan.nextLine().trim();
            
            if (c.equals("1")) { 
                manager = new HospitalDirector();
            } else if (c.equals("2")){
                manager = new DepartmentManager();
            } else if (c.equals("3")) {
                manager = new AssistantManager();
            } else if (c.equals("4")) {
                manager = new TeamLeader();
            } else if (c.equals("5")) {
                manager = new NoManager();
            } else {
                System.out.println("Invalid choice. Only number.");
            }
        }
        
        //4º Input and validate "Department"
        Department dept = null;
        while (dept == null) {
            System.out.println("Enter Department:");
            System.out.println("1. Emergency");
            System.out.println("2. Surgery");
            System.out.println("3. Ophthalmology");
            System.out.println("4. Hospital Executive Management");
            System.out.println("Select Department (1-4): ");

            String c = myScan.nextLine().trim();
            
            if (c.equals("1")) { 
                dept = new Emergency();
            } else if (c.equals("2")){
                dept = new Surgery();
            } else if (c.equals("3")) {
                dept = new Ophthalmology();
            } else if (c.equals("4")) {
                dept = new HospitalExecutiveManagement();
            } else {
                System.out.println("Invalid choice. Only number.");
            }
        }
        
        //5º Create the employee, add to list and save
        Employee e = createEmployee(name, empType, manager, dept);
        employeeList.add(e);
        saveData();
                
        //Prinf confirmation to the user
        System.out.println("\nEmployee added successfully.");
        System.out.println("Name: " + name);
        System.out.println("Type: " + empType);
        System.out.println("Manager: " + e.manager.role);
        System.out.println("Hierarchy Level: " + e.getHierarchyLevel());
        System.out.println("Department: " + e.department.name);
        System.out.println("Total: " + employeeList.size());
    }
    
    //CREATE BINARY TREE
    static void createTree(){
        //1. Check if there are 20 employee records
        if (employeeList.size() < 20) {
            System.out.println("Error: At least 20 employee records are required.");
            System.out.println("Current Records: " + employeeList.size());
            return;
        }
        
        //2. Pre-sort the list by hierarchy level (1 - 5) and then by name
        List<Employee> hierarchySorted = mergeSortByHierarchy(employeeList);
        
        //3. Build a new tree object for insertion 
        tree = new employeeTree();
        
        //4. Inserts employee records one by one
        for (int i = 0; i < hierarchySorted.size(); i++){
            tree.insertBFS(hierarchySorted.get(i));
        }
        
        //5. Display the tree  
        //Divides employee by level; Display the tree height; Displays the total nodes.
        System.out.println("\n==== HOSPITAL EMPLOYEE HIERARCHY =====");
        tree.printLevelOrder();
        
        System.out.println("\nTree Height: " + tree.getHeight());
        System.out.println("Total Nodes: " + tree.countNode());
    }
    
    //MERGE SORT BY (HIERARCHY LEVEL, NAME)
    //Similar to the alphabetical merge sort, but uses a custom comparison
    static List<Employee> mergeSortByHierarchy(List<Employee> list){
        if (list.size() <= 1){
            return list;
        }
            
        int mid = list.size() / 2;
        List<Employee> left = new ArrayList<>();
        List<Employee> right = new ArrayList<>();
        
        for (int i = 0; i < mid; i++){
            left.add(list.get(i));
        }
        for (int i = mid; i < list.size(); i++){
            right.add(list.get(i));
        }          
        left = mergeSortByHierarchy(left);
        right = mergeSortByHierarchy(right);
        return mergeByHierarchy(left, right);
    }
    //Merge two lists, prioritizing hierarchy level first, then alphabetical Name
    static List<Employee> mergeByHierarchy(List<Employee> left, List<Employee> right){
        List<Employee> result = new ArrayList<>();
        int i = 0;
        int j = 0;
        
        //
        while (i < left.size() && j < right.size()){
            Employee a = left.get(i);
            Employee b = right.get(j);
            //Compare by hierarchy level
            if (a.getHierarchyLevel() < b.getHierarchyLevel()){
                result.add(a); 
                i++;
            } else if (a.getHierarchyLevel() > b.getHierarchyLevel()) {
                result.add(b); 
                j++;
            } else {  
                //If level are equal, comapre by name alphabetically
                if (a.name.compareToIgnoreCase(b.name) <= 0) {
                    result.add(a); 
                    i++;
                } else {
                    result.add(b); 
                    j++;
                }
            }
        }
        //Copy any remainding elements
        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }
        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }
        return result;
    }
    }
