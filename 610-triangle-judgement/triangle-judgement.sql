# Write your MySQL query statement below

select x,y,z ,
(case
    when x+y>z and z+x>y and z+y>x then "Yes"
    -- when y+z>=x then "yes"
    -- when x+z<=y then "yes"
    else "No"
end 
) as triangle
from Triangle;
