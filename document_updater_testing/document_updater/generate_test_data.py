from faker import Faker

fake = Faker("en_UK")



with open("test_data_1.txt", "w") as file:

    for i in range(20):
        name = fake.name()
        address = fake.address()
        file.write("Test data " + str(i+1) + "\n" + name + "\n" + address + "\n\n")