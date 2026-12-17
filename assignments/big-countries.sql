/**
 * Problem: Big Countries (https://leetcode.com/problems/big-countries/)
 * Approach: A single filter: a country is big if its area is at least 3,000,000 km^2 or its
 *           population is at least 25,000,000, so select the rows that meet either condition.
 * Time: O(n) table scan  Space: O(1) besides the result
 */
# Write your MySQL query statement below
select name, population, area from World where area >= 3000000 or population >= 25000000;