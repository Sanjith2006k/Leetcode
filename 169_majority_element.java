class Solution {
    public int majorityElement(int[] num) {
     HashMap<Integer,Integer> buc = new HashMap<>();
     for(int i=0;i<num.length;i++){
        if(buc.containsKey(num[i])){
            buc.put(num[i],buc.get(num[i])+1);
        }
        else{
            buc.put(num[i],1);
        }
         if(buc.get(num[i])>num.length/2){
            return num[i];
         }
     }
    return -1;

    }
}