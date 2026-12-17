class Solution:
    def lengthOfLastWord(self, s: str) -> int:
        s = s.strip()
        t = s.split(" ")
        
        r = t[-1]
        result = len(r)
        return result

        