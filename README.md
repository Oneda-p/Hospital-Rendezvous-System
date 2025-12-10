# Clinic Reservation System  

This repository contains the full **source code** and **unit tests** for a Java-based **Clinic Reservation System**, developed as part of the OOP 2024 Fall course.

The project implements a small-scale clinical management software where patients, doctors, hospitals, and sections interact through reservations (rendezvous).  
It demonstrates **OOP principles**, **inheritance**, **polymorphism**, **exception handling**, **file serialization**, and a **Swing-based GUI**.

 **1. Multi-Hospital & Multi-Section Structure**
- Hospitals contain several medical **Sections** (Cardiology, Neurology, Orthopedics, etc.).
- Each Section contains one or more **Doctors**.
- Doctors have a schedule of available dates/times.

 **2. Patient Management**
- Create, store, and update patient information.
- Automatically validates ID numbers using custom exceptions.

 **3. Reservation (Rendezvous) System**
- Patients can request appointments with doctors.
- The system checks availability through the **Schedule** class.
- Prevents double-booking and conflicting appointments.

**4. Persistent Data Storage (Serialization)**
The class `CSR.java` manages all data tables and supports:
- Saving system data into a `.ser` file.
- Loading data back into the program.
- Automatic file paths to the user Desktop.

**5. Graphical User Interface (Swing)**
- `MainGUI.java` provides the main application window.
- `PatientGui.java` offers a separate interface for patient operations.
- Buttons, forms, tables, and dialogs are used to interact with data.
- GUI communicates directly with the CSR core system.

 **6. Full Unit Test Coverage (JUnit)**
Each main class has an associated **TestClass** verifying:
- Correct object creation  
- Proper behavior of getters/setters  
- ID formatting validation  
- Correct reservation logic  
- Schedule availability  
- Exception handling  

