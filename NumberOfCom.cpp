#include<bits/stdc++.h>
using namespace std;


    
    void dsf(int node, vector<int>&com, vector<vector<int>>& adj ,vector<bool>&vis){
        
        vis[node] = true;
        com.push_back(node);
        
        
        for(auto a : adj[node]){
            
            if(!vis[a]){
                dsf(a , com, adj , vis);
            }
            
        }
        
    }
    
    vector<vector<int>> getComponents(int V, vector<vector<int>>& edges) {
        
     
        vector<bool>vis(V,false);
        
        vector<vector<int>> adj(V);
        vector<vector<int>> res;
        
        for(auto& x: edges){
            int u = x[0];
            int v = x[1];
            
            adj[u].push_back(v);
            adj[v].push_back(u);
            
        }
        
        
        for(int i =0 ; i < V ; i++){
            
            if(!vis[i]){
                
                vector<int>com;
                
                dsf(i,com,  adj , vis);
                
                res.push_back(com);
            }
        }
        
        
   return res; }



int main(){

    return 0;
}