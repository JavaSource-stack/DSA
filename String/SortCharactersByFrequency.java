package DSA.String;

public class SortCharactersByFrequency {
    static void main(String[] args) {
        StringBuilder sb= new StringBuilder();

        int[] arr = {0,0,0,1,0,2,2,2,3,2,0,1};
        int max = 3;  // known max value

        // Count frequencies
        int[] freq = new int[max + 1];
        for (int num : arr) {
            freq[num]++;
        }

        // Print in descending frequency order (no duplicates)
        for (int i = 1; i <= max; i++) {
            if (freq[i] > 0) {  // only print if exists
                System.out.print(i + " ");
            }
        }
        // this for char
//        String s="raaaajjjjjj";
//        int [] fr= new int[26];
//        for(int i=0;i<s.length();i++){
//            fr[s.charAt(i)-'a']++;
//        }
//        // by here we form new list with there char and index
//        ArrayList<int[]> list = new ArrayList<>();
//        for(int i=0;i<fr.length;i++){
//            list.add(new int[] {i,fr[i]});
//        }
//        list.sort((a,b)-> b[1]-a[1]);
//        for(int [] pair : list){
//            char ch =(char)(pair[0]+'a');
//            int count = pair[1];
//
////            while (count-- > 0) {
////                sb.append(ch);
////            }
//            sb.append(ch);
//        }
        System.out.println(sb);

    }
}
