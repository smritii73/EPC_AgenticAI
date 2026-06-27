import React, { useState } from 'react';
import axios from 'axios';

function RFISearchPanel() {
  const [query, setQuery] = useState('');
  const [results, setResults] = useState([]);
  const [loading, setLoading] = useState(false);
  const [searched, setSearched] = useState(false);

  const handleSearch = async (e) => {
    e.preventDefault();
    if (!query.trim()) return;

    setLoading(true);
    try {
      const res = await axios.get('http://localhost:8080/api/rfi/search', {
        params: { query }
      });
      setResults(res.data);
      setSearched(true);
    } catch (error) {
      console.error('Error searching RFI:', error);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="panel">
      <div className="search-box">
        <form onSubmit={handleSearch}>
          <input
            type="text"
            placeholder="Search RFI corpus... e.g., 'UPS redundancy', 'lead time', 'certification'"
            value={query}
            onChange={(e) => setQuery(e.target.value)}
          />
          <button type="submit">🔍 Search</button>
        </form>
      </div>

      {loading && <div className="loading">Searching RFI records...</div>}

      {searched && results.length === 0 && (
        <div className="no-results">No RFIs found matching your query.</div>
      )}

      <div className="rfi-results">
        {results.map((rfi, idx) => (
          <div key={idx} className="rfi-card">
            <div className="rfi-header">
              <span className="category">{rfi.category}</span>
              <span className="equipment">{rfi.relatedEquipment}</span>
            </div>
            <div className="rfi-question">
              <strong>Q:</strong> {rfi.question}
            </div>
            <div className="rfi-answer">
              <strong>A:</strong> {rfi.answer}
            </div>
            <div className="rfi-resolution">
              <em>Resolution: {rfi.resolution}</em>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}

export default RFISearchPanel;