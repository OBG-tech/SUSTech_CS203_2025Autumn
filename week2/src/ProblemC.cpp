#include <iostream>
using namespace std;

static int findMax(int *arr, int l, int length){
    if(l == length - 1){
        return l;
    }
    if(arr[l + 1] != arr[l]){
        return l;
    } else {
        l++;
        l= findMax(arr, l, length);
    }
    return l;
}
static int SearchLeft(int target, int *arr, int length){
    int l = 0;
        int r = length - 1;
        while(l <= r){
            if(target < arr[l]){
                return l - 1;
            }

            int mid = l + (r - l) / 2;
            if(arr[mid] == target){
                l = mid;
                break;
            }else if(arr[mid] < target){
                l = mid + 1;
            }else{
                r = mid - 1;
            }
        }
        if(target !=  arr[l]){
            l -= 1;
        }else {
            l = findMax(arr, l, length);
        }
        return l;
}

static int findMin(int *arr, int r){
    if(r == 0){
        return 0;
    }
    if(arr[r - 1] != arr[r]){
        return r;
    } else {
        r--;
        r = findMin(arr, r);
    }
    return r;
}

static int SearchRight(int target, int *arr, int length){
    int l = 0;
        int r = length - 1;
        while(l <= r){
            if (target > arr[r])
            {
                return r + 1;
            }

            int mid = l + (r - l) / 2;
            if(arr[mid] == target){
                r = mid;
                break;
            }else if(arr[mid] < target){
                l = mid + 1;
            }else{
                r = mid - 1;
            }

        }
        if(target !=  arr[r]){
            r += 1;
        }else{
            r = findMin(arr, r);
        }
        return r;
}

int main() {
    ios::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    int N, Q;
    cin>> N >> Q;
    int arr[N];
    int target[Q];
    for(int i = 0; i < N; i++){
        cin>> arr[i];
    }

    for(int i = 0; i < Q; i++){
        int targetLeft, targetRight;
        cin>> targetLeft >> targetRight;
        // cout << SearchLeft(targetLeft, arr, N) << endl;
        // cout << SearchRight(targetRight, arr, N) << endl;
        target[i] = SearchRight(targetRight, arr, N) - SearchLeft(targetLeft, arr, N) - 1;
    }

    for(int i = 0; i < Q; i++){
        if(target[i] <= 0){
            cout << "NO";
        }else{
            cout << "YES" << " " << target[i];
        }
        if(i != Q - 1){
            cout << '\n';
        }
    }
    return 0;
}
