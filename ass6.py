class student:
    def __new__(cls):
        print("__new__ method is called")
        obj = object.__new__(cls)
        return obj

    def __init__(self):
        print("__init__ method is called")

s1 = student()
s2 = object.__new__(student)
print("Object created manually")

class MyInt(int):
    def __new__(cls, value):
        print("Creating immutable integer")
        return super().__new__(cls, value + 10)

n = MyInt(20)
print("Modified integer:", n)
