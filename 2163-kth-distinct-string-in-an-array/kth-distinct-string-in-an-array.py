class Solution(object):
    def kthDistinct(self, arr, k):
        """
        :type arr: List[str]
        :type k: int
        :rtype: str
        """
        co=0
        for val in arr:
            if arr.count(val)==1:
                co+=1
            if(co==k):
                return val
        return ""