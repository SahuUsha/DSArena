# Write your MySQL query statement below


select c.contest_id,
   Round( count(c.contest_id)*100.0/(select count(*) from users),2) as percentage
   from Register c join users u on c.user_id = u.user_id
   group by c.contest_id
   order by Round( count(c.contest_id)*100.0/(select count(*) from users),2) Desc, c.contest_id ; 
  