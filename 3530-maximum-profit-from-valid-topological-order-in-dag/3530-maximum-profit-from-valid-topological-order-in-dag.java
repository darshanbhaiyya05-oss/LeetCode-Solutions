// class Solution {
//     int maxprofit=0;
//     public int maxProfit(int n, int[][] edges, int[] score) {
//         List<Integer> order=new ArrayList<>();
//         boolean[] visited=new boolean[n];

//         generate(n,edges,score,order,visited);

//         return maxprofit;
//     }
//     void generate(int n , int[][] edges , int[] score , List<Integer> order , boolean[] visited){
//         if(order.size()==n){
//             int profit=0;
//             for(int i=0 ; i< n ; i++){
//                 profit += score[order.get(i)]*(i+1);
//             }
//             maxprofit = Math.max(maxprofit , profit);
//             return;
//         }

//         for(int node=0;node<n ; node++){
//             if(visited[node]) continue;

//             boolean valid = true;

//             for(int[] edge : edges){

//                 int u=edge[0];
//                 int v=edge[1];
//                 if(v==node && !visited[u]){
//                     valid = false;
//                     break;
//                 }
//             }

//             if(!valid) continue;

//             visited[node] = true;
//             order.add(node);

//             generate(n,edges,score,order,visited);

//             order.remove(order.size()-1);
//             visited[node]=false;
//         }
//     }
// }


class Solution{
    public int maxProfit(int n,int[][] edges, int[]score){
        int totalmask = 1 << n;
        int[] need = new int[n];

        for(int[] edge : edges){
            int u=edge[0];
            int v=edge[1];
            need[v] |= (1<<u);
        }

        int[] dp=new int[totalmask];
        Arrays.fill(dp , -1);
        dp[0]=0;

        for(int mask=0 ; mask<totalmask ; mask++){
            if(dp[mask]==-1) continue;

            int position = Integer.bitCount(mask)+1;

            for(int node=0 ; node<n ; node++){
                if((mask & (1 << node)) != 0) continue;
                
                if((mask & need[node])==need[node]){
                    int newmask=mask|(1<<node);
                    int profit=dp[mask]+score[node]*position;
                    dp[newmask]=Math.max(dp[newmask],profit);
                }
            }
        }
        return dp[totalmask-1];
    }
}