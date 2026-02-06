import java.util.ArrayList;
import java.util.List;

public class Solution {

    public List<List<Integer>> generate(int numRows) {
        /**
         * done using dynamic programming
         */
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(new ArrayList<>());
        ans.get(0).add(1);

        for (int row = 1; row < numRows; row++) {
            List<Integer> r = new ArrayList<>();
            List<Integer> previousList = ans.get(row - 1);

            // First value is always 1
            r.add(1);
            // Why start from 1? Because 0 is already filled above
            for (int j = 1; j < row; j++) {
                r.add(previousList.get(j - 1) + previousList.get(j));
            }
            // last value is also always 1
            r.add(1);
            ans.add(r);
        }
        return ans;     
    }

}
