class Animal:
    def __init__(self, name, species):
        self.name = name
        self.species = species

    def __str__(self):
        return self.name + "(" + self.species + ")"

a1 = Animal("Lucy", "Cat")
a2 = Animal("Sheru", "Dog")
print(a1)
