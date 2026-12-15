class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        count = {}
        for n in nums: #O(n)
            count[n] = count.get(n, 0) + 1

        h = []
        for n,c in count.items(): #O(nlogn)
            h.append((-c, n))
        heapq.heapify(h)

        output = []
        for _ in range(k):
            neg_c, n = heapq.heappop(h)
            output.append(n)

        return output #(nlogn)

        



# (ID, count)
# put array into max heap
# pop k elements of the heap