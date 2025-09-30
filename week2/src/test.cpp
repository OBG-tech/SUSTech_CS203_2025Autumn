#include <iostream>
#include <vector>
using namespace std;

int main()
{

    vector<int> v;
    int a, b, c, d, e;
    cin >> a >> b >> c >> d >> e;
    v.push_back(a);
    v.push_back(b);
    v.push_back(c);
    v.push_back(d);
    v.push_back(e);
    int arr[b];

    for (int i = 0; i < v.size() - 1;)
    {
        if (v[i] + v[i + 1] > 10)
        {
            i++;
        }
        else
        {
            v[i] = v[i] + v[i + 1];
            v.erase(v.begin() + i + 1);
        }
    }

    for(int i = 0; i < v.size(); i++){
        cout << v[i] << " ";
    }
    
}