package Assignment;

public class ArraySort {
    public static void main(String[] args) {
        int[] nums = {2,4,3,6,1,5,7,9,8,11};
        String[] names = {"BMW","Rolls Royce","Ferrari","Audi","Range Rover"};
       // System.out.println("Sorted element in the Array:");
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j< nums.length;j++)
            {
                if(nums[i]>nums[j]) {
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }
        for(int i=0;i<names.length;i++){
            for(int j=i+1;j<names.length;j++){
                if(names[i].compareTo(names[j])>0){
                    String temp=names[i];
                    names[i]=names[j];
                    names[j]=temp;
                }
            }
        }

        System.out.println("Sorted element in the Array:");
        for(int i=0;i< nums.length;i++) {
            System.out.println(nums[i]);
        }

       // --------------
        System.out.println("Sorted Names in the Array:");
        for(int i=0;i< names.length;i++) {
            System.out.println(names[i]);
        }


    }
}
