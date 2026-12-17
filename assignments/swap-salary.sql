/**
 * Problem: Swap Salary (https://leetcode.com/problems/swap-salary/)
 * Approach: A single UPDATE with a CASE expression swaps 'm' and 'f' in place for every row,
 *           without a temporary table.
 * Time: O(n)  Space: O(1)
 */
# Write your MySQL query statement below
update Salary 
set sex = case 
when sex='m' then 'f'
when sex='f' then 'm'
end;