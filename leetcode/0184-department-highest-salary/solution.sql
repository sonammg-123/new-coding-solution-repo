# Write your MySQL query statement below
# Write your MySQL query statement below
SELECT Department.name as Department,
Employee.name as Employee,
Employee.salary as Salary  from Department  join Employee 
on Employee.departmentid = Department.id  
where (Employee.departmentId , Employee.salary) in
(SELECT departmentId , MAX(salary)
from Employee
GROUP BY departmentId);
