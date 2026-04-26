package com.example.test.data

import android.content.Context
import android.util.Log
import com.example.test.data.model.WordBankItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.*

class WordBankManager(private val context: Context?) {
    private val TAG = "WordBankManager"
    private val ASSET_FILE_NAME = "word_bank.json"
    private val SANDBOX_FILE_NAME = "word_bank.json"
    private var wordBank: MutableList<WordBankItem> = mutableListOf()

    init {
        loadWordBank()
    }

    /**
     * 加载题库数据
     * 优先从沙盒目录读取，如果没有则从 assets 目录读取
     * 如果 context 为空，提供示例数据用于预览
     */
    fun loadWordBank(): List<WordBankItem> {
        if (context == null) {
            // 提供示例数据用于预览
            wordBank = mutableListOf(
                WordBankItem(
                    word = "一心一意",
                    pinyin = "yī xīn yī yì",
                    type = "成语",
                    meaning = "心思、意念专一",
                    correctSentence = "他做事情总是一心一意，从不马虎。",
                    wrongSentences = listOf(
                        "他一心一意地同时做三件事。",
                        "只有一心一意才能把字写歪。",
                        "他一边看电视一边一心一意。"
                    ),
                    category = "品质",
                    level = 1
                ),
                WordBankItem(
                    word = "兴高采烈",
                    pinyin = "xìng gāo cǎi liè",
                    type = "成语",
                    meaning = "形容兴致勃勃，情绪热烈",
                    correctSentence = "孩子们兴高采烈地迎接新年的到来。",
                    wrongSentences = listOf(
                        "他兴高采烈地参加了考试，但考了零分。",
                        "听到这个坏消息，他兴高采烈地哭了。",
                        "他兴高采烈地把自己的钱捐给了坏人。"
                    ),
                    category = "情绪",
                    level = 1
                )
            )
            return wordBank
        }

        try {
            // 尝试从沙盒目录读取
            val sandboxFile = File(context.filesDir, SANDBOX_FILE_NAME)
            if (sandboxFile.exists()) {
                val reader = FileReader(sandboxFile)
                val json = reader.readText()
                reader.close()
                val type = object : TypeToken<List<WordBankItem>>() {}.type
                wordBank = Gson().fromJson(json, type)
                Log.d(TAG, "从沙盒目录加载题库成功，共 ${wordBank.size} 条数据")
            } else {
                // 从 assets 目录读取
                val inputStream = context.assets.open(ASSET_FILE_NAME)
                val reader = BufferedReader(InputStreamReader(inputStream))
                val json = reader.readText()
                reader.close()
                val type = object : TypeToken<List<WordBankItem>>() {}.type
                wordBank = Gson().fromJson(json, type)
                Log.d(TAG, "从assets目录加载题库成功，共 ${wordBank.size} 条数据")
                // 保存到沙盒目录
                saveWordBank()
            }
        } catch (e: Exception) {
            Log.e(TAG, "加载题库失败: ${e.message}")
            wordBank = mutableListOf()
        }
        return wordBank
    }

    /**
     * 保存题库数据到沙盒目录
     */
    fun saveWordBank(): Boolean {
        if (context == null) {
            // 预览模式，无法保存数据
            return false
        }
        try {
            val sandboxFile = File(context.filesDir, SANDBOX_FILE_NAME)
            val writer = FileWriter(sandboxFile)
            val json = Gson().toJson(wordBank)
            writer.write(json)
            writer.close()
            Log.d(TAG, "保存题库成功，共 ${wordBank.size} 条数据")
            return true
        } catch (e: Exception) {
            Log.e(TAG, "保存题库失败: ${e.message}")
            return false
        }
    }

    /**
     * 随机获取10题用于每日一练
     */
    fun getRandom10Questions(): List<WordBankItem> {
        return if (wordBank.size <= 10) {
            wordBank.shuffled()
        } else {
            wordBank.shuffled().subList(0, 10)
        }
    }

    /**
     * 按分类获取题目
     */
    fun getQuestionsByCategory(category: String): List<WordBankItem> {
        return wordBank.filter { it.category == category }
    }

    /**
     * 按难度获取题目
     */
    fun getQuestionsByLevel(level: Int): List<WordBankItem> {
        return wordBank.filter { it.level == level }
    }

    /**
     * 添加新词语
     */
    fun addWord(wordItem: WordBankItem): Boolean {
        wordBank.add(wordItem)
        return saveWordBank()
    }

    /**
     * 修改词语
     */
    fun updateWord(wordItem: WordBankItem): Boolean {
        val index = wordBank.indexOfFirst { it.word == wordItem.word }
        if (index != -1) {
            wordBank[index] = wordItem
            return saveWordBank()
        }
        return false
    }

    /**
     * 删除词语
     */
    fun deleteWord(word: String): Boolean {
        val removed = wordBank.removeIf { it.word == word }
        return if (removed) saveWordBank() else false
    }

    /**
     * 获取所有分类
     */
    fun getAllCategories(): Set<String> {
        return wordBank.map { it.category }.toSet()
    }

    /**
     * 获取所有难度级别
     */
    fun getAllLevels(): Set<Int> {
        return wordBank.map { it.level }.toSet()
    }

    /**
     * 获取所有词语
     */
    fun getAllWords(): List<WordBankItem> {
        return wordBank
    }

    /**
     * 搜索词语
     */
    fun searchWords(query: String): List<WordBankItem> {
        return wordBank.filter { it.word.contains(query) || it.meaning.contains(query) }
    }
}