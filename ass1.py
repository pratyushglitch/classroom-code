class student:
    def __init__(self, name, roll):
        self.name = name
        self.roll = roll

students = []

n = int(input("Enter number of students: "))

for i in range(n):
    print("Enter details of student", i + 1)
    name = input("Enter name: ")
    roll = int(input("Enter roll number: "))

    s = student(name, roll)
    students.append(s)

print("\nStudent Details:")
for s in students:
    print("Name:", s.name)
    print("Roll Number:", s.roll)
