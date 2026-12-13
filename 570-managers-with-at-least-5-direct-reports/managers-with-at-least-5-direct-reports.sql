# Write your MySQL query statement below

select e.name from
Employee e Join Employee m on e.id = m.managerId
group by e.name , e.id having count(m.managerId) >=5