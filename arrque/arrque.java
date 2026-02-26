class arrque{
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        for(int i =0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
        for(int i =0;i<arr.length;i++){
            // System.out.print(i + arr[i]+ " ");
            System.out.println(" index: " + i +" value: "+ arr[i]);
        }
    }
}