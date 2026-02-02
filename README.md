## File_handling
# Java File Handling – User Data Storage System
This project is a **Java console application** that demonstrates **file handling** using Java IO.  
It allows users to store and retrieve personal data such as **name, email, and phone number** in a text file.

# Project Description
The application performs the following operations:
- Accepts user personal details
- Stores data permanently in a text file
- Appends new records without overwriting old data
- Reads and displays stored user data
- Dynamically creates the file if it does not exist
- Handles exceptions gracefully
- Properly closes all file resources

# Features Implemented
- File creation using `File`
- Writing data using `FileWriter` and `BufferedWriter`
- Reading data using `FileReader` and `BufferedReader`
- Appending records instead of overwriting
- Exception handling with `IOException`
- Clean and readable data formatting
- Resource management to avoid memory leaks

# Sample Stored Data Format:
 src ──> UserDataApp.java ──> README.me
 
# How It Works
1. The program checks whether the data file exists  
2. If not, it creates the file automatically  
3. User data is written in append mode  
4. Stored records are read and displayed on the console
 
# Deliverables
- Java program demonstrating read/write operations
- Text file containing stored user recording 

# Status
✔ Task Completed  
✔ Ready for Internship Submission
