class Solution(object):
    def findDisappearedNumbers(self, nums):
        arr = [0]*(len(nums)+1)

        for i in nums:
            arr[i] = 1

        ans = []

        for i in range(1,len(arr)):
            if arr[i]==0:
                ans.append(i)
        return ans