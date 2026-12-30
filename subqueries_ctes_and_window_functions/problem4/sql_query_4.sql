-- Rank employees by salary within each department.
SELECT d.name AS dept, e.name, e.salary,
    RANK() OVER (PARTITION BY e.dept_id ORDER BY e.salary DESC) AS rank_in_dept
FROM employees e 
JOIN departments d USING (dept_id)
ORDER BY e.dept_id, rank_in_dept, e.name;