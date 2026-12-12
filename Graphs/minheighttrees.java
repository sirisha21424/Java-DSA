import java.util.*;
class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++)
        {   adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++)
        {   int u=edges[i][0];
            int v=edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        ArrayList<Integer> ans=new ArrayList<>();
        if(n<=2)
        {   for(int i=0;i<n;i++)
            {   ans.add(i);
            }
            return ans;
        }
        int[] degree=new int[n];
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++)
        {   degree[i]=adj.get(i).size();
            if(degree[i]==1)
            {
                q.offer(i);
            }
        }
        int remaining=n;
        while(remaining>2)
        {   int size=q.size();
            remaining-=size;
            for(int i=0;i<size;i++)
            {   int node=q.poll(); 
                for(int j=0;j<adj.get(node).size();j++)
                {   int k=adj.get(node).get(j);
                    degree[k]--;
                    if(degree[k]==1)
                    {   q.offer(k);
                    }
                }
            }
        }
        while(!q.isEmpty())
        {   ans.add(q.poll());
        }
        return ans;
    }
}