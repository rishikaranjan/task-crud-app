import React, { useEffect, useState } from "react";
import axios from "axios";
import "./App.css";

function App() {
  const [tasks, setTasks] = useState([]);
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [completed, setCompleted] = useState(false);
  const [editId, setEditId] = useState(null);

  const [username, setUsername] = useState("admin");
  const [password, setPassword] = useState("admin123");
  const [token, setToken] = useState(localStorage.getItem("token") || "");

  const API_URL = "http://localhost:8080/api/tasks";
  const LOGIN_URL = "http://localhost:8080/api/auth/login";

  const authHeaders = token
    ? {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      }
    : {};

  const login = async (e) => {
    e.preventDefault();

    try {
      const response = await axios.post(LOGIN_URL, {
        username,
        password,
      });

      const jwt = response.data.token;
      setToken(jwt);
      localStorage.setItem("token", jwt);
      fetchTasks(jwt);
    } catch (error) {
      console.error("Login failed:", error);
      alert("Login failed");
    }
  };

  const logout = () => {
    setToken("");
    localStorage.removeItem("token");
    setTasks([]);
  };

  const fetchTasks = async (currentToken = token) => {
    if (!currentToken) return;

    try {
      const response = await axios.get(API_URL, {
        headers: {
          Authorization: `Bearer ${currentToken}`,
        },
      });
      setTasks(response.data);
    } catch (error) {
      console.error("Error fetching tasks:", error);
    }
  };

  useEffect(() => {
    if (token) {
      fetchTasks(token);
    }
  }, [token]);

  const handleSubmit = async (e) => {
    e.preventDefault();

    const taskData = {
      title,
      description,
      completed,
    };

    try {
      if (editId) {
        await axios.put(`${API_URL}/${editId}`, taskData, authHeaders);
        setEditId(null);
      } else {
        await axios.post(API_URL, taskData, authHeaders);
      }

      setTitle("");
      setDescription("");
      setCompleted(false);
      fetchTasks();
    } catch (error) {
      console.error("Error saving task:", error);
      alert("Saving task failed");
    }
  };

  const handleEdit = (task) => {
    setTitle(task.title);
    setDescription(task.description);
    setCompleted(task.completed);
    setEditId(task.id);
  };

  const handleDelete = async (id) => {
    try {
      await axios.delete(`${API_URL}/${id}`, authHeaders);
      fetchTasks();
    } catch (error) {
      console.error("Error deleting task:", error);
      alert("Delete failed");
    }
  };

  if (!token) {
    return (
      <div className="container">
        <h1>Login</h1>
        <form onSubmit={login} className="task-form">
          <input
            type="text"
            placeholder="Enter username"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
            required
          />

          <input
            type="password"
            placeholder="Enter password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />

          <button type="submit">Login</button>
        </form>
      </div>
    );
  }

  return (
    <div className="container">
      <h1>To-Do CRUD App</h1>

      <button onClick={logout} className="delete-btn" style={{ marginBottom: "20px" }}>
        Logout
      </button>

      <form onSubmit={handleSubmit} className="task-form">
        <input
          type="text"
          placeholder="Enter task title"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          required
        />

        <input
          type="text"
          placeholder="Enter task description"
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          required
        />

        <label className="checkbox-label">
          Completed
          <input
            type="checkbox"
            checked={completed}
            onChange={(e) => setCompleted(e.target.checked)}
          />
        </label>

        <button type="submit">
          {editId ? "Update Task" : "Add Task"}
        </button>
      </form>

      <div className="task-list">
        {tasks.length === 0 ? (
          <p>No tasks found</p>
        ) : (
          tasks.map((task) => (
            <div key={task.id} className="task-card">
              <h3>{task.title}</h3>
              <p>{task.description}</p>
              <p>Status: {task.completed ? "Completed" : "Pending"}</p>

              <div className="button-group">
                <button onClick={() => handleEdit(task)} className="edit-btn">
                  Edit
                </button>
                <button
                  onClick={() => handleDelete(task.id)}
                  className="delete-btn"
                >
                  Delete
                </button>
              </div>
            </div>
          ))
        )}
      </div>
    </div>
  );
}

export default App;