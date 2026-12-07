class Ticket:
    def __init__(self, movie_name: str, show_time: str, seat_number: str, ticket_price: float):
        self.movie_name = movie_name
        self.show_time = show_time
        self.seat_number = seat_number
        self.ticket_price = ticket_price

    def display_details(self) -> None:
        print(f"{self.movie_name} | {self.show_time} | Seat {self.seat_number} | ₹{self.ticket_price:.2f}")


class BookingSystem:
    def __init__(self):
        self.tickets: list[Ticket] = []

    def book_ticket(self, movie_name: str, show_time: str, seat_number: str, ticket_price: float) -> None:
        self.tickets.append(Ticket(movie_name, show_time, seat_number, ticket_price))

    def calculate_total_price(self) -> float:
        return sum(t.ticket_price for t in self.tickets)


if __name__ == "__main__":
    booking = BookingSystem()
    booking.book_ticket("Interstellar", "06:30 PM", "G12", 450.00)
    booking.book_ticket("Interstellar", "06:30 PM", "G13", 450.00)
    booking.book_ticket("Interstellar", "09:45 PM", "D05", 320.00)

    for ticket in booking.tickets:
        ticket.display_details()
    print(f"Total Payable: ₹{booking.calculate_total_price():.2f}")