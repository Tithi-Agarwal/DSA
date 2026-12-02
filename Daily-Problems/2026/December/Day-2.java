//1202. Smallest String With Swaps
import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        List<List<Integer>> adj = new ArrayList<>();

        // creating adjacency list
        for(int i = 0; i < s.length(); i++)
            adj.add(new ArrayList<>());

        for(List<Integer> pair: pairs)
        {
            int a = pair.get(0), b = pair.get(1);
            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        char ch[] = s.toCharArray();
        int vis[] = new int[s.length()];

        for(int i = 0; i < s.length(); i++)
        {
            if(vis[i] != 1)
            {
                Queue<Integer> q = new LinkedList<>();
                q.add(i);

                List<Integer> lis = new ArrayList<>();
                StringBuilder st = new StringBuilder("");

                lis.add(i);
                st.append(ch[i]);
                vis[i] = 1;

                while(!q.isEmpty())
                {
                    int ele = q.poll();

                    for(int j: adj.get(ele))
                    {
                        if(vis[j] != 1)
                        {
                            q.add(j);
                            lis.add(j);
                            st.append(ch[j]);
                            vis[j] = 1;
                        }
                    }
                }

                char temp[] = st.toString().toCharArray();
                int k = 0;

                Arrays.sort(temp);
                Collections.sort(lis);

                for(int ind: lis)
                    ch[ind] = temp[k++];
            }
        }

        return new String(ch);
    }
}
