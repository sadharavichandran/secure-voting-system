# 🗳️ Secure Voting System – Java Swing Application

## 📌 Project Overview

This project is a **Secure Online Voting System** developed using **Java Swing** that simulates a real-world election process with strong emphasis on **security, transparency, and integrity**. The system supports voter registration, secure login with OTP verification, vote casting with encryption, real-time result visualization, and a **tamper-proof audit logging mechanism**.

This project is ideal for **college mini-projects**, **academic submissions**, and **GitHub portfolio showcase**.

---

## ✨ Key Features

### 👤 Voter Features

* Secure voter registration with:

  * Aadhaar number validation (12 digits)
  * Phone number validation (10 digits)
  * Duplicate Aadhaar prevention
* Login using Voter ID & Password
* OTP-based verification before voting
* One voter is allowed to vote **only once**

### 🗳️ Voting Features

* Candidate selection using radio buttons
* NOTA (None of the Above) option
* Vote confirmation before submission
* Encrypted vote reference generation
* Automatic and secure vote count update

### 🛡️ Security Features

* OTP authentication for voters
* AES encryption for sensitive vote data
* **Blockchain-inspired audit log chaining** using SHA-256
* Persistent file-based audit logs (`audit_log.txt`)
* Log integrity verification to detect any tampering

### 🧑‍💼 Admin Features

* Admin dashboard displaying:

  * Total registered voters
  * Votes cast and pending voters
  * Voter turnout percentage
* Real-time result visualization using progress bars
* Complete audit log viewer
* One-click verification of log integrity

---

## 🛠️ Technologies Used

* **Java (JDK 8 or above)**
* **Java Swing & AWT** – GUI development
* **Java Cryptography API** (AES, SHA-256)
* **Collections Framework** (HashMap, ArrayList)
* **File Handling & Java NIO**

---

## 🧩 Modules Description

### 🔹 VotingSystemMain.java

* Entry point of the application
* Stores voter details, voting results, and logs
* Implements AES encryption and decryption utilities
* Handles secure audit logging with hash chaining
* Verifies audit log integrity to detect tampering

### 🔹 LoginWindow.java

* Login interface for voters and admin
* Validates voter credentials
* Generates and verifies OTP for secure access
* Prevents already-voted users from voting again

### 🔹 RegisterWindow.java

* New voter registration module
* Aadhaar and phone number validation
* Duplicate Aadhaar and voter ID prevention
* Registers voters securely and logs the activity

### 🔹 VotingWindow.java

* Displays list of candidates
* Allows voter to select and confirm vote
* Encrypts vote reference before logging
* Updates results and marks voter as voted

### 🔹 AdminWindow.java

* Admin dashboard interface
* Displays voting statistics and turnout
* Visualizes results using progress bars
* Displays audit logs
* Verifies integrity of audit logs

---

## ▶️ How to Run the Project

1. Install **Java JDK 8 or above**
2. Place all `.java` files in the same directory
3. Compile the project:

   ```bash
   javac *.java
   ```
4. Run the application:

   ```bash
   java VotingSystemMain
   ```

---

## 📂 Project Structure

```
Secure-Voting-System/
│
├── VotingSystemMain.java
├── LoginWindow.java
├── RegisterWindow.java
├── VotingWindow.java
├── AdminWindow.java
├── audit_log.txt
└── README.md
```

---

## 🔮 Future Enhancements

* Database integration (MySQL / PostgreSQL)
* Biometric or Aadhaar API integration
* Web and mobile versions (React / Android)
* Role-based access control
* Stronger encryption for stored voter data
* Accessibility features for disabled voters

---

## 👨‍💻 Author

**Thangoo**
First Year Engineering Student

---

## 📜 License

This project is developed for **educational purposes only**.
