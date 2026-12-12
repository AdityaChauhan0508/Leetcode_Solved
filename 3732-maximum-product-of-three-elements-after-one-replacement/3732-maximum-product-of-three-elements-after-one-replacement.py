class Solution(object):
    def maxProduct(self, nums):
        s = sorted(nums)
        n = len(s)
        R = 100000

        case1 = max(s[n-1] * s[n-2] * s[n-3], s[0] * s[1] * s[n-1])
        case2 = max(s[n-1] * s[n-2] * R, s[0]*s[1] * R, s[0] * s[n-1]*-R)

        return int(max(case1, case2))
        