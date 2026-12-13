# Write your MySQL query statement below

select DATE_FORMAT(trans_date, '%Y-%m') as month,
country, count(state) as trans_count,
ifnull(sum( case when state="approved" then 1 end),0) as approved_count,
sum(amount) as trans_total_amount,
ifnull(sum(case when state="approved" then amount end),0) as approved_total_amount
from Transactions
group by DATE_FORMAT(trans_date, '%Y-%m') , country;