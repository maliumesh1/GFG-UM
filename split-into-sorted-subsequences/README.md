<h2><a href="https://www.geeksforgeeks.org/problems/split-into-subsequences/1">Split into Sorted Subsequences</a></h2><h3>Medium</h3><hr><p><span style="font-size: 18px;">Given an <strong>arr</strong>[] of integers, partition the array into the minimum number of subsequences such that every subsequence is strictly decreasing. </span><span style="font-size: 18px;">Return the minimum number of subsequences required. </span></p><p><span style="font-size: 18px;"><strong>Note:</strong> A subsequence is formed by deleting zero or more elements from the array without changing the relative order of the remaining elements.</span></p><p><span style="font-size: 18px;"><strong>Examples:</strong></span></p><pre><span style="font-size: 18px;"><strong>Input: </strong>arr[] = [3, 5, 1, 2]
<strong>Output: </strong>2<strong>
Explanation: </strong>We can split the array into two subsequences. [3, 1], [5, 2] Both are strictly decreasing subsequence.</span>
</pre><pre><span style="font-size: 18px;"><strong>Input: </strong>arr[] = [3, 3, 3]
<strong>Output: </strong>3<strong>
Explanation: </strong>We need strictly decreasing subsequences so 3 subsequence is required i.e. [3], [3] and [3].</span>
</pre>