class Solution(object):
    def generate(self,arr,n,i,j,s):
        if len(s)==n*2:
            arr.append(s)
            return
        
        if i<n:
            self.generate(arr,n,i+1,j,s+"(")
        
        if j<i:
            self.generate(arr,n,i,j+1,s+")")
        
    def generateParenthesis(self, n):
        arr = []
        self.generate(arr,n,0,0,"")
        return arr
        