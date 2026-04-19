package graphicalUserInterface;

import businessLogic.TaskManagement;
import businessLogic.Utility;
import dataAccess.Serialization;
import dataModel.Employee;
import dataModel.SimpleTask;
import dataModel.Task;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainFrame extends JFrame {

    // NU final -> ca sa putem reasigna la Load
    private TaskManagement taskManagement = new TaskManagement();
    private List<Employee> employees = new ArrayList<>();
    private List<Task> allTasks = new ArrayList<>();

    private final JTextArea outputArea = new JTextArea();

    // Employee
    private final JTextField tfEmpId = new JTextField(5);
    private final JTextField tfEmpName = new JTextField(12);

    // SimpleTask
    private final JTextField tfTaskId = new JTextField(5);
    private final JTextField tfTaskStatus = new JTextField(12);
    private final JTextField tfStartHour = new JTextField(5);
    private final JTextField tfEndHour = new JTextField(5);

    // Assign
    private final JTextField tfAssignEmpId = new JTextField(5);
    private final JTextField tfAssignTaskId = new JTextField(5);

    // Modify / Calculate
    private final JTextField tfModEmpId = new JTextField(5);
    private final JTextField tfModTaskId = new JTextField(5);

    // Fisiere serializare
    private static final String EMP_FILE = "employees.ser";
    private static final String TM_FILE = "taskManagement.ser";
    private static final String TASKS_FILE = "allTasks.ser";

    public MainFrame() {
        setTitle("Task Management - PT A1");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        setLayout(new BorderLayout());
        add(buildControlsPanel(), BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
        add(buildBottomPanel(), BorderLayout.SOUTH);
    }

    private JPanel buildControlsPanel() {
        JPanel panel = new JPanel(new GridLayout(7, 1, 4, 4));

        // 1) Add Employee
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row1.setBorder(BorderFactory.createTitledBorder("1) Add Employee"));
        JButton btnAddEmployee = new JButton("Add Employee");
        btnAddEmployee.addActionListener(e -> addEmployee());
        row1.add(new JLabel("Employee ID:"));
        row1.add(tfEmpId);
        row1.add(new JLabel("Name:"));
        row1.add(tfEmpName);
        row1.add(btnAddEmployee);

        // 2) Add SimpleTask
        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row2.setBorder(BorderFactory.createTitledBorder("2) Add SimpleTask"));
        JButton btnAddSimpleTask = new JButton("Add SimpleTask");
        btnAddSimpleTask.addActionListener(e -> addSimpleTask());
        row2.add(new JLabel("Task ID:"));
        row2.add(tfTaskId);
        row2.add(new JLabel("Status (Completed/Uncompleted):"));
        row2.add(tfTaskStatus);
        row2.add(new JLabel("Start hour:"));
        row2.add(tfStartHour);
        row2.add(new JLabel("End hour:"));
        row2.add(tfEndHour);
        row2.add(btnAddSimpleTask);

        // 3) Assign Task
        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row3.setBorder(BorderFactory.createTitledBorder("3) Assign Task to Employee"));
        JButton btnAssign = new JButton("Assign");
        btnAssign.addActionListener(e -> assignTaskToEmployee());
        row3.add(new JLabel("Employee ID:"));
        row3.add(tfAssignEmpId);
        row3.add(new JLabel("Task ID:"));
        row3.add(tfAssignTaskId);
        row3.add(btnAssign);

        // 4) Modify status
        JPanel row4 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row4.setBorder(BorderFactory.createTitledBorder("4) Modify Task Status"));
        JButton btnModify = new JButton("Modify Status");
        btnModify.addActionListener(e -> modifyTaskStatus());
        row4.add(new JLabel("Employee ID:"));
        row4.add(tfModEmpId);
        row4.add(new JLabel("Task ID:"));
        row4.add(tfModTaskId);
        row4.add(btnModify);

        // 5) Calculate duration + View
        JPanel row5 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row5.setBorder(BorderFactory.createTitledBorder("5) View / Calculate"));
        JButton btnCalcDuration = new JButton("Calculate Work Duration");
        JButton btnView = new JButton("View Employees & Tasks");
        btnCalcDuration.addActionListener(e -> calculateEmployeeWorkDuration());
        btnView.addActionListener(e -> viewEmployeesAndTasks());
        row5.add(btnCalcDuration);
        row5.add(btnView);

        // 6) Utility
        JPanel row6 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row6.setBorder(BorderFactory.createTitledBorder("6) Utility"));
        JButton btnOver40 = new JButton("Employees > 40h");
        btnOver40.addActionListener(e -> runOver40Hours());
        row6.add(btnOver40);

        // 7) Persistence
        JPanel row7 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row7.setBorder(BorderFactory.createTitledBorder("7) Persistence"));
        JButton btnSave = new JButton("Save Data");
        JButton btnLoad = new JButton("Load Data");
        btnSave.addActionListener(e -> saveData());
        btnLoad.addActionListener(e -> loadData());
        row7.add(btnSave);
        row7.add(btnLoad);

        panel.add(row1);
        panel.add(row2);
        panel.add(row3);
        panel.add(row4);
        panel.add(row5);
        panel.add(row6);
        panel.add(row7);

        return panel;
    }

    private JPanel buildBottomPanel() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnClear = new JButton("Clear Output");
        btnClear.addActionListener(e -> outputArea.setText(""));
        p.add(btnClear);
        return p;
    }

    private void addEmployee() {
        try {
            int id = Integer.parseInt(tfEmpId.getText().trim());
            String name = tfEmpName.getText().trim();

            if (name.isEmpty()) {
                log("Numele angajatului nu poate fi gol.");
                return;
            }

            Employee e = new Employee(id, name);
            employees.add(e);
            log("Employee added: id=" + id + ", name=" + name);
        } catch (Exception ex) {
            log("Eroare addEmployee: " + ex.getMessage());
        }
    }

    private void addSimpleTask() {
        try {
            int idTask = Integer.parseInt(tfTaskId.getText().trim());
            String status = tfTaskStatus.getText().trim();
            int start = Integer.parseInt(tfStartHour.getText().trim());
            int end = Integer.parseInt(tfEndHour.getText().trim());

            Task t = new SimpleTask(idTask, status, start, end);
            allTasks.add(t);

            log("SimpleTask added: id=" + idTask + ", status=" + status + ", duration=" + t.estimateDuration());
        } catch (Exception ex) {
            log("Eroare addSimpleTask: " + ex.getMessage());
        }
    }

    private void assignTaskToEmployee() {
        try {
            int empId = Integer.parseInt(tfAssignEmpId.getText().trim());
            int taskId = Integer.parseInt(tfAssignTaskId.getText().trim());

            Task t = findTaskById(taskId);
            if (t == null) {
                log("Task cu id=" + taskId + " nu exista.");
                return;
            }

            taskManagement.assignTaskToEmployee(empId, t);
            log("Assigned task " + taskId + " to employee " + empId);
        } catch (Exception ex) {
            log("Eroare assignTaskToEmployee: " + ex.getMessage());
        }
    }

    private void modifyTaskStatus() {
        try {
            int empId = Integer.parseInt(tfModEmpId.getText().trim());
            int taskId = Integer.parseInt(tfModTaskId.getText().trim());

            taskManagement.modifyTaskStatus(empId, taskId);
            log("Status toggled for task " + taskId + " (employee " + empId + ")");
        } catch (Exception ex) {
            log("Eroare modifyTaskStatus: " + ex.getMessage());
        }
    }

    private void calculateEmployeeWorkDuration() {
        try {
            int empId = Integer.parseInt(tfModEmpId.getText().trim());
            int total = taskManagement.calculateEmployeeWorkDuration(empId);
            log("Work duration (Completed only) for employee " + empId + " = " + total + " hours");
        } catch (Exception ex) {
            log("Eroare calculateEmployeeWorkDuration: " + ex.getMessage());
        }
    }

    private void viewEmployeesAndTasks() {
        log("=== Employees & Tasks ===");
        if (employees.isEmpty()) {
            log("Nu exista angajati.");
            return;
        }

        for (Employee e : employees) {
            log("Employee: id=" + e.getIdEmployee() + ", name=" + e.getName());

            List<Task> tasks = taskManagement.getTasksForEmployee(e.getIdEmployee());
            if (tasks.isEmpty()) {
                log("   (fara task-uri)");
            } else {
                for (Task t : tasks) {
                    log("   Task id=" + t.getIdTask()
                            + ", status=" + t.getStatusTask()
                            + ", estimateDuration=" + t.estimateDuration());
                }
            }
        }
    }

    private void runOver40Hours() {
        try {
            List<String> result = Utility.over40Hours(employees, taskManagement);
            log("Employees with work duration > 40h: " + result);
        } catch (Exception ex) {
            log("Eroare over40Hours: " + ex.getMessage());
        }
    }

    private void saveData() {
        try {
            Serialization.saveObject(employees, EMP_FILE);
            Serialization.saveObject(taskManagement, TM_FILE);
            Serialization.saveObject(allTasks, TASKS_FILE);
            log("Date salvate cu succes.");
        } catch (Exception ex) {
            log("Eroare la salvare: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadData() {
        try {
            Object empObj = Serialization.loadObject(EMP_FILE);
            Object tmObj = Serialization.loadObject(TM_FILE);
            Object tasksObj = Serialization.loadObject(TASKS_FILE);

            if (empObj instanceof List<?>) {
                employees = (List<Employee>) empObj;
            }
            if (tmObj instanceof TaskManagement) {
                taskManagement = (TaskManagement) tmObj;
            }
            if (tasksObj instanceof List<?>) {
                allTasks = (List<Task>) tasksObj;
            }

            log("Date incarcate cu succes.");
        } catch (Exception ex) {
            log("Eroare la incarcare: " + ex.getMessage());
        }
    }

    private Task findTaskById(int taskId) {
        for (Task t : allTasks) {
            if (t.getIdTask() == taskId) {
                return t;
            }
        }
        return null;
    }

    private void log(String msg) {
        outputArea.append(msg + "\n");
    }
}