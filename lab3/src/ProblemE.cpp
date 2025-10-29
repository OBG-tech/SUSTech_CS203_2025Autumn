#include <iostream>
#include <vector>
using namespace std;

class Node {
    int value;
    public:
    Node* pre;
    Node* next;
    void Setvalue(int val) {
        value = val;
    }
    int Getvalue() {
        return value;
    }
};
vector<int> mergeSort(const vector<int>& arr);

vector<int> merge(const vector<int>& arr1, const vector<int>& arr2) {
    int n = arr1.size();
    int m = arr2.size();
    vector<int> sortedArr(n + m);
    int j = 0;
    int k = 0;

    for (int i = 0; i < n + m; i++) {
        if (j == n) {
            sortedArr[i] = arr2[k++];
            continue;
        } else if (k == m) {
            sortedArr[i] = arr1[j++];
            continue;
        }

        if (arr1[j] > arr2[k]) {
            sortedArr[i] = arr2[k++];
        } else {
            sortedArr[i] = arr1[j++];
        }
    }
    return sortedArr;
}

vector<int> mergeSort(const vector<int>& arr) {
    if (arr.size() == 1) return arr;

    int mid = arr.size() / 2;
    vector<int> left(arr.begin(), arr.begin() + mid);
    vector<int> right(arr.begin() + mid, arr.end());

    return merge(mergeSort(left), mergeSort(right));
}

static Node* BinarySearch(vector<Node*> arr, int target, int* mid) {
    int low = 0;
    int high = arr.size() - 1;
    while (low <= high) {
        *mid = (low + high) / 2;
        if (target == arr[*mid]->Getvalue()) {
            return arr[*mid];
        }
        if (target > arr[*mid]->Getvalue()) {
            low = *mid + 1;
        }
        if (target < arr[*mid]->Getvalue()) {
            high = *mid - 1;
        }

    }
    return nullptr;
}

int main(){
    ios::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    int n;
    cin >> n;
    vector<int> arr;
    for(int i = 0; i < n; i++){
        int tmp;
        cin>>tmp;
        arr.push_back(tmp);
    }
    vector<int> SortedArr = mergeSort(arr);
    int output[n-1];

    Node* head = new Node();
    head->Setvalue((int) -2e9);
    Node* tail = new Node();
    tail->Setvalue((int) -2e9);
    vector<Node*> AllNodes;
    head->next = tail;
    tail->pre = head;
    for (int j = 0; j < n; j++) {
        Node* temp = new Node();
        temp->Setvalue(SortedArr[j]);
        temp->pre = tail->pre;
        tail->pre->next = temp;
        temp->next = tail;
        tail->pre = temp;
        AllNodes.push_back(temp);
    }

    for (int i = 0; i < n - 1; i++) {
        int index;
        Node* cur = BinarySearch(AllNodes, arr[i], &index);
        Node* minNode = nullptr;
        if (abs(cur->Getvalue() - cur->next->Getvalue()) > abs(cur->Getvalue() - cur->pre->Getvalue())) {
            minNode = cur->pre;
        } else {
            minNode = cur->next;
        }
        output[i] = abs(minNode->Getvalue() - cur->Getvalue());
        cur->pre->next = cur->next;
        cur->next->pre = cur->pre;

        AllNodes.erase(AllNodes.begin() + index);
        delete cur;
    }

    for(int i = 0; i < n-1; i++){
        cout<<output[i]<<" ";
    }
    cout<<endl;
    return 0;

}