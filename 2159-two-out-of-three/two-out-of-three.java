class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        HashSet<Integer> set3 = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        HashSet<Integer> result = new HashSet<>();

        for (int i = 0; i < nums1.length; i++) {
            set1.add(nums1[i]);
        }

        for (int i = 0; i < nums2.length; i++) {
            set2.add(nums2[i]);
        }

        for (int i = 0; i < nums3.length; i++) {
            set3.add(nums3[i]);
        }

        for (int i = 0; i < nums1.length; i++) {
            int x = nums1[i];
            if (set2.contains(x) || set3.contains(x)) {
                result.add(x);
            }
        }

        for (int i = 0; i < nums2.length; i++) {
            int x = nums2[i];
            if (set1.contains(x) || set3.contains(x)) {
                result.add(x);
            }
        }

        for (int i = 0; i < nums3.length; i++) {
            int x = nums3[i];
            if (set1.contains(x) || set2.contains(x)) {
                result.add(x);
            }
        }
        
        list.addAll(result);
        return list;
    }
}