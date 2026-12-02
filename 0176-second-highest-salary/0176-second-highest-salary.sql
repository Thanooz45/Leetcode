# Write your MySQL query statement below
with rankedsal as(
    select salary ,
    DENSE_RANK() over (order by salary desc) as rnk
    from Employee
)
select (
    select distinct salary 
    from rankedsal
    where rnk=2
) as SecondHighestSalary;