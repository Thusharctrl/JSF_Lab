
#include <iostream>
using namespace std;

class Alpha {
public:
    int n1;
    Alpha(int x) {
        n1 = x;
        cout << "Alpha constructed" << endl;
    }
};

class Beta {
public:
    int n2;
    Beta(int y) {
        n2 = y;
        cout << "Beta constructed" << endl;
    }
};

class Gamma : public Alpha, public Beta {
public:
    int n3;
    Gamma(int x, int y, int z) : Alpha(x), Beta(y) {
        n3 = z;
        cout << "Gamma constructed" << endl;
    }
    void display() {
        cout << "n1: " << n1 << endl;
        cout << "n2: " << n2 << endl;
        cout << "n3: " << n3 << endl;
    }
};

int main() {
    Gamma g(10, 20, 30);
    g.display();
    return 0;
}
