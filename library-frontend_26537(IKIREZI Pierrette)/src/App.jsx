import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import HomePage from './components/HomePage';
import Office from './components/Office';

function App() {
  return (
    <Router>
      <Routes>
        {/* This makes the Office page the default page */}
        <Route path="/" element={<Office />} />

        {/* If you still want the home page, you can put it at /home */}
        <Route path="/home" element={<HomePage />} />
      </Routes>
    </Router>
  );
}

export default App;