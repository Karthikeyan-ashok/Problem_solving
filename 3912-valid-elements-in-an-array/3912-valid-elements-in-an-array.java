class Solution {
    public List<Integer> findValidElements(int[] nums) {
        int l = nums.length;
        boolean[] b = new boolean[l];
        List<Integer> list = new ArrayList<>();

        int max = nums[0];
        b[0] = true;

        for(int i=1;i<l;i++)
        {
            if(nums[i]>max)
            {
                b[i] = true;
                max = nums[i];
            }
        }
        max = nums[l-1];
        b[l-1] = true;

        for(int i=l-1;i>=0;i--)
        {
            if(nums[i] > max)
            {
                b[i] = true;
                max = nums[i];
            }
        }

        for(int i=0;i<l;i++)
        {
            if(b[i])
            {
                list.add(nums[i]);
            }
        }

        return list;
    }
}