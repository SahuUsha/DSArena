# Write your MySQL query statement below

select query_name , 
 Round( Sum(rating/position)/ count(query_name),2) as quality,
 ifnull(Round (
    SUM(case 
    when rating<3 then 1 
    end)*100/count(query_name), 2
 ) ,0)as poor_query_percentage
 from Queries
 group by query_name;