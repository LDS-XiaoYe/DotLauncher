# DotLauncher

Unofficial, minimal Android launcher for ChatGPT Dot. No network permission, accessibility service, or background service.

## 使用方式

- 安装 APK 后，点击桌面的 Dot 图标，直接将 `https://chatgpt.com/dots` 交给官方 ChatGPT 应用（`com.openai.chatgpt`）。
- 从 1.3 开始，可以长按 Dot 图标，选择「添加直达图标」并确认。桌面的固定快捷方式直接启动 ChatGPT，不经过中间 Activity（需要 Android 8.0+；支持情况与桌面有关）。

## 已知问题

HyperOS 测试中，1.2 冷启动的白色闪屏已改善；热启动时仍可能出现短暂白色切换。1.3 固定快捷方式绕过中间 Activity，用户实测仍有热启动闪屏，而原 ChatGPT 图标没有该现象，说明深链接处理可能是原因。此项目无法控制官方应用内部的过渡动画。
