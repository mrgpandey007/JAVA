class Solution {
	public int find(int[] arr, int target ){
		for(int i=0 ; i< arr.length ; i++ ) if(arr[i]==target) return i+1;
		return -1;
	}
	public static void main(String[] args){

		java.util.Scanner input = new java.util.Scanner(System.in);
		String line = input.nextLine();
		String nums[] = line.trim().split(" ");
		
		int[] arr = new int[nums.length];
		for(int i=0; i<nums.length ; i++ ) arr[i] = Integer.parseInt(nums[i]);
		
		int target = input.nextInt();
		Solution sol = new Solution();
		System.out.println(sol.find(arr,target));
		input.close();
	}
}