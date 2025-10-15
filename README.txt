# Project: Job Portal System
Language: Core Java Programming
By: Harshil Patel
University: GLS University


# Overview:
- Console Java app to register users (employer/candidate), post/search/view jobs,
apply for jobs, and view users.

# Files
- JobPortalSystem.java: main menu, operations, load/save.
- User.java: user model (id, name, email, isEmployer).
- Job.java: job model (id, title, company, description).

# Build
- With package: javac -d out com/JobPortalSystem/*.java JobPortalSystem.java
- Run: java JobPortalSystem

# Data
- Persists to jobList.dat and userList.dat in the working directory.

# Menu
- Register User, Post Job, View Jobs, Search Job, Apply for Job, View Users, Exit.

# Notes
- Load data before menu; save on exit.[10]
- Unchecked warnings may appear due to deserialization casts.

Thank You,
Harshil Patel