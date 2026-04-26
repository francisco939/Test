package com.example.test.data.repository

import android.content.Context
import com.example.test.data.WordBankManager
import com.example.test.data.model.Word
import com.example.test.data.model.Question
import com.example.test.data.model.User
import com.example.test.data.model.WrongQuestion
import com.example.test.data.model.WordBankItem

class WordRepository(private val context: Context? = null) {
    private val wordBankManager = WordBankManager(context)
    
    // 词库数据
    private val wordDB by lazy {
        wordBankManager.getAllWords().mapIndexed { index, item ->
            Word(
                id = index + 1,
                name = item.word,
                pinyin = item.pinyin,
                definition = item.meaning,
                pos = item.type,
                synonyms = emptyList(),
                antonyms = emptyList(),
                examples = listOf(item.correctSentence)
            )
        }
    }

    // 问题数据
    private val questionList by lazy {
        wordBankManager.getAllWords().mapIndexed { index, item ->
            val options = mutableListOf(item.correctSentence)
            options.addAll(item.wrongSentences)
            options.shuffle()
            val correctIndex = options.indexOf(item.correctSentence)
            
            Question(
                wordId = index + 1,
                word = item.word,
                pinyin = item.pinyin,
                options = options,
                correct = correctIndex,
                explanation = "${item.meaning}，${item.correctSentence}"
            )
        }
    }

    // 用户数据
    private val user = User()

    // 收藏列表
    private val favorites = mutableSetOf(1, 3)

    // 错题列表
    private val wrongList = mutableListOf<WrongQuestion>()

    // 获取所有词语
    fun getAllWords(): List<Word> = wordDB

    // 根据ID获取词语
    fun getWordById(id: Int): Word? = wordDB.find { it.id == id }

    // 获取所有问题
    fun getQuestions(): List<Question> = questionList

    // 获取用户信息
    fun getUser(): User = user

    // 获取收藏列表
    fun getFavorites(): Set<Int> = favorites

    // 切换收藏状态
    fun toggleFavorite(wordId: Int): Boolean {
        return if (favorites.contains(wordId)) {
            favorites.remove(wordId)
            false
        } else {
            favorites.add(wordId)
            true
        }
    }

    // 添加错题
    fun addWrongQuestion(question: Question, userChoice: Int) {
        wrongList.add(WrongQuestion(question, userChoice))
    }

    // 获取错题列表
    fun getWrongList(): List<WrongQuestion> = wrongList

    // 搜索词语
    fun searchWords(keyword: String): List<Word> {
        return wordDB.filter {
            it.name.contains(keyword) || it.definition.contains(keyword)
        }
    }

    // 获取热门词语
    fun getHotWords(): List<String> {
        return listOf("静谧", "一心一意", "兴高采烈", "和蔼", "全神贯注")
    }

    // 获取最近搜索
    fun getRecentSearches(): List<String> {
        return listOf("一心一意", "兴高采烈", "和蔼")
    }

    // 获取分类列表
    fun getCategories(): List<String> {
        return wordBankManager.getAllCategories().toList()
    }
    
    // 获取 WordBankManager 实例，用于外部操作题库
    fun getWordBankManager(): WordBankManager {
        return wordBankManager
    }
}
