1class Solution {
2    public int[] sortArrayByParity(int[] nums) {
3        for(int i =0 ; i<nums.length; i++){
4            boolean isSwap =false;
5            for(int j = 1; j<nums.length;j++){
6                if(!isEven(nums[j-1])&& isEven(nums[j])){
7                    int temp = nums[j];
8                    nums[j] = nums[j-1];
9                    nums[j-1] = temp;
10                    isSwap= true;
11                }
12                
13            }
14            if(!isSwap) break;
15        }
16        return nums;
17    }
18
19    public boolean isEven(int n){
20        if(n%2==0) return true;
21        else return false;
22    }
23    }
24