import React, { useEffect, useState } from "react";
import axios from "axios";
import { ToastContainer, toast } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";

function App() {
  const [tasks, setTasks] = useState([]);
  const [form, setForm] = useState({
    title: "",
    description: "",
    deadline: "",
    priority: 1,
    completed: false,
  });

  // Fetch tasks from backend
  useEffect(() => {
    axios.get("http://localhost:8080/tasks")
      .then((res) => setTasks(res.data))
      .catch(() => toast.error("Failed to fetch tasks!"));
  }, []);

  // Handle input
  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  // Add new task
  const addTask = () => {
    axios.post("http://localhost:8080/tasks", form)
      .then((res) => {
        setTasks([...tasks, res.data]);
        toast.success("✅ Task added successfully!");
      })
      .catch(() => toast.error("❌ Failed to add task"));
  };

  // Mark task as complete
  const completeTask = (id) => {
    axios.put(`http://localhost:8080/tasks/${id}`, { ...form, completed: true })
      .then(() => {
        setTasks(tasks.map(t => t.id === id ? { ...t, completed: true } : t));
        toast.info("✔ Task marked as completed");
      });
  };

  // Delete task
  const deleteTask = (id) => {
    axios.delete(`http://localhost:8080/tasks/${id}`)
      .then(() => {
        setTasks(tasks.filter(t => t.id !== id));
        toast.warn("🗑 Task deleted");
      });
  };

  return (
    <div style={{ padding: "20px", fontFamily: "Arial" }}>
      <h1>📌 Task Reminder System</h1>

      {/* Add Task Form */}
      <div style={{ marginBottom: "20px" }}>
        <input name="title" placeholder="Title" onChange={handleChange} />
        <input name="description" placeholder="Description" onChange={handleChange} />
        <input name="deadline" type="datetime-local" onChange={handleChange} />
        <input name="priority" type="number" placeholder="Priority (1-3)" onChange={handleChange} />
        <button onClick={addTask}>➕ Add Task</button>
      </div>

      {/* Task List */}
      <ul>
        {tasks.map((task) => (
          <li key={task.id} style={{ marginBottom: "10px" }}>
            <b>{task.title}</b> - {task.description}  
            <br />
            ⏰ {task.deadline} | Priority: {task.priority} | {task.completed ? "✅ Done" : "⏳ Pending"}
            <br />
            {!task.completed && (
              <button onClick={() => completeTask(task.id)}>✔ Complete</button>
            )}
            <button onClick={() => deleteTask(task.id)}>🗑 Delete</button>
          </li>
        ))}
      </ul>

      <ToastContainer position="top-right" />
    </div>
  );
}

export default App;
