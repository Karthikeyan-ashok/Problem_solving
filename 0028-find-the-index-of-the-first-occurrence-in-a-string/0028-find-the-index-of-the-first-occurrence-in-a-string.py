class Solution(object):
    def strStr(self, haystack, needle):
        
        for i in range(0,len(haystack)-len(needle)+1):
            s = haystack[i:i+len(needle)]
            if s==needle:
                return i
        
        return -1
        