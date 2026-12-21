class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        n = len(nums)
        a = { }
        for i in range(n):
            diff = target - nums[i]
            if diff in a:
                return [a[diff],i]
            else:
                a[nums[i]] = i
                
            


        