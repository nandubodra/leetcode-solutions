# Write your MySQL query statement below
SELECT name, bonus
FROM Employee
LEFT JOIN Bonus
ON Employee.empId = bonus.empId
WHERE Bonus.bonus < 1000
OR Bonus.bonus IS NULL;
