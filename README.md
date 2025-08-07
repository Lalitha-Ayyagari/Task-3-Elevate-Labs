# Task-3-Elevate-Labs
Library Management System
A simple console-based Java application for managing books and users in a library. The system supports adding/removing books and users, borrowing/returning books, and displaying library information.
Features

Add and remove books
Add and remove users
Borrow and return books (one book per user at a time)
Display all books and users
Basic error handling for invalid operations

Technologies

Java
Development Environment: Visual Studio Code
Terminal for compilation and execution

Project Structure

Book.java: Manages book information (ID, title, author, availability)
User.java: Manages user information (ID, name, borrowed book)
Library.java: Handles core library operations
Main.java: Provides console-based user interface



Installation:

Create a new project folder
Copy the following Java files into the folder:
Book.java
User.java
Library.java
Main.java


Ensure the source code from the Library Management System is added to these files


Compilation:

Open the project folder in VS Code
Open the terminal in VS Code
Compile all Java files:javac *.java




Running the Application:

In the terminal, run:java Main





Usage

The application presents a menu with the following options:
Add Book
Remove Book
Display Books
Add User
Remove User
Display Users
Borrow Book
Return Book
Exit


Enter the number corresponding to the desired action and follow the prompts to input required information (e.g., book ID, user name).

Example
Library Management System
1. Add Book
2. Remove Book
3. Display Books
4. Add User
5. Remove User
6. Display Users
7. Borrow Book
8. Return Book
9. Exit
Choose an option: 1
Enter book ID: B001
Enter book title: The Great Gatsby
Enter book author: F. Scott Fitzgerald
Book added: Book[ID=B001, Title=The Great Gatsby, Author=F. Scott Fitzgerald, Available=true]

Notes

The system uses HashMap for storing books and users.
Basic error checking prevents actions like borrowing unavailable books or removing non-existent items.
Each user can borrow only one book at a time.
