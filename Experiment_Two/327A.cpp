#include <bits/stdc++.h>

using namespace std;

int main() {

    int n;
    cin >> n;
    vector<int> a(n);

    int o = 0;
    for (int i = 0; i < n; i++) {
        int curr;
        cin >> curr;

        if (curr == 1) {
            a[i] = -1;
            o++;
        } else {
            a[i] = 1;
        }
    }

   
    int currSum = 0;
    int maxSum = a[0];


    for(int i = 0; i < n;i++){
        currSum += a[i];

        maxSum = max(currSum , maxSum);

            if(currSum < 0){
                currSum = 0;
            }

    }
    
   cout<<maxSum + o;

}