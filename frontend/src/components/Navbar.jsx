import React, { useEffect } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { User, LogOut, Terminal, Award, History } from 'lucide-react';

const Navbar = () => {
  const navigate = useNavigate();
  const userName = localStorage.getItem('user') || 'Candidate';
  const token = localStorage.getItem('token');

  useEffect(() => {
    const mediaQuery = window.matchMedia('(prefers-color-scheme: dark)');
    
    const applyTheme = (isDark) => {
      if (isDark) {
        document.documentElement.classList.add('dark');
        document.body.classList.add('dark');
      } else {
        document.documentElement.classList.remove('dark');
        document.body.classList.remove('dark');
      }
    };

    // Apply initially
    applyTheme(mediaQuery.matches);

    // Listen for system changes
    const handler = (e) => applyTheme(e.matches);
    mediaQuery.addEventListener('change', handler);

    return () => mediaQuery.removeEventListener('change', handler);
  }, []);

  if (!token) return null;

  const handleLogout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    navigate('/login');
  };

  return (
    <nav className="glass sticky top-0 z-50 px-6 py-4 flex items-center justify-between border-b border-gray-200 dark:border-gray-800">
      <div className="flex items-center space-x-3 cursor-pointer" onClick={() => navigate('/')}>
        <div className="p-2 bg-purple-600/20 text-purple-600 dark:text-purple-400 rounded-lg border border-purple-500/30">
          <Terminal size={22} />
        </div>
        <span className="font-bold text-xl bg-gradient-to-r from-purple-600 to-indigo-600 dark:from-purple-400 dark:to-indigo-400 bg-clip-text text-transparent">
          Interview.AI
        </span>
      </div>

      <div className="flex items-center space-x-6">
        <Link to="/" className="text-gray-600 dark:text-gray-300 hover:text-purple-600 dark:hover:text-purple-400 transition-colors flex items-center space-x-1 text-sm font-medium">
          <History size={16} />
          <span>Dashboard</span>
        </Link>
        <Link to="/interview/select" className="text-gray-600 dark:text-gray-300 hover:text-purple-600 dark:hover:text-purple-400 transition-colors flex items-center space-x-1 text-sm font-medium">
          <Award size={16} />
          <span>Start Interview</span>
        </Link>
        <Link to="/profile" className="text-gray-600 dark:text-gray-300 hover:text-purple-600 dark:hover:text-purple-400 transition-colors flex items-center space-x-1 text-sm font-medium">
          <User size={16} />
          <span>{userName}</span>
        </Link>

        <button
          onClick={handleLogout}
          className="text-gray-500 hover:text-red-600 dark:text-gray-400 dark:hover:text-red-400 transition-colors flex items-center space-x-1 text-sm font-medium"
        >
          <LogOut size={16} />
          <span>Logout</span>
        </button>
      </div>
    </nav>
  );
};

export default Navbar;
