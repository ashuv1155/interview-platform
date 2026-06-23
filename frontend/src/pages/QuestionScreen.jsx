import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import api from '../services/api';
import { Terminal, Send, ChevronRight, Award, MessageSquareCode } from 'lucide-react';

const QuestionScreen = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const [questions, setQuestions] = useState([]);
  const [currentIndex, setCurrentIndex] = useState(0);
  const [answerText, setAnswerText] = useState('');
  const [submitting, setSubmitting] = useState(false);
  const [showFeedbackModal, setShowFeedbackModal] = useState(false);
  const [evaluation, setEvaluation] = useState(null);

  useEffect(() => {
    const saved = sessionStorage.getItem(`questions_${id}`);
    if (saved) {
      setQuestions(JSON.parse(saved));
    } else {
      navigate('/interview/select');
    }
  }, [id, navigate]);

  if (questions.length === 0) {
    return (
      <div className="min-h-[60vh] flex items-center justify-center text-gray-400">
        Loading interview questions...
      </div>
    );
  }

  const currentQuestion = questions[currentIndex];

  const handleSubmitAnswer = async () => {
    if (!answerText.trim()) return;
    setSubmitting(true);

    try {
      const response = await api.post('/api/answers/save', {
        interviewId: Number(id),
        questionId: currentQuestion.id,
        answerText: answerText,
      });

      setEvaluation(response.data);
      setShowFeedbackModal(true);
    } catch (err) {
      console.error('Error submitting answer', err);
    } finally {
      setSubmitting(false);
    }
  };

  const handleNext = () => {
    setShowFeedbackModal(false);
    setAnswerText('');
    setEvaluation(null);

    if (currentIndex < questions.length - 1) {
      setCurrentIndex(currentIndex + 1);
    } else {
      navigate(`/interview/${id}/result`);
    }
  };

  return (
    <div className="max-w-4xl mx-auto px-6 py-10 relative">
      <div className="flex items-center justify-between mb-8">
        <span className="text-purple-400 font-semibold uppercase tracking-wider text-xs">
          {currentQuestion.technology} • {currentQuestion.difficulty}
        </span>
        <span className="text-slate-500 dark:text-gray-500 text-sm font-medium">
          Question {currentIndex + 1} of {questions.length}
        </span>
      </div>

      <div className="w-full bg-slate-200 dark:bg-gray-900 rounded-full h-1.5 mb-8">
        <div
          className="bg-gradient-to-r from-purple-500 to-indigo-500 h-1.5 rounded-full transition-all duration-300"
          style={{ width: `${((currentIndex + 1) / questions.length) * 100}%` }}
        />
      </div>

      <div className="glass p-8 rounded-2xl border border-gray-200 dark:border-gray-800/80 mb-8 relative overflow-hidden">
        <div className="absolute top-0 left-0 w-1.5 h-full bg-gradient-to-b from-purple-500 to-indigo-500" />
        <h2 className="text-xl md:text-2xl font-bold text-slate-900 dark:text-white leading-relaxed">
          {currentQuestion.questionText}
        </h2>
      </div>

      <div className="space-y-4 mb-8">
        <label className="block text-xs font-semibold text-slate-500 dark:text-gray-400 uppercase tracking-wider">
          Your Response
        </label>
        <textarea
          rows={10}
          value={answerText}
          onChange={(e) => setAnswerText(e.target.value)}
          placeholder="Type your detailed technical explanation here. Include architectures, key concepts, or syntax snippets where applicable..."
          className="w-full bg-white dark:bg-gray-950/40 border border-gray-200 dark:border-gray-800 focus:border-purple-500 focus:ring-1 focus:ring-purple-500 text-slate-900 dark:text-white rounded-2xl p-5 outline-none transition-all placeholder:text-slate-400 dark:placeholder:text-gray-700 text-sm md:text-base leading-relaxed resize-none"
        />
      </div>

      <div className="flex justify-end">
        <button
          onClick={handleSubmitAnswer}
          disabled={submitting || !answerText.trim()}
          className="flex items-center space-x-2 bg-gradient-to-r from-purple-600 to-indigo-600 hover:from-purple-500 hover:to-indigo-500 text-white font-semibold px-8 py-3.5 rounded-xl shadow-lg shadow-purple-500/20 active:scale-[0.98] transition-all disabled:opacity-50 text-sm"
        >
          <Send size={16} />
          <span>{submitting ? 'Evaluating...' : 'Submit Response'}</span>
        </button>
      </div>

      {showFeedbackModal && evaluation && (
        <div className="fixed inset-0 bg-slate-900/60 dark:bg-black/80 backdrop-blur-sm z-50 flex items-center justify-center p-4">
          <div className="glass max-w-xl w-full p-8 rounded-2xl border border-purple-500/20 shadow-2xl relative animate-in fade-in zoom-in duration-200">
            <div className="flex items-center space-x-3 mb-6">
              <div className="p-2.5 bg-purple-500/20 text-purple-600 dark:text-purple-400 rounded-xl border border-purple-500/30">
                <MessageSquareCode size={22} />
              </div>
              <h3 className="text-xl font-bold text-slate-900 dark:text-white">AI Evaluation Score</h3>
            </div>

            <div className="flex items-center space-x-4 mb-6">
              <div className="text-5xl font-black text-purple-600 dark:text-purple-400 bg-purple-500/10 border border-purple-500/20 w-20 h-20 rounded-2xl flex items-center justify-center">
                {evaluation.score}
                <span className="text-xs text-purple-500 font-semibold">/10</span>
              </div>
              <div>
                <div className="text-sm font-semibold text-slate-500 dark:text-gray-400 uppercase tracking-wider">Score Breakdown</div>
                <div className="text-xs text-slate-500 dark:text-gray-500 mt-1">Based on Accuracy, Depth, and Clarity metrics.</div>
              </div>
            </div>

            <div className="bg-white dark:bg-gray-950/50 border border-gray-200 dark:border-gray-800/80 rounded-xl p-5 mb-8 text-sm md:text-base leading-relaxed text-slate-700 dark:text-gray-300 max-h-60 overflow-y-auto">
              <span className="font-semibold text-slate-900 dark:text-white block mb-2">Feedback Summary:</span>
              {evaluation.feedback}
            </div>

            <button
              onClick={handleNext}
              className="w-full flex items-center justify-center space-x-2 bg-gradient-to-r from-purple-600 to-indigo-600 hover:from-purple-500 hover:to-indigo-500 text-white font-bold py-3.5 rounded-xl active:scale-[0.98] transition-all text-sm"
            >
              <span>{currentIndex === questions.length - 1 ? 'Finish & View Scorecard' : 'Next Question'}</span>
              <ChevronRight size={16} />
            </button>
          </div>
        </div>
      )}
    </div>
  );
};

export default QuestionScreen;
