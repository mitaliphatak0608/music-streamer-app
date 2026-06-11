USE employee_db;
CREATE TABLE employee (
    empId INT PRIMARY KEY,
    name VARCHAR(100),
    department VARCHAR(50),
    salary DOUBLE,
    bonus DOUBLE
);
SELECT * FROM employee;
