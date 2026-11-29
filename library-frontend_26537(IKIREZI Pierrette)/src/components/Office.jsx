import React, { useState, useEffect } from 'react';
import axios from 'axios';

function Office() {
  const [name, setName] = useState("");
  const [offNumber, setOffNumber] = useState("");
  const [offices, setOffices] = useState([]);
  const [searchKeyword, setSearchKeyword] = useState("");

  useEffect(() => {
    getOffices();
  }, []);

  const getOffices = async (searchKeyword = "") => {
    try {
      const url = searchKeyword
        ? `http://localhost:8081/api/offices?search=${searchKeyword}`
        : `http://localhost:8081/api/offices`;

      const response = await axios.get(url);
      if (response.status === 200) {
        setOffices(response.data);
      }
    } catch (error) {
      console.error("Error fetching offices", error);
    }
  };

  const handleSearch = () => {
    getOffices(searchKeyword);
  };

  const saveOffice = async () => {
    try {
      const response = await axios.post('http://localhost:8081/api/offices/save', {
        name: name,
        officeNumber: offNumber
      });
      if (response.status === 200 || response.status === 201) {
        alert("Office registered successfully!");
        getOffices();
        setName("");
        setOffNumber("");
      } else {
        alert("Error saving office");
      }
    } catch (error) {
      alert("Something happened while saving");
    }
  };

  const deleteOffice = async (officeNumber) => {
    if (window.confirm("Are you sure you want to delete this office?")) {
      try {
        const response = await axios.delete(`http://localhost:8081/api/offices/delete/number/${officeNumber}`);
        if (response.status === 200 || response.status === 204) {
          alert("Office removed from system.");
          getOffices();
        } else {
          alert("Error deleting office");
        }
      } catch (error) {
        alert("Something happened while deleting");
      }
    }
  };

  return (
    <div style={{ backgroundColor: '#1e1e1e', minHeight: '100vh', color: '#fff', padding: '20px', fontFamily: 'Arial, sans-serif' }}>

      <h1 style={{ textAlign: 'center', fontSize: '2.5rem', marginBottom: '10px' }}>Manage Offices</h1>
      <hr style={{ borderColor: '#444', marginBottom: '30px' }} />

      {/* Add New Office Section */}
      <div style={{ border: '1px solid #444', borderRadius: '8px', padding: '20px', maxWidth: '500px', margin: '0 auto 40px auto', backgroundColor: '#2d2d2d' }}>
        <h3 style={{ textAlign: 'center', marginBottom: '20px' }}>Add New Office</h3>

        <div style={{ display: 'flex', alignItems: 'center', marginBottom: '15px', justifyContent: 'center' }}>
          <label style={{ width: '130px', textAlign: 'right', marginRight: '10px' }}>Office Number:</label>
          <input
            type="number"
            value={offNumber}
            onChange={(e) => setOffNumber(e.target.value)}
            style={{ padding: '8px', width: '200px', borderRadius: '4px', border: '1px solid #555', backgroundColor: '#444', color: '#fff' }}
          />
        </div>

        <div style={{ display: 'flex', alignItems: 'center', marginBottom: '20px', justifyContent: 'center' }}>
          <label style={{ width: '130px', textAlign: 'right', marginRight: '10px' }}>Office Name:</label>
          <input
            type="text"
            value={name}
            onChange={(e) => setName(e.target.value)}
            style={{ padding: '8px', width: '200px', borderRadius: '4px', border: '1px solid #555', backgroundColor: '#444', color: '#fff' }}
          />
        </div>

        <div style={{ textAlign: 'center' }}>
          <button onClick={saveOffice} style={{ padding: '10px 20px', backgroundColor: '#a8e6cf', color: '#000', border: 'none', borderRadius: '4px', cursor: 'pointer', fontWeight: 'bold' }}>
            Save Office
          </button>
        </div>
      </div>

      <hr style={{ borderColor: '#444', marginBottom: '30px' }} />

      {/* Search Section */}
      <div style={{ textAlign: 'center', marginBottom: '40px' }}>
        <h3 style={{ marginBottom: '15px' }}>Search Offices</h3>
        <div style={{ display: 'flex', justifyContent: 'center', gap: '10px' }}>
          <input
            type="text"
            placeholder="Enter office name or number..."
            value={searchKeyword}
            onChange={(e) => setSearchKeyword(e.target.value)}
            style={{ padding: '8px', width: '300px', borderRadius: '4px', border: '1px solid #555', backgroundColor: '#444', color: '#fff' }}
          />
          <button onClick={handleSearch} style={{ padding: '8px 15px', backgroundColor: '#f1f1f1', color: '#000', border: 'none', borderRadius: '4px', cursor: 'pointer' }}>
            Search
          </button>
          <button onClick={() => { setSearchKeyword(""); getOffices(); }} style={{ padding: '8px 15px', backgroundColor: '#f1f1f1', color: '#000', border: 'none', borderRadius: '4px', cursor: 'pointer' }}>
            Show All Offices
          </button>
        </div>
      </div>

      {/* Table Section - UPDATED STYLING HERE */}
      <div style={{ maxWidth: '800px', margin: '0 auto' }}>
        <h3 style={{ textAlign: 'center', marginBottom: '15px' }}>Available Offices</h3>
        <table style={{ width: '100%', borderCollapse: 'collapse', backgroundColor: '#333', color: '#fff' }}>
          <thead>
            <tr style={{ backgroundColor: '#444' }}>
              <th style={{ padding: '12px', border: '1px solid #555' }}>Office Number</th>
              <th style={{ padding: '12px', border: '1px solid #555' }}>Office Name</th>
              <th style={{ padding: '12px', border: '1px solid #555' }}>Action</th>
            </tr>
          </thead>
          <tbody>
            {offices.length > 0 ? (
              offices.map((office) => (
                <tr key={office.id} style={{ textAlign: 'center', backgroundColor: '#2a2a2a' }}>
                  <td style={{ padding: '12px', border: '1px solid #555' }}>{office.officeNumber}</td>
                  <td style={{ padding: '12px', border: '1px solid #555' }}>{office.name}</td>
                  <td style={{ padding: '12px', border: '1px solid #555' }}>
                    <button disabled style={{ padding: '6px 12px', marginRight: '10px', backgroundColor: '#555', color: '#aaa', border: 'none', borderRadius: '4px', cursor: 'not-allowed' }}>
                      Update
                    </button>
                    <button
                      onClick={() => deleteOffice(office.officeNumber)}
                      style={{ padding: '6px 12px', backgroundColor: '#ff6b6b', color: '#fff', border: 'none', borderRadius: '4px', cursor: 'pointer' }}
                    >
                      Delete
                    </button>
                  </td>
                </tr>
              ))
            ) : (
              <tr>
                <td colSpan="3" style={{ padding: '20px', textAlign: 'center', border: '1px solid #555', backgroundColor: '#2a2a2a' }}>
                  No offices found.
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </div>

    </div>
  );
}

export default Office;