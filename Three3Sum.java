package DSA;

import java.util.*;

public class Three3Sum {
    static void main(String[] args) {
        int [] a={-1, 0, 1, 2, -1, -4};
        int t=0;
        Set<List<Integer>> set = new HashSet<>();
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                for(int k=j+1;k<a.length;k++){
                    int sum = a[i] + a[j] + a[k];
                    if(sum==t) {

                        ArrayList<Integer> List=new ArrayList<>();
                        List.add(a[i]);
                        List.add(a[j]);
                        List.add(a[k]);
                        Collections.sort(List);
                        set.add(List);
                    }
                }
            }
        }
        System.out.println(set);
        //
    }
}
