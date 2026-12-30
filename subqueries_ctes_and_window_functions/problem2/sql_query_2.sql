--Find the second-highest salary using a subquery.
SELECT name, salary AS second_highest
FROM employees 
WHERE salary = (
    SELECT MAX(salary) 
    FROM employees
    WHERE salary < (SELECT MAX(salary) FROM employees)
    )
ORDER BY name;