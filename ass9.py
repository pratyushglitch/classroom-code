class Student:
    def __init__(self, name: str, roll_no: str):
        self.name = name
        self.roll_no = roll_no
        self.__marks: float = 0.0

    def set_marks(self, marks: float) -> None:
        if 0 <= marks <= 100:
            self.__marks = marks
        else:
            print(f"Invalid marks ({marks}) for {self.roll_no}")

    def get_marks(self) -> float:
        return self.__marks

    def calculate_grade(self) -> str:
        if self.__marks >= 90: return "A"
        if self.__marks >= 80: return "B"
        if self.__marks >= 70: return "C"
        if self.__marks >= 60: return "D"
        if self.__marks >= 50: return "E"
        return "F"

    def show_details(self) -> None:
        print(f"{self.roll_no} | {self.name} | Marks: {self.get_marks():.1f} | Grade: {self.calculate_grade()}")


if __name__ == "__main__":
    s1 = Student("Aarav Sharma", "UNI202601")
    s2 = Student("Priya Nair", "UNI202602")
    s3 = Student("Rohan Das", "UNI202603")

    s1.set_marks(92.5)
    s2.set_marks(76.0)
    s3.set_marks(44.0)
    s3.set_marks(115)  # Rejected

    for s in (s1, s2, s3):
        s.show_details()
