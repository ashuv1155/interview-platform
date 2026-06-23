import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import api from '../services/api';
import { Award, ChevronLeft, GraduationCap, RefreshCw, Star, ThumbsUp } from 'lucide-react';

const ResultScreen = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const [result, setResult] = useState(null);
  const [answers, setAnswers] = useState([]);
  const [questions, setQuestions] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchResultDetails = async () => {
      try {
        const resultRes = await api.get(`/api/results/${id}`);
        setResult(resultRes.data);

        const answersRes = await api.get(`/api/answers/interview/${id}`);
        setAnswers(answersRes.data);

        const savedQuestions = sessionStorage.getItem(`questions_${id}`);
        if (savedQuestions) {
          setQuestions(JSON.parse(savedQuestions));
        }
      } catch (err) {
        console.error('Error fetching result scorecard details', err);
      } finally {
        setLoading(false);
      }
    };

    fetchResultDetails();
  }, [id]);

  if (loading) {
    return (
      <div className="min-h-[60vh] flex flex-col items-center justify-center text-gray-400">
        <div className="animate-spin inline-block w-8 h-8 border-4 border-purple-500 border-t-transparent rounded-full mb-4"></div>
        <p>Compiling your AI scorecard metrics...</p>
      </div>
    );
  }

  if (!result) {
    return (
      <div className="min-h-[60vh] flex flex-col items-center justify-center text-gray-400">
        <p>Could not load results for this session.</p>
        <button onClick={() => navigate('/')} className="mt-4 text-purple-400 hover:underline">
          Return to Dashboard
        </button>
      </div>
    );
  }

  return (
    <div className="max-w-5xl mx-auto px-6 py-10">
      <button
        onClick={() => navigate('/')}
        className="flex items-center space-x-1.5 text-slate-500 dark:text-gray-400 hover:text-slate-800 dark:hover:text-white transition-colors mb-8 font-medium text-sm"
      >
        <ChevronLeft size={16} />
        <span>Back to Dashboard</span>
      </button>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-10">
        <div className="glass p-8 rounded-3xl border border-purple-500/20 text-center flex flex-col items-center justify-center relative overflow-hidden">
          <div className="absolute top-0 right-0 w-32 h-32 bg-purple-500/10 rounded-full blur-3xl" />
          <h3 className="text-sm font-semibold text-purple-600 dark:text-purple-400 uppercase tracking-wider mb-4">Overall Score</h3>
          <div className="text-6xl font-black text-slate-900 dark:text-white mb-2">{result.totalScore}%</div>
          <div className="flex items-center space-x-1 text-xs text-purple-600 dark:text-purple-300 bg-purple-600/15 border border-purple-500/20 px-3 py-1 rounded-full">
            <Star size={12} fill="currentColor" />
            <span>Scale out of 100</span>
          </div>
        </div>

        <div className="glass p-8 rounded-3xl border border-blue-500/20 text-center flex flex-col items-center justify-center relative overflow-hidden">
          <div className="absolute top-0 right-0 w-32 h-32 bg-blue-500/10 rounded-full blur-3xl" />
          <h3 className="text-sm font-semibold text-blue-600 dark:text-blue-400 uppercase tracking-wider mb-4">Assigned Grade</h3>
          <div className="text-7xl font-black bg-gradient-to-br from-blue-600 to-indigo-600 dark:from-blue-400 dark:to-indigo-400 bg-clip-text text-transparent mb-2">
            {result.grade}
          </div>
          <span className="text-xs text-slate-500 dark:text-gray-400 font-medium">Evaluation Standard</span>
        </div>

        <div className="glass md:col-span-1 p-8 rounded-3xl border border-gray-200 dark:border-gray-800 flex flex-col justify-center text-left">
          <h3 className="text-sm font-semibold text-slate-500 dark:text-gray-400 uppercase tracking-wider mb-3 flex items-center space-x-2">
            <ThumbsUp size={16} className="text-emerald-400" />
            <span>AI Review Summary</span>
          </h3>
          <p className="text-slate-700 dark:text-gray-300 text-sm leading-relaxed">{result.overallFeedback}</p>
        </div>
      </div>

      <h2 className="text-2xl font-bold text-slate-900 dark:text-white mb-6">Detailed Response Report</h2>
      <div className="space-y-6">
        {answers.map((ans, idx) => {
          const matchedQuestion = questions.find((q) => q.id === ans.questionId);
          return (
            <div key={ans.id} className="glass p-6 rounded-2xl border border-gray-200 dark:border-gray-800/80">
              <div className="flex items-start justify-between gap-4 mb-4">
                <div className="space-y-1">
                  <span className="text-xs font-semibold text-purple-400 uppercase tracking-wider">
                    Question {idx + 1}
                  </span>
                  <h4 className="text-lg font-bold text-slate-900 dark:text-white leading-relaxed">
                    {matchedQuestion ? matchedQuestion.questionText : 'Interview Question details'}
                  </h4>
                </div>
                <div className="text-2xl font-black text-purple-650 dark:text-purple-400 bg-purple-500/10 border border-purple-500/20 px-3 py-1 rounded-xl shrink-0 flex items-baseline">
                  {ans.score}
                  <span className="text-[10px] text-purple-500 font-bold ml-0.5">/10</span>
                </div>
              </div>

              <div className="bg-slate-100 dark:bg-gray-950/40 border border-slate-200 dark:border-gray-900 rounded-xl p-4 mb-4">
                <div className="text-xs font-semibold text-slate-500 dark:text-gray-500 uppercase tracking-wider mb-2">Your Answer:</div>
                <p className="text-slate-700 dark:text-gray-300 text-sm leading-relaxed whitespace-pre-line">{ans.answerText}</p>
              </div>

              <div className="bg-purple-50 dark:bg-purple-950/10 border border-purple-200/50 dark:border-purple-900/20 rounded-xl p-4">
                <div className="text-xs font-semibold text-purple-600 dark:text-purple-400 uppercase tracking-wider mb-2">AI Feedback:</div>
                <p className="text-slate-700 dark:text-gray-300 text-sm leading-relaxed">{ans.feedback}</p>
              </div>
            </div>
          );
        })}
      </div>
    </div>
  );
};

export default ResultScreen;
