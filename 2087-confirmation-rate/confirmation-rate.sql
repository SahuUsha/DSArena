# Write your MySQL query statement below

select u.user_id ,
 Round (Case 
    when count(c.action)>0 then SUM(c.action="confirmed")*1.0/count(c.action)
    else 0.00
 End ,2)as confirmation_rate
 from Signups u Left JOIN Confirmations c on u.user_id = c.user_id
 group by u.user_id;

