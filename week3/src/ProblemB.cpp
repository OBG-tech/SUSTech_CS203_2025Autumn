#include <iostream>
using namespace std;

static void quickSort(int arr[], int start, int end) {
    if(start >= end){
        return;
    }
    int left = start;
    int right = end;
    int base = arr[start];

    while(left < right) {
        while(left < right && arr[right] >= base) {
            right--;
        }
        arr[left] = arr[right];

        while(left < right && arr[left] <= base) {
            left++;
        }
        arr[right] = arr[left];
    }
    arr[left] = base;

    quickSort(arr, start, left - 1);
    quickSort(arr, left + 1, end);
}

int main()
{
    ios::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    int n;
    cin >> n;
    int arr[n];
    for(int i = 0; i < n; i++){
        cin >> arr[i];
    }

    quickSort(arr, 0, n - 1);

    if(n % 2 == 0) {
        cout << ((arr[n / 2 - 1] + arr[n / 2])) << endl;
    } else {
        cout << (arr[n / 2] * 2) << endl;
    }

    return 0;
}