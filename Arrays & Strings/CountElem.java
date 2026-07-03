class CountElem {
    public static void Count(int[] A, int[] B) {
        for(int i=0;i<B.length;i++){
            int count = 0;
            for(int j=0;j<A.length;i++){
                if(A[j]>B[i]){
                    count++;
                }
            }
            System.out.print(count);
        }
        public static void main(String[] args){
            int[] A ={2,6,1,3,9};
            int[] B ={5,1,8,7,0,4,12};
            Count(A,B);
        }
    }
}