class Solution {
    public int jump(int[] arr) {

int n = arr.length;
int maxReach = 0;
int count =0;
int end =0;

if(n<=1) return 0;


 for (int i = 0; i <n; i++) {

maxReach = Math.max(maxReach, i + arr[i]);
if (i== end){ 
count++;
end =maxReach;
}
if(end>=n-1) break;
 }

return count;

}
}