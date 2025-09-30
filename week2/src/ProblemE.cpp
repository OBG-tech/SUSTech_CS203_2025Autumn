#include <iostream>
#include <algorithm>
#include <cstring>
#include <vector>

using namespace std;

static int FindMax(int arr[], int Max, int length)
{
    vector<int> res;
    for (int i = 0; i < length; i++)
    {
        res.push_back(arr[i]);
    }

    for (int i = 0; i < res.size() - 1;)
    {
        if (res[i] + res[i + 1] > Max)
        {
            i++;
        }
        else
        {
            res[i] = res[i] + res[i + 1];
            res.erase(res.begin() + i + 1);
        }
    }
    return res.size();
}

static int FindMid(int runingLength, int places, int racers, int chaDistance[], int Min, int Max)
{
    int left = 0;
    int right = runingLength;
    while (left < right - 1)
    {
        int mid = left + (right - left) / 2;

        if (mid < Max)
        {
            left = mid;
        }
        else
        {
            int num = FindMax(chaDistance, mid, places + 1);

            if (num > racers)
            {
                left = mid;
            }
            else
            {
                right = mid;
            }
        }
    }
    return right;
}

static int Handler(int runingLength, int places, int racers, int runDistance[])
{
    sort(runDistance, runDistance + places);
    int chaDistance[places + 1];
    int backup[places + 1];
    for (int i = 0; i < places + 1; i++)
    {
        if (i == 0)
        {
            chaDistance[i] = runDistance[0];
        }
        else if (i == places)
        {
            chaDistance[i] = runingLength - runDistance[places - 1];
        }
        else
        {
            chaDistance[i] = runDistance[i] - runDistance[i - 1];
        }
    }
    memcpy(backup, chaDistance, (places + 1) * sizeof(int));
    sort(chaDistance, chaDistance + places + 1);
    return FindMid(runingLength, places, racers, backup, chaDistance[0], chaDistance[places]);
}

int main()
{
    ios::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    int runingLength;
    int places;
    int racers;

    while (cin >> runingLength)
    {
        cin >> places >> racers;
        int runDistance[places];
        for (int i = 0; i < places; i++)
        {
            cin >> runDistance[i];
        }

        int final = Handler(runingLength, places, racers, runDistance);
        cout << final << endl;
    }

    return 0;
}
