import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import api from '../services/api';
import { Award, Calendar, ChevronRight, GraduationCap, Play, Rocket, Sparkles } from 'lucide-react';

const Dashboard = () => {
  const [interviews, setInterviews] = useState([]);
  const [loading, setLoading] = useState(true);
  const [stats, setStats] = useState({ total: 0, avg: 0, highest: 0 });
  const navigate = useNavigate();
  const userName = localStorage.getItem('user') || 'Candidate';

  useEffect(() => {
    const fetchDashboardData = async () => {
      try {
        const historyRes = await api.get('/api/interviews/history');
        const historyData = historyRes.data;
        setInterviews(historyData);

        let totalScoreSum = 0;
        let completedCount = 0;
        let maxScore = 0;

        for (let interview of historyData) {
          if (interview.status === 'COMPLETED') {
            try {
              const res = await api.get(`/api/results/${interview.id}`);
              totalScoreSum += res.data.totalScore;
              maxScore = Math.max(maxScore, res.data.totalScore);
              completedCount++;
            } catch (e) {
              // Result not compiled yet
            }
          }
        }

        setStats({
          total: historyData.length,
          avg: completedCount > 0 ? Math.round(totalScoreSum / completedCount) : 0,
          highest: maxScore,
        });

      } catch (err) {
        console.error('Error fetching dashboard statistics', err);
      } finally {
        setLoading(false);
      }
    };

    fetchDashboardData();
  }, []);

  return (
    <div className="max-w-7xl mx-auto px-6 py-8">
      <div className="flex flex-col md:flex-row md:items-center justify-between mb-10 gap-4">
        <div>
          <h1 className="text-4xl font-extrabold text-slate-900 dark:text-white tracking-tight flex items-center gap-2">
            Hello, {userName} <Sparkles className="text-yellow-500" size={24} />
          </h1>
          <p className="text-slate-600 dark:text-gray-400 mt-2 text-base">
            Track your performance and attempt simulated AI engineering interviews.
          </p>
        </div>
        <button
          onClick={() => navigate('/interview/select')}
          className="flex items-center space-x-2 bg-gradient-to-r from-purple-600 to-indigo-600 hover:from-purple-500 hover:to-indigo-500 text-white font-semibold px-6 py-3.5 rounded-xl shadow-lg shadow-purple-500/20 active:scale-[0.98] transition-all self-start"
        >
          <Play size={18} fill="white" />
          <span>Start New Session</span>
        </button>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-10">
        <div className="glass-card p-6 rounded-2xl relative overflow-hidden">
          <div className="absolute top-0 right-0 w-24 h-24 bg-purple-500/5 rounded-full blur-2xl" />
          <div className="text-sm font-semibold text-purple-600 dark:text-purple-400 uppercase tracking-wider mb-2">
            Interviews Initiated
          </div>
          <div className="text-4xl font-extrabold text-slate-900 dark:text-white flex items-baseline space-x-1">
            <span>{stats.total}</span>
          </div>
          <div className="text-xs text-slate-500 dark:text-gray-500 mt-2 flex items-center space-x-1">
            <Rocket size={14} />
            <span>Practice sessions attempted</span>
          </div>
        </div>

        <div className="glass-card p-6 rounded-2xl relative overflow-hidden">
          <div className="absolute top-0 right-0 w-24 h-24 bg-blue-500/5 rounded-full blur-2xl" />
          <div className="text-sm font-semibold text-blue-600 dark:text-blue-400 uppercase tracking-wider mb-2">
            Average Score
          </div>
          <div className="text-4xl font-extrabold text-slate-900 dark:text-white flex items-baseline space-x-1">
            <span>{stats.avg}%</span>
          </div>
          <div className="text-xs text-slate-500 dark:text-gray-500 mt-2 flex items-center space-x-1">
            <GraduationCap size={14} />
            <span>Target threshold: 80%</span>
          </div>
        </div>

        <div className="glass-card p-6 rounded-2xl relative overflow-hidden">
          <div className="absolute top-0 right-0 w-24 h-24 bg-emerald-500/5 rounded-full blur-2xl" />
          <div className="text-sm font-semibold text-emerald-600 dark:text-emerald-400 uppercase tracking-wider mb-2">
            Highest Score
          </div>
          <div className="text-4xl font-extrabold text-slate-900 dark:text-white flex items-baseline space-x-1">
            <span>{stats.highest}%</span>
          </div>
          <div className="text-xs text-slate-500 dark:text-gray-500 mt-2 flex items-center space-x-1">
            <Award size={14} />
            <span>Keep pushing bounds</span>
          </div>
        </div>
      </div>

      <h2 className="text-2xl font-bold text-slate-900 dark:text-white mb-6">Recent Sessions</h2>
      {loading ? (
        <div className="glass-card p-12 text-center text-gray-500 dark:text-gray-400 rounded-2xl">
          <div className="animate-spin inline-block w-8 h-8 border-4 border-purple-500 border-t-transparent rounded-full mb-4"></div>
          <p>Retrieving performance metrics...</p>
        </div>
      ) : interviews.length === 0 ? (
        <div className="glass-card p-12 text-center text-gray-500 dark:text-gray-400 rounded-2xl">
          <GraduationCap className="mx-auto mb-4 text-gray-400 dark:text-gray-600" size={48} />
          <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">No Interviews Attempted Yet</h3>
          <p className="mb-6 max-w-sm mx-auto text-slate-500 dark:text-gray-400">Initialize your first AI interview session to get started.</p>
          <button
            onClick={() => navigate('/interview/select')}
            className="bg-purple-600/20 text-purple-600 dark:text-purple-400 border border-purple-500/30 font-semibold px-5 py-2.5 rounded-xl hover:bg-purple-600/30 transition-all text-sm"
          >
            Choose Technology
          </button>
        </div>
      ) : (
        <div className="space-y-4">
          {interviews.map((interview) => (
            <div
              key={interview.id}
              className="glass-card p-5 rounded-2xl flex flex-col md:flex-row md:items-center justify-between gap-4"
            >
              <div className="flex items-center space-x-4">
                <div className={`w-3 h-3 rounded-full ${interview.status === 'COMPLETED' ? 'bg-emerald-500' : 'bg-yellow-500'}`} />
                <div>
                  <h3 className="font-bold text-slate-900 dark:text-white text-lg">{interview.technology}</h3>
                  <div className="flex items-center space-x-4 text-xs text-slate-500 dark:text-gray-500 mt-1">
                    <span className="flex items-center space-x-1">
                      <Calendar size={13} />
                      <span>{new Date(interview.startTime).toLocaleDateString()}</span>
                    </span>
                    <span className="bg-slate-200 dark:bg-gray-800 px-2 py-0.5 rounded text-[10px] uppercase font-bold tracking-wider text-slate-600 dark:text-gray-400">
                      {interview.status}
                    </span>
                  </div>
                </div>
              </div>

              {interview.status === 'COMPLETED' ? (
                <button
                  onClick={() => navigate(`/interview/${interview.id}/result`)}
                  className="flex items-center space-x-1 text-purple-600 hover:text-purple-500 dark:text-purple-400 dark:hover:text-purple-300 font-semibold text-sm transition-colors"
                >
                  <span>View Details</span>
                  <ChevronRight size={16} />
                </button>
              ) : (
                <button
                  onClick={() => navigate(`/interview/${interview.id}`)}
                  className="bg-yellow-600/10 dark:bg-yellow-600/20 text-yellow-600 dark:text-yellow-400 border border-yellow-500/30 hover:bg-yellow-600/20 font-semibold text-xs px-4 py-2 rounded-xl transition-all"
                >
                  Resume Session
                </button>
              )}
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

export default Dashboard;
