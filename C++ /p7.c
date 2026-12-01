
#include <iostream>
using namespace std;

class STUDENT {
protected:
    int rollno;
    char name[30];

public:
    void read() {
        cout << "Enter roll number: ";
        cin >> rollno;
        cout << "Enter name: ";
        cin >> name;
    }

    void display() {
        cout << "Roll No: " << rollno << endl;
        cout << "Name: " << name << endl;
    }
};

class MEDICAL : public STUDENT {
    char branch[30];

public:
    void read() {
        STUDENT::read();
        cout << "Enter medical branch: ";
        cin >> branch;
    }

    void display() {
        STUDENT::display();
        cout << "Course: MEDICAL" << endl;
        cout << "Branch: " << branch << endl;
    }
};

class ENGINEERING : public STUDENT {
    int marks;

public:
    void read() {
        STUDENT::read();
        cout << "Enter total marks: ";
        cin >> marks;
    }

    void display() {
        STUDENT::display();
        cout << "Course: ENGINEERING" << endl;
        cout << "Marks: " << marks << endl;
    }
};

int main() {
    MEDICAL m;
    ENGINEERING e;

    cout << "--- Medical Student ---" << endl;
    m.read();

    cout << "--- Engineering Student ---" << endl;
    e.read();

    cout << "\n--- Medical Student Details ---" << endl;
    m.display();

    cout << "\n--- Engineering Student Details ---" << endl;
    e.display();

    return 0;
}
