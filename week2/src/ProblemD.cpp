#include <iostream>
#include <algorithm>
#include <cstring>
using namespace std;

static int SearchLeft(int *arr, int target, int length)
{
    int l = 0; 
    int r = length;
    while (l < r)
    {
        int mid = (l + r) / 2;
        if (arr[mid] < target)
        {
            l = mid + 1;
        }
        else
        {
            r = mid;
        }
    }
    return l;
}

static int SearchRight(int *arr, int target, int length)
{
    int l = 0;
    int r = length;
    while (l < r)
    {
        int mid = (l + r) / 2;
        if (arr[mid] <= target)
        {
            l = mid + 1;
        }
        else
        {
            r = mid;
        }
    }
    return l;
}

int main()
{
    ios::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    int n, S;
    cin >> n >> S;
    int arr[n];
    long long counts = 0;

    for (int i = 0; i < n; i++)
    {
        int putin;
        cin >> putin;
        arr[i] = putin;
    }

    int prefix[n + 1];
    for (int k = 1; k <= n; k++)
    {
        prefix[k] = k;
    }

    for (int i = 0; i < n; i++)
    {
        for (int j = i + 1; j < n; j++)
        {
            int target = S - (arr[i] + arr[j]);
            int finalArr[n - j - 1];
            memcpy(finalArr, arr + (j + 1), (n - j - 1) * sizeof(int));
            int leftIndex = SearchRight(finalArr, target - 1, n - j - 1);
            int rightIndex = SearchLeft(finalArr, target + 1, n - j - 1);
            int times = rightIndex - leftIndex;
            // cout << times << "\n";
            if (times > 0)
            {
                // cout << leftIndex << " "<<rightIndex << endl;
                // cout << times << endl;
                counts += times;
            }
        }
    
    }

    cout << counts << endl;

    return 0;
}