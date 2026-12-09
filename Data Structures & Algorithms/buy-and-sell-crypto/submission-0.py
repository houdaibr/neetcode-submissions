class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        maxProfits=0
        left=0;
        for right in range(0,len(prices)):
            if prices[right]<prices[left]:
                left=right
            profit=prices[right]-prices[left]
            maxProfits=max(maxProfits,profit)
        return maxProfits
                