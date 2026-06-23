import React, { useState, useEffect } from 'react';
import api from '../services/api';
import { User, Mail, Shield, CheckCircle, GraduationCap } from 'lucide-react';

const Profile = () => {
  const userName = localStorage.getItem('user') || 'Candidate';
  const [interviews, setInterviews] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchHistory = async () => {
      try {
        const response = await api.get('/api/interviews/history');
        setInterviews(response.data);
      } catch (err) {
        console.error('Error loading history on profile', err);
      } finally {
        setLoading(false);
      }
    };
    fetchHistory();
  }, []);

  const completedTechs = [...new Set(
    interviews
      .filter((i) => i.status === 'COMPLETED')
      .map((i) => i.technology)
  )];

  return (
    <div className="max-w-4xl mx-auto px-6 py-12">
      <div className="text-center mb-10">
        <h1 className="text-4xl font-extrabold text-white tracking-tight">Your Profile</h1>
        <p className="text-gray-400 mt-2">Manage your account details and review completed competencies.</p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
        <div className="glass p-6 rounded-2xl border border-gray-800 md:col-span-1 flex flex-col items-center text-center">
          <div className="w-24 h-24 bg-purple-500/10 border border-purple-500/20 rounded-full flex items-center justify-center text-purple-400 mb-4">
            <User size={40} />
          </div>
          <h2 className="text-2xl font-bold text-white mb-1">{userName}</h2>
          <div className="flex items-center space-x-1.5 text-xs text-gray-500 mb-6">
            <Shield size={12} className="text-purple-400" />
            <span>Candidate Rank: Mid-level</span>
          </div>

          <div className="w-full text-left space-y-4 pt-6 border-t border-gray-900">
            <div>
              <div className="text-[10px] uppercase font-bold tracking-wider text-gray-500 flex items-center space-x-1.5 mb-1">
                <Mail size={11} />
                <span>Email Address</span>
              </div>
              <span className="text-sm font-medium text-gray-300">
                {localStorage.getItem('email') || 'candidate@interviewai.com'}
              </span>
            </div>
          </div>
        </div>

        <div className="glass p-8 rounded-2xl border border-gray-800 md:col-span-2 text-left">
          <h3 className="text-xl font-bold text-white mb-6 flex items-center space-x-2">
            <GraduationCap size={20} className="text-purple-400" />
            <span>Completed Badges</span>
          </h3>

          {loading ? (
            <p className="text-gray-500 text-sm">Analyzing completed tracks...</p>
          ) : completedTechs.length === 0 ? (
            <div className="text-gray-500 text-sm py-6">
              Complete at least one interview session to unlock your first technology badge!
            </div>
          ) : (
            <div className="grid grid-cols-2 gap-4">
              {completedTechs.map((tech) => (
                <div
                  key={tech}
                  className="bg-purple-600/10 border border-purple-500/20 p-4 rounded-xl flex items-center space-x-3"
                >
                  <CheckCircle size={18} className="text-purple-400 shrink-0" />
                  <span className="font-semibold text-white text-sm">{tech} Verified</span>
                </div>
              ))}
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default Profile;
