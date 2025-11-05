#include <iostream>
#include <vector>
using namespace std;

int main()
{
    ios::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    int T;
    cin >> T;
    for (int t = 0; t < T; t++)
    {
        int n, m;
        cin >> n >> m;
        vector<int> arr1;
        vector<int> arr2;
        vector<int> sortedArr;
        for (int i = 0; i < n; i++)
        {
            int ele1;
            cin >> ele1;
            arr1.push_back(ele1);
        }
        for (int i = 0; i < m; i++)
        {
            int ele2;
            cin >> ele2;
            arr2.push_back(ele2);
        }
        

        for (int i = 0; i < n + m; i++)
        {
            if(arr1.size() == 0){
                sortedArr.push_back(arr2[0]);
                arr2.erase(arr2.begin());
                continue;
            }else if(arr2.size() == 0){
                sortedArr.push_back(arr1[0]);
                arr1.erase(arr1.begin());
                continue;
            }
            if (arr1[0] < arr2[0])
            {
                sortedArr.push_back(arr1[0]);
                arr1.erase(arr1.begin());
            }
            else
            {
                sortedArr.push_back(arr2[0]);
                arr2.erase(arr2.begin());
            }
        }

        for(int i = 0; i < sortedArr.size(); i++){
            cout << sortedArr[i] << " ";
        }

        cout << endl;
    }
    return 0;
}