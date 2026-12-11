public class Sequence {

    public int consistenceSequence(int[] numbers){
        if(numbers.length == 0){
            return 0;
        }
    }

    Array


}




























//import java.util.Arrays;
//
//    public class LongestSequence {
//
//        public int longestConsecutive(int[] numbers) {
//
//            if (numbers.length == 0) {
//                return 0;
//            }
//
//            Arrays.sort(numbers);
//
//            int longest = 1;
//            int count = 1;
//
//            for (int i = 1; i < numbers.length; i++) {
//
//                if (numbers[i] == numbers[i - 1]) {
//                    continue;
//                }
//
//                if (numbers[i] == numbers[i - 1] + 1) {
//                    count++;
//                } else {
//                    count = 1;
//                }
//
//                longest = Math.max(longest, count);
//            }
//
//            return longest;
//        }
//    }
//
//}
//
