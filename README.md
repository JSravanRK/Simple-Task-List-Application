# 📝 Simple Task List Application (Java Console App)

A beginner-friendly **Java console-based Task List application** that allows users to add, remove, view, and update tasks using a simple Command Line Interface (CLI). The application also supports **basic file persistence**, so tasks are saved and reloaded automatically.

This project is ideal for students learning **Java basics, collections, file I/O, and CLI design**.

---

## 🚀 Features

* ➕ Add new tasks
* 🗑️ Remove existing tasks
* 📋 View all tasks
* ✅ Mark tasks as completed
* 🔁 Mark tasks as incomplete
* 💾 Persistent storage using a text file (`tasks.txt`)
* 🖥️ Simple and clean menu-driven CLI

---

## 🛠️ Tech Stack

* **Language:** Java
* **Concepts Used:**

  * Collections (`ArrayList`)
  * File Handling (`BufferedReader`, `BufferedWriter`)
  * Object-Oriented Programming
  * Command Line Interface (CLI)

**No external libraries used** ✅

---

## 📂 Project Structure

```
├── TaskListApp.java   # Main Java source file
├── tasks.txt          # Auto-generated file to store tasks
├── README.md          # Project documentation
```

---

## ⚙️ How to Run the Application

### 🔹 Prerequisites

* Java JDK 8 or above
* Command Prompt / Terminal

---

### ▶️ Steps (Windows / macOS / Linux)

1. **Clone the repository**

```bash
git clone <your-repo-url>
cd <repo-folder>
```

2. **Compile the Java file**

```bash
javac TaskListApp.java
```

3. **Run the application**

```bash
java TaskListApp
```

---

## 🧾 Sample Menu Output

```
==== TASK LIST APP ====
1. Add Task
2. Remove Task
3. List Tasks
4. Mark Task Completed
5. Mark Task Incomplete
6. Exit
Enter choice:
```

---

## 💾 Data Persistence

* Tasks are stored in a file named `tasks.txt`
* File format:

```
true|Finish Java Assignment
false|Buy groceries
```

* The file is automatically created and updated
* Tasks reload when the app is restarted

---

## 🎯 Learning Outcomes

* Designing a menu-driven CLI application
* Working with Java Collections
* Implementing file-based persistence
* Applying Object-Oriented Programming concepts
* Handling user input and exceptions

---

## 📌 Future Enhancements (Optional)

* Task priority levels
* Due dates
* Search and sort tasks
* Separate completed / pending task views
* Export tasks to CSV

---

## 👨‍🎓 Author

**Sravan**
B.Tech Student
This project is part of a learning assignment / mini project.

---

⭐ If you find this project useful, feel free to star the repository!
