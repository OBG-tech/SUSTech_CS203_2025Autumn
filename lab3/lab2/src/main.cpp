#include <iostream>
#include <vector>
using namespace std;

int main()
{
    vector<int> v;
    for(int i = 0; i < 5; i++){
        v.push_back(i);
    }
    for(int i = 0; i < 5; i++){
        v.erase(v.begin());
        for(int j = 0; j < v.size(); j++){
            cout << v[j] << " ";
        }
        cout <<v.size()<< endl;
    }
}