

import { useEffect, useState } from "react";
import "./App.css";

function App() {
  const API = "http://localhost:8081/api";

  const [page, setPage] = useState("login");
  const [loggedIn, setLoggedIn] = useState(false);
  const [user, setUser] = useState(null);

  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [role, setRole] = useState("STUDENT");

  const [courses, setCourses] = useState([]);
  const [assignments, setAssignments] = useState([]);

  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");

  const [selectedAssignment, setSelectedAssignment] = useState("");
  const [submissionText, setSubmissionText] = useState("");

  const [message, setMessage] = useState("");

  // Load courses
  const loadCourses = async () => {
    try {
      const response = await fetch(`${API}/courses`);
      if (!response.ok) throw new Error("Could not load courses");

      const data = await response.json();
      setCourses(data);
    } catch (error) {
      console.error(error);
      setMessage("Unable to load courses. Check the backend.");
    }
  };

  // Load assignments
  const loadAssignments = async () => {
    try {
      const response = await fetch(`${API}/assignments`);
      if (!response.ok) throw new Error("Could not load assignments");

      const data = await response.json();
      setAssignments(data);
    } catch (error) {
      console.error(error);
      setMessage("Unable to load assignments.");
    }
  };

  useEffect(() => {
    if (loggedIn) {
      loadCourses();
      loadAssignments();
    }
  }, [loggedIn]);

  // Register
  const register = async (e) => {
    e.preventDefault();
    setMessage("");

    try {
      const response = await fetch(`${API}/users/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ name, email, password, role })
      });

      const result = await response.text();

      if (!response.ok) throw new Error(result || "Registration failed");

      setMessage("Registration successful! Please log in.");
      setPage("login");
      setName("");
      setEmail("");
      setPassword("");
    } catch (error) {
      setMessage(error.message);
    }
  };

  // Login
  const login = async (e) => {
    e.preventDefault();
    setMessage("");

    try {
      const response = await fetch(`${API}/users/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password })
      });

      const result = await response.text();

      if (!response.ok) throw new Error(result || "Login failed");

      setUser({ email });
      setLoggedIn(true);
      setMessage("Login successful!");
    } catch (error) {
      setMessage(error.message);
    }
  };

  // Add course
  const addCourse = async (e) => {
    e.preventDefault();
    setMessage("");

    try {
      const response = await fetch(`${API}/courses`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          title,
          description,
          instructorId: 1
        })
      });

      if (!response.ok) throw new Error("Course creation failed");

      setTitle("");
      setDescription("");
      await loadCourses();
      setMessage("Course added successfully!");
    } catch (error) {
      setMessage(error.message);
    }
  };

  // Enroll in course
  const enroll = async (courseId) => {
    try {
      const response = await fetch(`${API}/enrollments`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          studentId: 1,
          courseId
        })
      });

      if (!response.ok) throw new Error("Enrollment failed");

      setMessage("Enrolled successfully!");
    } catch (error) {
      setMessage(error.message);
    }
  };

  // Submit assignment
  const submitAssignment = async (e) => {
    e.preventDefault();
    setMessage("");

    try {
      const response = await fetch(`${API}/submissions`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          assignmentId: Number(selectedAssignment),
          studentId: 1,
          submissionText
        })
      });

      if (!response.ok) throw new Error("Submission failed");

      setSubmissionText("");
      setSelectedAssignment("");
      setMessage("Assignment submitted successfully!");
    } catch (error) {
      setMessage(error.message);
    }
  };

  // Logout
  const logout = () => {
    setLoggedIn(false);
    setUser(null);
    setPage("login");
    setMessage("Logged out successfully.");
    setEmail("");
    setPassword("");
  };

  // Login and registration page
  if (!loggedIn) {
    return (
      <div className="app">
        <header>
          <h1>Learning Management System</h1>
          <p>Learn • Practice • Grow</p>
        </header>

        <main>
          <section className="form-section auth-section">
            <h2>{page === "login" ? "Welcome Back!" : "Create Account"}</h2>

            <p>
              {page === "login"
                ? "Login to continue learning."
                : "Register to join our learning platform."}
            </p>

            <form onSubmit={page === "login" ? login : register}>
              {page === "register" && (
                <>
                  <input
                    type="text"
                    placeholder="Full name"
                    value={name}
                    onChange={(e) => setName(e.target.value)}
                    required
                  />

                  <select
                    value={role}
                    onChange={(e) => setRole(e.target.value)}
                  >
                    <option value="STUDENT">Student</option>
                    <option value="INSTRUCTOR">Instructor</option>
                  </select>
                </>
              )}

              <input
                type="email"
                placeholder="Email address"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                required
              />

              <input
                type="password"
                placeholder="Password"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                required
              />

              <button type="submit">
                {page === "login" ? "Login" : "Register"}
              </button>
            </form>

            <p>
              {page === "login"
                ? "Don't have an account? "
                : "Already have an account? "}

              <span
                className="link-text"
                onClick={() => {
                  setPage(page === "login" ? "register" : "login");
                  setMessage("");
                }}
              >
                {page === "login" ? "Register here" : "Login here"}
              </span>
            </p>

            {message && <p className="message">{message}</p>}
          </section>
        </main>
      </div>
    );
  }

  // Main dashboard
  return (
    <div className="app">
      <header>
        <h1>Learning Management System</h1>
        <p>Learn • Practice • Grow</p>
        <p>Welcome, {user?.email}</p>
        <button onClick={logout}>Logout</button>
      </header>

      <main>
        <section className="welcome">
          <h2>Welcome to LMS</h2>
          <p>Manage your courses and learning activities in one place.</p>
        </section>

        <section className="form-section">
          <h2>Add New Course</h2>

          <form onSubmit={addCourse}>
            <input
              type="text"
              placeholder="Course title"
              value={title}
              onChange={(e) => setTitle(e.target.value)}
              required
            />

            <textarea
              placeholder="Course description"
              value={description}
              onChange={(e) => setDescription(e.target.value)}
              required
            />

            <button type="submit">Add Course</button>
          </form>
        </section>

        <section className="courses">
          <h2>Available Courses</h2>

          <div className="course-list">
            {courses.map((course) => (
              <div className="course-card" key={course.id}>
                <h3>{course.title}</h3>
                <p>{course.description}</p>

                <button onClick={() => enroll(course.id)}>
                  Enroll Now
                </button>
              </div>
            ))}

            {courses.length === 0 && <p>No courses available yet.</p>}
          </div>
        </section>

        <section className="courses">
          <h2>Available Assignments</h2>

          <div className="course-list">
            {assignments.map((assignment) => (
              <div className="course-card" key={assignment.id}>
                <h3>{assignment.title}</h3>
                <p>{assignment.description}</p>
                <p>Assignment ID: {assignment.id}</p>
                <p>Due Date: {assignment.dueDate || "Not specified"}</p>
              </div>
            ))}

            {assignments.length === 0 && (
              <p>No assignments available yet.</p>
            )}
          </div>
        </section>

        <section className="form-section">
          <h2>Submit Assignment</h2>

          <form onSubmit={submitAssignment}>
            <select
              value={selectedAssignment}
              onChange={(e) => setSelectedAssignment(e.target.value)}
              required
            >
              <option value="">Select an assignment</option>

              {assignments.map((assignment) => (
                <option key={assignment.id} value={assignment.id}>
                  {assignment.title}
                </option>
              ))}
            </select>

            <textarea
              placeholder="Enter your assignment answer"
              value={submissionText}
              onChange={(e) => setSubmissionText(e.target.value)}
              required
            />

            <button type="submit">Submit Assignment</button>
          </form>
        </section>

        {message && <p className="message">{message}</p>}
      </main>
    </div>
  );
}

export default App;
