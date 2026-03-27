# Employee Management System

## Project Overview
The Employee Management System is a comprehensive application designed to assist organizations in managing employee data efficiently. It allows HR departments to keep track of employee information, oversee performance evaluations, and manage leave requests, ensuring that organizations can streamline their operations.

## Features
- **Employee Registration:** Add new employees with personal and professional details.
- **Performance Evaluation:** Conduct and record employee performance reviews.
- **Leave Management:** Submit and approve leave requests, maintaining a clear record of attendance.
- **Search Functionality:** Quickly search for employees based on various criteria.
- **Data Visualization:** View employee data through intuitive charts and graphs.

## Tech Stack
- **Frontend:** React.js, Bootstrap
- **Backend:** Node.js, Express.js
- **Database:** MongoDB
- **Authentication:** JWT (JSON Web Tokens)

## Installation Instructions
1. Clone the repository:
   ```bash
   git clone https://github.com/S-Bakski/Employee-Management-System.git
   cd Employee-Management-System
   ```
2. Install the required dependencies:
   ```bash
   npm install
   ```
3. Set up your environment variables in a `.env` file:
   ```bash
   PORT=5000
   MONGODB_URI=your_mongodb_uri
   JWT_SECRET=your_jwt_secret
   ```
4. Start the development server:
   ```bash
   npm start
   ```

## Usage Guide
- Navigate to `http://localhost:5000` in your browser to access the application.
- Use the navigation bar to access different sections of the Employee Management System.
- Follow the prompts on each page for adding or editing employee information, and for managing leave requests.

## Project Structure
```
Employee-Management-System/
├── client/                 # Frontend files
├── server/                 # Backend files
│   ├── models/             # Mongoose models
│   ├── routes/             # Express routes
│   ├── controllers/        # Controllers for handling requests
│   ├── middleware/         # Authentication middleware
│   └── config/             # Configuration files
└── .env                    # Environment variable configuration
```