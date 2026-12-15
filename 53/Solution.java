class Solution {
    public int maxSubArray(int[] nums) {
        return maxSubArrayHelper(nums, 0, nums.length - 1);
    }

    private int maxSubArrayHelper(int[] nums, int left, int right) {
        // BASE CASE: Tek eleman kaldığında maksimum alt dizi kendisidir
        if (left == right) {
            return nums[left];
        }

        int mid = left + (right - left) / 2;

        // CONQUER: Sol ve sağ parçaların kendi içlerindeki maksimum alt dizileri bul
        int leftMax = maxSubArrayHelper(nums, left, mid);
        int rightMax = maxSubArrayHelper(nums, mid + 1, right);

        // COMBINE: mid noktasından geçip iki yakayı birleştiren köprü alt diziyi hesapla
        int crossMax = maxCrossSum(nums, left, mid, right);

        // Üç ihtimal arasından en büyüğünü yukarıya döndür
        return Math.max(Math.max(leftMax, rightMax), crossMax);
    }

    private int maxCrossSum(int[] nums, int left, int mid, int right) {
        // 1. SOLA DOĞRU TARAMA (mid'den left'e)
        int leftSum = 0;
        int maxLeftSum = Integer.MIN_VALUE;
        for (int i = mid; i >= left; i--) {
            leftSum += nums[i];
            if (leftSum > maxLeftSum) {
                maxLeftSum = leftSum;
            }
        }

        // 2. SAĞA DOĞRU TARAMA (mid + 1'den right'a)
        int rightSum = 0;
        int maxRightSum = Integer.MIN_VALUE;
        for (int i = mid + 1; i <= right; i++) {
            rightSum += nums[i];
            if (rightSum > maxRightSum) {
                maxRightSum = rightSum;
            }
        }

        // 3. İki taraftan gelen en iyi parçaları birleştir (Köprü)
        return maxLeftSum + maxRightSum;
    }
}