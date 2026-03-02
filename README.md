1. How can I ensure that my code, program, or software is functional and secure?
To ensure my code is functional, I use unit testing to check that each class and method behaves as expected
under normal and edge cases. For example, in ContactTest.java I verified that invalid phone numbers or
null inputs throw exceptions. Writing tests early and often helps catch errors quickly. To maintain security, I
validate inputs and enforce constraints to prevent invalid or malicious data from causing unexpected behavior.

2. How do I interpret user needs and incorporate them into a program?
I begin by carefully reviewing the project requirements and thinking from the perspective of the user.
For instance, in the Contact service, I made sure IDs are unique, names are limited in length, and phone numbers
follow a specific format. I translate these requirements into validation rules in the code and then write tests to
ensure they are enforced. This process helps me turn user needs into functional, reliable software.

3. How do I approach designing software?
I follow a modular and object-oriented approach. I separate responsibilities across classes, use encapsulation,
and create services to manage collections of objects. For example, ContactService.java manages all contact operations
while Contact.java handles individual contact data. I plan the design first, define rules for data, and then implement
methods and tests. This makes the software easier to maintain, test, and expand in the future.


