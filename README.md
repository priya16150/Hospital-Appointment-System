# 🏥 **HOSPITAL APPOINTMENT MANAGEMENT SYSTEM**
## **CORE JAVA PROJECT (OOPS BASED)**

---

## 🔥 **PROJECT OVERVIEW**
The **Hospital Appointment Management System** is a **menu-driven Core Java application** that helps manage **doctor availability and patient appointments**.  
It prevents **double booking of doctors** using a **custom exception** and demonstrates strong usage of **OOPS concepts**.

---

## 🎯 **PROBLEM STATEMENT**
In many hospitals, appointment booking is done manually or through phone calls.  
This process:
- Is time-consuming  
- Causes confusion about doctor availability  
- Leads to **double bookings**  

This system provides a **simple automated solution** to manage doctor appointments efficiently.

---

## 🧠 **CONCEPTS USED**
- **OBJECT-ORIENTED PROGRAMMING (OOPS)**
- **ABSTRACTION**
  - `Person` abstract class
- **INHERITANCE**
  - `Doctor` and `Patient` extend `Person`
- **ENCAPSULATION**
  - Data managed through classes
- **EXCEPTION HANDLING**
- **CUSTOM EXCEPTION**
  - `DoctorBusyException`
- **COLLECTIONS FRAMEWORK**
  - `ArrayList`
- **MENU-DRIVEN PROGRAM**
  - `while` loop and `switch` case

---

## 🏗️ **PROJECT STRUCTURE**
```
HospitalAppointmentSystem
│
├── DoctorBusyException (Custom Exception)
├── Person (Abstract Class)
├── Doctor (Derived Class)
├── Patient (Derived Class)
├── Appointment
├── HospitalService
└── hospitalappointmentsystem (Main Class)
```

---

## ⚙️ **HOW THE PROGRAM WORKS**
1. The program initializes a list of doctors.
2. A menu is displayed:
   - Show Doctors
   - Book Appointment
   - Exit
3. Doctor availability is managed using a **boolean flag**.
4. When an appointment is booked, the doctor becomes **unavailable**.
5. If the same doctor is booked again, a **DoctorBusyException** is thrown.
6. User can safely exit the program.

---

## ❗ **EXCEPTION HANDLING**
- **DoctorBusyException**
  - Thrown when trying to book an already booked doctor

---

## 🧪 **SAMPLE INPUT**
```
1. showDoctors
2. Book Appointment
3. Exit

Patient ID: 101
Patient Name: Priya
Age: 22
Doctor ID: 3
Date: 12-02-2026
```

---

## ✅ **SAMPLE OUTPUT**
```
Appointment booked successfully
```

If the doctor is already booked:
```
Error: doctor already booked
```

---

## 🚀 **CONCLUSION**
The **Hospital Appointment Management System** effectively demonstrates how **Core Java and OOPS concepts** can be applied to solve real-world problems.  
This project is easy to understand, beginner-friendly, and can be enhanced further by adding:
- Date validation
- Multiple appointments per doctor
- Database connectivity
- GUI interface

---

### ✅ **STATUS: SUBMISSION READY**
