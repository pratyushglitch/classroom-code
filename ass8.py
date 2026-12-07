class Product:
    total_products_sold: int = 0

    def __init__(self, name: str, price: float, quantity: int):
        self.name = name
        self.price = price
        self.quantity = quantity

    def sell_product(self, amount: int) -> None:
        if amount <= 0 or amount > self.quantity:
            raise ValueError(f"Invalid sale amount for {self.name}")
        self.quantity -= amount
        Product.total_products_sold += amount

    @classmethod
    def get_total_products_sold(cls) -> int:
        return cls.total_products_sold


if __name__ == "__main__":
    laptop = Product("Gaming Laptop", 75000.00, 10)
    mouse = Product("Wireless Mouse", 1200.00, 25)

    laptop.sell_product(2)
    mouse.sell_product(5)
    laptop.sell_product(1)

    print(f"{laptop.name} remaining: {laptop.quantity}")
    print(f"{mouse.name} remaining: {mouse.quantity}")
    print(f"Total sold: {Product.get_total_products_sold()}")
