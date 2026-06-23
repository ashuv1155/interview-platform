import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import api from '../services/api';
import { Terminal, Award, BookOpen, Layers, Check, ShieldAlert } from 'lucide-react';

const technologies = [
  { name: 'Java', desc: 'Core OOPs, Collections, Multithreading, JVM Memory Management', color: 'from-orange-500/20 to-amber-500/20 border-orange-500/30' },
  { name: 'Spring Boot', desc: 'IoC, Auto-configuration, AOP, REST controllers, JPA & Transactions', color: 'from-green-500/20 to-emerald-500/20 border-green-500/30' },
  { name: 'React', desc: 'Virtual DOM, Reconciliation, Hooks lifecycle, State managers, SSR', color: 'from-blue-500/20 to-indigo-500/20 border-blue-500/30' },
  { name: 'AWS', desc: 'Compute, Networking VPC, S3 Storage, IAM Roles, Lambda serverless', color: 'from-yellow-500/20 to-orange-500/20 border-yellow-500/30' },
  { name: 'DSA', desc: 'Data structures, Big O, Sort/Search, Dynamic Programming, Graphs', color: 'from-red-500/20 to-purple-500/20 border-red-500/30' },
];

const difficulties = ['EASY', 'MEDIUM', 'HARD'];

const InterviewSelection = () => {
  const [selectedTech, setSelectedTech] = useState('');
  const [selectedDiff, setSelectedDiff] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const navigate = useNavigate();

  const handleStart = async () => {
    if (!selectedTech || !selectedDiff) {
      setError('Please choose both a technology stack and difficulty level.');
      return;
    }
    setError('');
    setLoading(true);

    try {
      const response = await api.post('/api/interviews/start', {
        technology: selectedTech,
        difficulty: selectedDiff,
      });
      sessionStorage.setItem(`questions_${response.data.interviewId}`, JSON.stringify(response.data.questions));
      navigate(`/interview/${response.data.interviewId}`);
    } catch (err) {
      setError('Failed to initiate interview session. Check database database configurations.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="max-w-4xl mx-auto px-6 py-12">
      <div className="text-center mb-10">
        <h1 className="text-4xl font-extrabold text-slate-900 dark:text-white tracking-tight">Configure Interview Session</h1>
        <p className="text-slate-500 dark:text-gray-400 mt-2">Select your targeted tech stack and level to launch simulated questions.</p>
      </div>

      {error && (
        <div className="mb-8 p-4 bg-red-900/20 border border-red-500/30 text-red-300 rounded-xl flex items-center space-x-2 text-sm max-w-2xl mx-auto">
          <ShieldAlert size={18} className="shrink-0" />
          <span>{error}</span>
        </div>
      )}

      <h2 className="text-xl font-bold text-slate-900 dark:text-white mb-4 flex items-center space-x-2">
        <BookOpen size={18} className="text-purple-400" />
        <span>1. Select Technology</span>
      </h2>
      <div className="grid grid-cols-1 md:grid-cols-2 gap-4 mb-8">
        {technologies.map((tech) => (
          <div
            key={tech.name}
            onClick={() => setSelectedTech(tech.name)}
            className={`glass-card p-5 rounded-2xl cursor-pointer border text-left relative flex flex-col justify-between h-40 bg-gradient-to-br ${tech.color} ${selectedTech === tech.name ? 'ring-2 ring-purple-500 border-transparent bg-white/55 dark:bg-gray-900/50' : 'border-gray-200 dark:border-gray-800'}`}
          >
            <div>
              <div className="flex items-center justify-between">
                <span className="font-extrabold text-slate-900 dark:text-white text-xl">{tech.name}</span>
                {selectedTech === tech.name && (
                  <div className="p-1 bg-purple-500 text-white rounded-full">
                    <Check size={14} />
                  </div>
                )}
              </div>
              <p className="text-slate-500 dark:text-gray-400 text-xs mt-2 line-clamp-3 leading-relaxed">{tech.desc}</p>
            </div>
          </div>
        ))}
      </div>

      <h2 className="text-xl font-bold text-slate-900 dark:text-white mb-4 flex items-center space-x-2">
        <Layers size={18} className="text-purple-400" />
        <span>2. Select Difficulty</span>
      </h2>
      <div className="grid grid-cols-3 gap-4 mb-10">
        {difficulties.map((diff) => (
          <div
            key={diff}
            onClick={() => setSelectedDiff(diff)}
            className={`glass-card p-4 rounded-xl cursor-pointer text-center font-bold text-sm border ${selectedDiff === diff ? 'bg-purple-600/20 border-purple-500 text-purple-600 dark:text-purple-300 ring-1 ring-purple-500' : 'border-gray-200 dark:border-gray-800 text-slate-500 dark:text-gray-400'}`}
          >
            {diff}
          </div>
        ))}
      </div>

      <div className="text-center">
        <button
          onClick={handleStart}
          disabled={loading}
          className="w-full md:w-auto bg-gradient-to-r from-purple-600 to-indigo-600 hover:from-purple-500 hover:to-indigo-500 text-white font-bold px-10 py-4 rounded-xl shadow-lg shadow-purple-600/20 active:scale-[0.98] transition-all disabled:opacity-50 text-base"
        >
          {loading ? 'Initializing Session...' : 'Start AI Interview'}
        </button>
      </div>
    </div>
  );
};

export default InterviewSelection;
