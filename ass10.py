class Book:
    def __init__(self, title: str, author: str, isbn: str, copies: int):
        self.title = title
        self.author = author
        self.isbn = isbn
        self.copies = copies
        self.is_available = copies > 0

    def check_availability(self) -> bool:
        return self.is_available

    def issue_book(self) -> bool:
        if not self.is_available:
            return False
        self.copies -= 1
        self.is_available = self.copies > 0
        return True

    def return_book(self) -> None:
        self.copies += 1
        self.is_available = True

if __name__ == "__main__":
    b1 = Book("Clean Code", "Robert C. Martin", "978-0132350884", 2)
    b2 = Book("DDIA", "Martin Kleppmann", "978-1449373320", 1)

    print("Issued b2:", b2.issue_book(), "| Available:", b2.check_availability())
    print("Issued b2 again:", b2.issue_book())
    b2.return_book()
    print("Returned b2 | Copies:", b2.copies, "| Available:", b2.check_availability())
