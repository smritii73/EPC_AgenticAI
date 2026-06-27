import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './App.css';
import CompliancePanel from './components/CompliancePanel';
import RFISearchPanel from './components/RFISearchPanel';

function App() {
  const [tab, setTab] = useState('compliance');
  const [loading, setLoading] = useState(false);

  return (
    <div className="app">
      <header className="header">
        <h1>🏗️ Data Centre EPC Project Intelligence</h1>
        <p>Real-time Compliance & RFI Search</p>
      </header>

      <nav className="nav">
        <button 
          className={tab === 'compliance' ? 'active' : ''} 
          onClick={() => setTab('compliance')}
        >
          📋 Compliance Checker
        </button>
        <button 
          className={tab === 'rfi' ? 'active' : ''} 
          onClick={() => setTab('rfi')}
        >
          🔍 RFI Search
        </button>
      </nav>

      <main className="main">
        {tab === 'compliance' && <CompliancePanel />}
        {tab === 'rfi' && <RFISearchPanel />}
      </main>
    </div>
  );
}

export default App;