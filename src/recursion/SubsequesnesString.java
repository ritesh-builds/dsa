package recursion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SubsequesnesString {

    public List<String> powerSet(String s) {
        List<String> ans = new ArrayList<>();
        StringBuilder output = new StringBuilder();
        int index = 0; 
        sequence(s, index, output, ans);
        Collections.sort(ans);
        return ans;
    }

    private void sequence(String s, int index, StringBuilder output, List<String> ans) {
        // base case...
        if(index == s.length()){
            // subsequence is ready...
            String subSequence = output.toString();
            ans.add(subSequence);
            return;
        }
        // 1 case main solve karunga and baaki recursion sambhaal lega...
        // include and exclude pattern...
        char ch = s.charAt(index);
        // include...
        output.append(ch);
        sequence(s, index + 1, output, ans);
        // exclude...
        output.deleteCharAt(output.length()-1);
        sequence(s, index + 1, output, ans);
    }

    public static void main(String[] args) {
        
    }
}
