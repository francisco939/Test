# 词语积累 (Vocabulary Builder)

一个基于 Jetpack Compose 的中文词语学习与积累应用，帮助用户通过每日练习和间隔重复复习来掌握词语的正确用法。

## 功能特性

- **每日练习** — 选择题形式的词语用法练习，根据词语选择正确的例句
- **间隔重复复习** — 基于 SM-2 算法的智能复习调度，帮助巩固记忆
- **词语搜索** — 支持拼音和汉字搜索，展示最近搜索和热门推荐
- **分类浏览** — 按词性和类别浏览词库中的所有词语
- **词语详情** — 查看词语的拼音、释义、词性、同义词、反义词和例句
- **收藏夹** — 收藏感兴趣的词语，方便随时查看
- **错题本** — 自动记录答错的题目，支持逐条管理和复习
- **学习统计** — 追踪学习天数、答题数量和正确率
- **深色模式** — 支持亮色/暗色主题，以及 Material You 动态颜色
- **离线使用** — 完全离线，无需网络连接

## 技术栈

| 类别 | 技术 |
|---|---|
| 语言 | Kotlin 2.2.10 |
| UI 框架 | Jetpack Compose + Material Design 3 |
| 架构模式 | MVVM (Model-View-ViewModel) |
| 构建系统 | Gradle Kotlin DSL + Version Catalog |
| 数据持久化 | SharedPreferences + Gson 序列化 |
| 词库数据 | Assets JSON 文件 |
| 最低 SDK | Android 15 (API 35) |
| 目标 SDK | Android 16 (API 36) |
| AGP | 9.1.1 |
| JDK | Temurin 21 |

## 项目结构

```
Test/
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── assets/
│           │   └── word_bank.json          # 词库数据
│           └── java/com/example/test/
│               ├── MainActivity.kt          # 应用入口
│               ├── data/
│               │   ├── SettingsManager.kt   # 设置管理
│               │   ├── WordBankManager.kt   # 词库加载与编辑
│               │   ├── model/               # 数据模型
│               │   │   ├── Word.kt
│               │   │   ├── WordBankItem.kt
│               │   │   ├── Question.kt
│               │   │   ├── ReviewRecord.kt  # SM-2 复习记录
│               │   │   ├── LearningStats.kt
│               │   │   ├── FavoriteWord.kt
│               │   │   ├── WrongAnswer.kt
│               │   │   └── User.kt
│               │   └── repository/
│               │       ├── WordRepository.kt
│               │       └── LocalDataRepository.kt
│               ├── navigation/
│               │   └── AppNavigation.kt     # 自定义状态导航
│               ├── ui/
│               │   ├── theme/
│               │   │   ├── Color.kt
│               │   │   ├── Theme.kt
│               │   │   └── Type.kt
│               │   ├── components/
│               │   │   └── BottomNavigationBar.kt
│               │   └── screens/
│               │       ├── MainScreen.kt
│               │       ├── HomeScreen.kt
│               │       ├── PracticeScreen.kt
│               │       ├── ReviewScreen.kt
│               │       ├── SearchScreen.kt
│               │       ├── CategoryScreen.kt
│               │       ├── WordDetailScreen.kt
│               │       ├── FavoritesScreen.kt
│               │       ├── WrongBookScreen.kt
│               │       ├── ResultScreen.kt
│               │       ├── ProfileScreen.kt
│               │       └── SettingsScreen.kt
│               └── viewmodel/
│                   ├── PracticeViewModel.kt
│                   ├── SearchViewModel.kt
│                   ├── CategoryViewModel.kt
│                   └── ProfileViewModel.kt
├── gradle/
│   ├── libs.versions.toml          # 版本目录
│   └── wrapper/
├── build.gradle.kts                # 根构建脚本
├── settings.gradle.kts
├── gradle.properties
├── gradlew / gradlew.bat
└── README.md
```

## 架构说明

应用采用 **MVVM** 架构模式：

- **View** — `ui/screens/` 中的 Composable 函数，声明式 UI，无 XML 布局
- **ViewModel** — `viewmodel/` 中的类，扩展 `androidx.lifecycle.ViewModel`，使用 `mutableStateOf` 管理 Compose 响应式状态
- **Model** — `data/model/` 中的数据类，`data/repository/` 提供数据访问层
- **导航** — 基于自定义状态栈的导航（`AppNavigation`），不使用 Jetpack Navigation 组件
- **持久化** — 使用 SharedPreferences + Gson 进行本地存储。收藏、错题、学习统计均通过 `LocalDataRepository` 读写，并以 `StateFlow` 暴露数据

## 数据存储

所有数据存储在本地，无需网络：

- **词库** — `assets/word_bank.json`，首次启动时复制到应用沙盒，支持运行时编辑
- **用户数据** — SharedPreferences + Gson 序列化，包含收藏词语、错题记录、学习统计、SM-2 复习记录和用户设置

## 构建与运行

### 前提条件

- Android Studio (最新版)
- JDK 21
- Android SDK 36

### 构建

```bash
# 编译调试版本
./gradlew assembleDebug

# 运行测试
./gradlew test
```

### 安装

```bash
./gradlew installDebug
```

或直接在 Android Studio 中打开项目并运行。
