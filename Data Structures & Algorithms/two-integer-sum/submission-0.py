class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        seen={}
        for i in range(0,len(nums)):
             diff=target-nums[i]
             if diff in seen.keys():
                return [seen.get(diff),i]
             seen[nums[i]]=i