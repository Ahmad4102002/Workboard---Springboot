import { useEffect, useState } from 'react';
import axios from 'axios';



function Tasks() {
  const [tasks, setTasks] = useState([]);
  const [title, setTitle] = useState('');
  const [description, setDescription] = useState('');
  const [status, setStatus] = useState('TODO');
    const [page, setPage] = useState(0);
    const [totalPages, setTotalPages] = useState(0);


  const handleCreateTask = async () => {
  try {
    const token = localStorage.getItem('token');

    const response = await axios.post(
      'http://localhost:8080/api/tasks',
      {
        title,
        description,
        status,
      },
      {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      }
    );

    alert('Task created successfully');

    setTitle('');
    setDescription('');
    setStatus('TODO');

    fetchTasks();

  } catch (error) {
    console.log(error);

    let message = 'Failed to create task';

    if (error.response?.data?.errors) {
      // validation errors
      message = Object.values(error.response.data.errors).join('\n');
    } else if (error.response?.data?.message) {
      // normal exception
      message = error.response.data.message;
    }

    alert(message);
  }
};

  const fetchTasks = async (currentPage = page) => {
  try {
    const token = localStorage.getItem('token');

    const response = await axios.get(
      `http://localhost:8080/api/tasks?page=${currentPage}&size=5`,
      {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      }
    );

    setTasks(response.data.content);
    setPage(response.data.number);
    setTotalPages(response.data.totalPages);
  } catch (error) {
    console.log(error);
    alert('Failed to fetch tasks');
  }
};

  useEffect(() => {
    fetchTasks();
  }, [page]);

  return (
  <div className="container mt-5">
            <div className="d-flex justify-content-between mt-3">
        <button
            className="btn btn-secondary"
            disabled={page === 0}
            onClick={() => setPage(page - 1)}
        >
            Previous
        </button>

        <span className="align-self-center">
            Page {page + 1} of {totalPages}
        </span>

        <button
            className="btn btn-secondary"
            disabled={page >= totalPages - 1}
            onClick={() => setPage(page + 1)}
        >
            Next
        </button>
        </div>

    {/* Create Task Form */}
    <div className="card mb-4">
      <div className="card-body">
        <h4>Create Task</h4>

        <input
          type="text"
          className="form-control mb-2"
          placeholder="Title"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
        />

        <input
          type="text"
          className="form-control mb-2"
          placeholder="Description"
          value={description}
          onChange={(e) => setDescription(e.target.value)}
        />

        <select
          className="form-control mb-2"
          value={status}
          onChange={(e) => setStatus(e.target.value)}
        >
          <option value="TODO">TODO</option>
          <option value="IN_PROGRESS">IN_PROGRESS</option>
          <option value="DONE">DONE</option>
        </select>

        <button className="btn btn-primary w-100" onClick={handleCreateTask}>
          Create Task
        </button>
      </div>
    </div>

    {/* Task List */}
    <h2>Tasks</h2>

    {tasks.map((task) => (
      <div key={task.id} className="card mb-2">
        <div className="card-body">
          <h5>{task.title}</h5>
          <p>{task.description}</p>
          <p>Status: {task.status}</p>
          <p>User: {task.userEmail}</p>
        </div>
      </div>
    ))}

  </div>
);
}

export default Tasks;