class Solution:
    def twoSum(self, numbers: List[int], target: int) -> List[int]:
        m = {}

        for n in range(len(numbers)):
            e = numbers[n]
            if e in m:
                return [m[e]+1, n+1]
            else:
                compliment = target - e
                m[compliment] = n





# map: (compliment , idx)
# loop thorugh array
#     if it equals an compliment -> return (compliment index, own idx)
#     if not equals -> compute compliment and store in map



