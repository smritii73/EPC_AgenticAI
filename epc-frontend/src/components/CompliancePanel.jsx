import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer, PieChart, Pie, Cell } from 'recharts';

function CompliancePanel() {
  const [compliance, setCompliance] = useState(null);
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchCompliance();
  }, []);

  const fetchCompliance = async () => {
    setLoading(true);
    try {
      const [compRes, statsRes] = await Promise.all([
        axios.get('http://localhost:8080/api/compliance/check'),
        axios.get('http://localhost:8080/api/compliance/stats')
      ]);
      setCompliance(compRes.data);
      setStats(statsRes.data);
    } catch (error) {
      console.error('Error fetching compliance:', error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) return <div className="loading">Loading compliance data...</div>;

  const severityData = [
    { name: 'Critical', value: stats?.critical || 0, fill: '#ef4444' },
    { name: 'High', value: stats?.high || 0, fill: '#f97316' },
    { name: 'Medium', value: stats?.medium || 0, fill: '#eab308' }
  ];

  return (
    <div className="panel">
      <div className="summary">
        <div className="card critical">
          <h3>🚨 Critical Issues</h3>
          <p className="big-number">{compliance?.critical_count}</p>
        </div>
        <div className="card">
          <h3>⚠️ Total Deviations</h3>
          <p className="big-number">{compliance?.total_deviations}</p>
        </div>
      </div>

      <div className="charts">
        <div className="chart-container">
          <h3>Severity Breakdown</h3>
          <ResponsiveContainer width="100%" height={300}>
            <PieChart>
              <Pie data={severityData} cx="50%" cy="50%" labelLine={false} label>
                {severityData.map((entry, index) => (
                  <Cell key={`cell-${index}`} fill={entry.fill} />
                ))}
              </Pie>
            </PieChart>
          </ResponsiveContainer>
        </div>
      </div>

      <div className="deviations-list">
        <h3>📋 Detailed Deviations</h3>
        {compliance?.deviations.map((dev, idx) => (
          <div key={idx} className={`deviation-card ${dev.severity.toLowerCase()}`}>
            <div className="dev-header">
              <span className="type">{dev.type}</span>
              <span className={`badge ${dev.severity.toLowerCase()}`}>{dev.severity}</span>
            </div>
            <p className="description">{dev.description}</p>
            <p className="recommendation">✓ {dev.recommendation}</p>
          </div>
        ))}
      </div>

      <button className="btn-refresh" onClick={fetchCompliance}>🔄 Re-check Compliance</button>
    </div>
  );
}

export default CompliancePanel;