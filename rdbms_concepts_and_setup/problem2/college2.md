# College

### Question 1
List Attributes for each; mark the identifer (choose a surrogate PK if no stable natural key exists)

A college has **departments**, each with a unique name. Every **teacher** belongs to exactly one department. Every **course** is taught by exactly one teacher, and a teacher can teach several courses. A course has a unique code, a title and a credit value above zero.

**Students** have a name and a unique email. A student can take many courses, and a course can have many students. Each **enrollment** may get a grade (A, B, C, D or F) once the course is finished. A student is issued one **ID card** with a unique card number and issue date, and no card is shared.

### Question 2
List Attributes for each; mark the identifer (choose a surrogate PK if no stable natural key exists)

1. departments
    - name (unique) PK
2. teacher
    - id (surrogate) PK
    - name
3. course
    - code (unique) PK
    - title 
    - credit value (>0)
4. students
    - id (surrogate) PK 
    - name
    - email (unique)
5. enrollment
    - id (surrogate) PK
    - grade
6. id card
    - card number (unique) PK
    - issue date
