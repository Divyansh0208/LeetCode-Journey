import java.util.*;

class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int a = 0, b = 0;
        for (int i : students) {
            if(i==1) b++;
            else a++;
        }
        for(int i:sandwiches) {
            if(i== 1) {
                if(b>0) b--;
                else break;
            }
            if (i==0) {
                if (a> 0) a--;
                else break;
            }
        }
        return b+a;
    }
}
