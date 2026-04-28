**HOTEL BOOKING SYSTEM**

**Problem Statement**

The Hotel Booking System is a Java-based console application that allows users to manage hotel room reservations.
The system provides functionalities to:

Book a room based on room type and check-in/check-out time
Cancel an existing booking using Booking ID
View all active bookings
Check availability of rooms in the hotel

The hotel has two categories of rooms:

Type-1 Rooms: Room numbers 101–105
Type-2 Rooms: Room numbers 201–205

Each booking generates a unique Booking ID.

**Approach / Logic Used**
1. Room Booking Logic
User provides:
Check-in time
Check-out time
Room type (Type-1 or Type-2)
The system validates:
Check-out time must be greater than check-in time
Room type must be valid
It then checks available rooms for the given room type.
If a room is available:
Booking ID is generated automatically
Price is calculated based on duration and room type
Booking is stored in an ArrayList
2. Room Availability
The system maintains predefined room lists:
Type-1: {101, 102, 103, 104, 105}
Type-2: {201, 202, 203, 204, 205}
Availability is calculated by checking how many rooms are already booked.
3. Booking Cancellation
User enters Booking ID.
If found:
Booking is removed from the list
Room becomes available again
If not found:
System displays an error message.
4. Price Calculation
Price is based on room type and duration:
Room Type	Rate per Hour
Type-1	Rs.1000
Type-2	Rs.2000

**Price Formula:**

Price = (checkoutTime - checkinTime) * rate

**Steps to Execute the Code**
Requirements
Java JDK 8 or above
Any IDE (Eclipse, IntelliJ, VS Code) or terminal
Execution Steps (Using Terminal / Command Prompt)
Clone the Repository
git clone <your-github-repo-link>
Navigate into the project folder
cd HotelBookingSystem
Compile the Java files
javac HotelBooking/*.java
Run the program
java HotelBooking.Main

**Execution Steps (Using IDE)**
Open the project folder in your IDE

Make sure all files are inside the package:

HotelBooking
Run Main.java
