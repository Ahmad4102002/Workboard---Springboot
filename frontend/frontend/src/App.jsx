import { Routes, Route } from 'react-router-dom';
import Login from './Login.jsx';
import Tasks from './Tasks.jsx';

function App() {
  return (
    <Routes>
      <Route path="/" element={<Login />} />
      <Route path="/tasks" element={<Tasks />} />
    </Routes>
  );
}

export default App;