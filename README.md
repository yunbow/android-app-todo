# To-Doリスト (Kotlin + Android + Jetpack Compose)

Jetpack ComposeとClean Architectureで構築されたタスク管理アプリケーションです。

## 主要機能

### タスク管理
- タスクの追加・編集・削除
- タスクの完了/未完了の切り替え
- タスクの永続化（Room Database）
- 作成日時順での並び替え

### フィルタリング
- **すべて**: 全タスクを表示
- **アクティブ**: 未完了タスクのみ表示
- **完了済み**: 完了タスクのみ表示

### 操作方法
- **FABボタン**: 新しいタスクを追加
- **チェックボックス**: タスクの完了状態を切り替え
- **削除ボタン**: タスクを削除
- **フィルタボタン**: 表示するタスクを絞り込み
- **完了済みをクリア**: 完了済みタスクを一括削除

## 技術スタック

- **Kotlin 2.1.0** - プログラミング言語
- **Jetpack Compose** - UIフレームワーク
- **Material Design 3** - デザインシステム
- **Room 2.8.2** - ローカルデータベース
- **Hilt 2.57.2** - 依存性注入
- **Coroutines & Flow** - 非同期処理
- **Clean Architecture** - アーキテクチャパターン

## プロジェクト構造

```
android-app-todo/
├── app/                          # アプリケーションモジュール
│   └── MainActivity.kt           # エントリーポイント
├── core/                         # 共通モジュール群
│   ├── data/                     # データ層
│   ├── domain/                   # ビジネスロジック
│   └── ui/                       # Reusable UI components
│       ├── component/
│       │   ├── FilterChips.kt    # フィルタチップス
│       │   ├── TodoDialog.kt     # 追加/編集ダイアログ
│       │   ├── TodoItemCard.kt   # Todoアイテムカード
│       │   └── TodoList.kt       # Todoリスト
│       └── theme/                # Material3 theme
└── feature/                      # 機能別モジュール
    └── todo/                     # TODO機能
        ├── model/                # ドメインモデル (TodoItem)
        ├── data/                 # データ層 (Room, Repository)
        ├── domain/               # ビジネスロジック (UseCases)
        └── ui/                   # UI層 (ViewModel, Screen)
```

## スクリプト

```bash
# セットアップ
# Java 11以上が必要
java -version

# ビルド
./gradlew build

# デバッグAPKインストール
./gradlew installDebug

# テスト実行
./gradlew test

# Lintチェック
./gradlew lint
```

## ライセンス

MIT License
