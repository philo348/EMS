# Employee Management System

## Software required

- Java Development Kit (JDK) 21. Java Swing is included with the JDK.
- FlatLaf 3.6 for the light and dark themes.

Add FlatLaf to the project and run the main class `GUI.EMS`.

## How the program works

Log in with username `admin` and password `admin123` to open the dashboard.
The dashboard has three tabs.

| Tab | What you can do |
|---|---|
| Employees (View / Search / Delete) | View employee records and monthly salaries, search by ID or name, and filter by department. Select a row to edit or delete it. |
| Add / Update Employee | Enter the employee's ID, name, age, position, and department. Choose an employment type to see the matching salary fields. |
| Manage Departments | View departments, add a department with an ID and name, or delete an unused department. |

### Monthly salary

| Employee type | Calculation | Example |
|---|---|---|
| Full-time | Basic monthly salary + monthly bonus | 15,000 EGP + 2,000 EGP = 17,000 EGP |
| Part-time | Hourly rate × hours worked that month | 100 EGP/hour × 80 hours = 8,000 EGP |

### Saving records

The program saves changes to `data/employees.ser` and `data/departments.ser`.
On startup, it loads the saved records, including the salary inputs for each employee.

## Main checks

- **Login.** The dashboard opens after the username and password match the demo credentials.
- **Required fields.** The form checks that employee details and salary fields are filled in.
- **Employee ID.** Each ID must be a unique, non-negative integer. The same rule applies when editing an ID.
- **Age.** The program requires a whole number of 18 or older.
- **Salary inputs.** The form reports an error for ordinary nonnumeric text or negative values in salary, bonus, hourly rate, or hours worked.
- **Departments.** Employees must belong to an existing department. Department IDs and names must be unique, ignoring letter case.
- **Updates and deletions.** The user must select a record first. Deletion requires confirmation, and a department can only be deleted once it has no assigned employees.
