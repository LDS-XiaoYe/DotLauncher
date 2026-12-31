# DotLauncher

Unofficial, minimal Android launcher for ChatGPT Dot. No network permission, accessibility service, or background service.

## 使用方式

- 安装 APK 后，点击桌面的 Dot 图标，直接将 `https://chatgpt.com/dots` 交给官方 ChatGPT 应用（`com.openai.chatgpt`）。
- 从 1.3 开始，可以长按 Dot 图标，选择「添加直达图标」并确认。桌面的固定快捷方式直接启动 ChatGPT，不经过中间 Activity（需要 Android 8.0+；支持情况与桌面有关）。

## 构建

使用 Android Studio 打开本项目，或使用 JDK 17/21、Gradle 8.11.1 和 Android SDK 35：

```sh
gradle assembleDebug
```

输出：`app/build/outputs/apk/debug/app-debug.apk`。

之前交付的版本使用独立签名证书。自行构建的 debug APK 签名不同，无法直接覆盖已签名版本；需要自行签名或卸载旧版后安装。私钥不包含在仓库内。

## 已知问题

HyperOS 测试中，1.2 冷启动的白色闪屏已改善；热启动时仍可能出现短暂白色切换。1.3 固定快捷方式绕过中间 Activity，用户实测仍有热启动闪屏，而原 ChatGPT 图标没有该现象，说明深链接处理可能是原因。此项目无法控制官方应用内部的过渡动画。

## 说明

本项目不是 OpenAI 官方应用，只调用官方 ChatGPT 的公开深链接。当前图标为个人 Dot 头像资源；使用其他头像时可以替换 `app/src/main/res/mipmap-nodpi/ic_launcher.png`。
