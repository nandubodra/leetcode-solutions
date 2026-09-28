# Write your MySQL query statement below
SELECT DISTINCT first.num AS ConsecutiveNums
FROM Logs AS first
JOIN Logs AS second
    ON first.id + 1 = second.id
JOIN Logs AS third
    ON second.id + 1 = third.id
WHERE first.num = second.num
  AND second.num = third.num;