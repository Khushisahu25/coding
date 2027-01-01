# Number Of Burgers With No Waste Of Ingredients

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Medium |
| **Language** | java |
| **Solved On** | January 1, 2027 |
| **Link** | [View Problem](https://leetcode.com/problems/number-of-burgers-with-no-waste-of-ingredients/) |
| **Runtime** | 2 ms |
| **Memory** | 44 MB |

##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: Easy java to understand beats 100%
**Author**: [@vkshnlucky](https://leetcode.com/vkshnlucky/)
**Upvotes**: 8 👍
**Link**: [View Original Post](https://leetcode.com/problems/number-of-burgers-with-no-waste-of-ingredients/solutions/441434/)

---

```
class Solution {
    public List<Integer> numOfBurgers(int t, int c) {
        List<Integer> ret = new ArrayList<>();
        if(t%2!=0||((t/2)>2*c)||c>(t/2))return ret;
        ret.add((t/2-c));
        ret.add((2*c-t/2));
        return ret;
    }
}
```
![image](https://assets.leetcode.com/users/vshnlucky/image_1575176370.png)


</details>
