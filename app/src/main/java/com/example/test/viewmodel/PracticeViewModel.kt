package com.example.test.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.test.data.model.Question
import com.example.test.data.model.UserAnswer
import com.example.test.data.repository.LocalDataRepository
import com.example.test.data.repository.WordRepository

open class PracticeViewModel(
    private val repository: WordRepository,
    private val localDataRepository: LocalDataRepository? = null
) : ViewModel() {
    // 从 repository 获取题目数据
    protected val questions = repository.getQuestions()
    protected var _currentQuestionIndex by mutableStateOf(0)
    protected var _selectedOption by mutableStateOf<Int?>(null)
    protected var _answerSubmitted by mutableStateOf(false)
    protected val userAnswers = mutableMapOf<Int, UserAnswer>()

    open fun getCurrentQuestion(): Question = questions[_currentQuestionIndex]
    open fun getCurrentQuestionIndex(): Int = _currentQuestionIndex
    open fun getTotalQuestions(): Int = questions.size
    open fun getSelectedOption(): Int? = _selectedOption
    open fun isAnswerSubmitted(): Boolean = _answerSubmitted

    open fun selectOption(optionIndex: Int) {
        if (!_answerSubmitted) {
            _selectedOption = optionIndex
        }
    }

    open fun submitAnswer(): Boolean {
        val selected = _selectedOption ?: return false
        val currentQuestion = questions[_currentQuestionIndex]
        val isCorrect = selected == currentQuestion.correct

        userAnswers[_currentQuestionIndex] = UserAnswer(
            questionIndex = _currentQuestionIndex,
            selectedOption = selected,
            isCorrect = isCorrect
        )

        if (!isCorrect) {
            // 保存错题到本地数据库
            localDataRepository?.addWrongAnswer(
                wordId = currentQuestion.wordId,
                word = currentQuestion.word,
                pinyin = currentQuestion.pinyin,
                userAnswer = selected,
                correctAnswer = currentQuestion.correct,
                questionContent = currentQuestion.options[selected]
            )
        }

        // 添加到复习记录，用于记忆曲线复习
        localDataRepository?.addReviewRecord(
            wordId = currentQuestion.wordId,
            word = currentQuestion.word,
            pinyin = currentQuestion.pinyin
        )

        _answerSubmitted = true
        return isCorrect
    }

    open fun goToPreviousQuestion() {
        if (_currentQuestionIndex > 0) {
            _currentQuestionIndex--
            _selectedOption = userAnswers[_currentQuestionIndex]?.selectedOption
            _answerSubmitted = _selectedOption != null
        }
    }

    open fun goToNextQuestion() {
        if (_currentQuestionIndex < questions.size - 1) {
            _currentQuestionIndex++
            _selectedOption = userAnswers[_currentQuestionIndex]?.selectedOption
            _answerSubmitted = _selectedOption != null
        }
    }

    open fun isLastQuestion(): Boolean = _currentQuestionIndex == questions.size - 1

    open fun getCorrectAnswerIndex(): Int = questions[_currentQuestionIndex].correct

    open fun getAnswerExplanation(): String = questions[_currentQuestionIndex].explanation

    open fun calculateScore(): Pair<Int, Int> {
        val correctCount = userAnswers.values.count { it.isCorrect }
        val totalCount = userAnswers.size
        return Pair(correctCount, totalCount)
    }

    // 完成练习后记录学习统计
    open fun finishPractice() {
        val correctCount = userAnswers.values.count { it.isCorrect }
        val wrongCount = userAnswers.size - correctCount

        localDataRepository?.recordPracticeResult(correctCount, wrongCount)
    }

    open fun reset() {
        _currentQuestionIndex = 0
        _selectedOption = null
        _answerSubmitted = false
        userAnswers.clear()
    }
}