
#include <iostream>
using namespace std;

class Alpha {
public:
    Alpha(int x) {
        cout << "Base class 1: " << x << endl;
    }
};

class Beta {
public:
    Beta(int y) {
        cout << "Base class 2: " << y << endl;
    }
};

class Gamma : public Alpha, public Beta {
public:
    Gamma(int x, int y, int z) : Alpha(x), Beta(y) {
        cout << "Derived class: " << z << endl;
    }
};

int main() {
    Gamma g(10, 20, 30);
    return 0;
}
