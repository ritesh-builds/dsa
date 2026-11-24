package recursion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StringPermutationInSortedOrder {

    public ArrayList<String> permutation(String s) {
        ArrayList<String> ans = new ArrayList<>();
        String output = "";
        solve(ans, s, output);
        Collections.sort(ans);
        return ans;
    }

    private void solve(ArrayList<String> ans, String s, String output){
        if(s.isEmpty()){
            ans.add(output);
            return;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            String remString = s.substring(0, i) + s.substring(i+1);
            solve(ans, remString, ch + output);
        }
    }
}
