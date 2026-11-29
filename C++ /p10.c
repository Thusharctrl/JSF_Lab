#include <iostream>
using namespace std;

class shape {
public:
    double x, y;

    void get_data() {
        cout << "Enter two values: ";
        cin >> x >> y;
    }

    virtual void display_area() = 0;
};

class triangle : public shape {
public:
    void display_area() {
        cout << "Area of triangle: " << 0.5 * x * y << endl;
    }
};

class rectangle : public shape {
public:
    void display_area() {
        cout << "Area of rectangle: " << x * y << endl;
    }
};

int main() {
    triangle t;
    rectangle r;
    shape *ptr;
    int ch;

    cout << "1. Triangle\n2. Rectangle\n";
    cout << "Enter your choice: ";
    cin >> ch;

    if (ch == 1)
        ptr = &t;
    else if (ch == 2)
        ptr = &r;
    else {
        cout << "Invalid choice";
        return 0;
    }

    ptr->get_data();
    ptr->display_area();

    return 0;
}
