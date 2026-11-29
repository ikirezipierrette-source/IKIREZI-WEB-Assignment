import React from 'react';
import { Link } from 'react-router-dom';

function HomePage() {
  return (
    <div style={{ backgroundColor: '#1e1e1e', minHeight: '100vh', color: '#fff', padding: '40px', textAlign: 'center', fontFamily: 'Arial, sans-serif' }}>

      <h1 style={{ fontSize: '2.5rem', marginBottom: '20px' }}>Library Management System</h1>
      <p style={{ fontSize: '1.2rem', color: '#aaa', marginBottom: '40px' }}>
        This is a system that is going to help the institution to manage books
      </p>

      <div style={{ backgroundColor: '#2d2d2d', padding: '30px', borderRadius: '8px', maxWidth: '500px', margin: '0 auto', border: '1px solid #444' }}>
        <h2 style={{ marginBottom: '20px' }}>Welcome!</h2>
        <p style={{ marginBottom: '30px' }}>Click the button below to manage the offices.</p>

        {/* THIS IS THE LINK TO THE OFFICE PAGE */}
        <Link
          to="/office"
          style={{
            display: 'inline-block',
            padding: '12px 24px',
            backgroundColor: '#a8e6cf',
            color: '#000',
            textDecoration: 'none',
            borderRadius: '4px',
            fontWeight: 'bold',
            fontSize: '1.1rem'
          }}
        >
          Go to Manage Offices
        </Link>
      </div>

    </div>
  );
}

export default HomePage;