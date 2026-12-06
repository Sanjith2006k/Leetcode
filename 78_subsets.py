class Solution:
    def subsets(self, nums: list[int]) -> list[list[int]]:
        res=[]
        def bt(i,cur):
            if(len(nums)==i):
                res.append(cur[:])
                return
            cur.append(nums[i])
            bt(i+1,cur)
            cur.pop()
            bt(i+1,cur)
        bt(0,[])
        return res