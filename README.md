<p align="center">
  <img src="public/ftp-pc-readme-card.svg" alt="FTP PC — 把安卓手机变成电脑可访问的 FTP 服务器" width="100%" />
</p>

<p align="center">
  <strong>通过 Wi-Fi 或热点，把安卓手机上的文件共享给 Windows 电脑。</strong><br />
  同时开启最多四个 FTP 服务器，为每个服务器单独选择要共享的存储，然后在电脑上用 FTP 客户端连接。
</p>

> **关于本仓库**：这是 [Vilson1999/FTP-PC](https://github.com/Vilson1999/FTP-PC) 的简体中文汉化 fork，界面文案已全部译为中文，并使用自己的密钥签名发布 APK，可直接覆盖安装后续版本。英文原文见 [README.en.md](README.en.md)。

## 简介

FTP PC 是一款安卓应用，把手机变成局域网内可访问的 FTP 服务器，方便在电脑上传输和管理手机文件。它可以同时运行最多四个 FTP 服务器。

## 功能

| 分类 | 说明 |
| --- | --- |
| **文件共享** | 在同一 Wi-Fi 网络或热点下，与电脑互传文件。 |
| **多服务器** | 最多管理四个 FTP 槽位，默认端口为 **2121–2124**。 |
| **存储选择** | 为每个 FTP 槽位单独指定存储位置，可选内置存储或 SD 卡。 |
| **服务器控制** | 启动、停止服务器，查看运行状态，在主面板上复制 FTP 地址。 |
| **后台运行** | 可选在 FTP 运行时保持应用驻留后台。 |
| **设置** | 可配置只读访问、匿名访问、显示隐藏文件、覆盖行为、传输缓冲区大小等选项。 |

## 截图

<table>
  <tr>
    <td align="center" width="33.33%">
      <img src="public/assets/screenshots/ftp-pc-ftp1.svg" alt="FTP PC 截图 1 —— FTP 1 离线" width="100%" />
    </td>
    <td align="center" width="33.33%">
      <img src="public/assets/screenshots/ftp-pc-ftp2.svg" alt="FTP PC 截图 2 —— FTP 2 离线" width="100%" />
    </td>
    <td align="center" width="33.33%">
      <img src="public/assets/screenshots/ftp-pc-active.svg" alt="FTP PC 截图 3 —— FTP 服务器在线" width="100%" />
    </td>
  </tr>
</table>

## 快速上手

1. 在安卓设备上安装并打开 **FTP PC**。
2. 让手机和电脑连到同一个 Wi-Fi，或者把电脑连到手机开的热点。
3. 在应用里为某个 FTP 槽位选择存储位置，并按提示授予存储权限。
4. 点 **启动**，复制应用显示的 FTP 地址。
5. 在电脑上用 FTP 客户端打开这个地址。传输期间保持同一网络，并让应用里的服务器持续运行。

> **提示：** 默认端口分别是 2121、2122、2123、2124。以应用里显示的地址为准；网络和热点配置会影响电脑能否连上。

## 项目信息

| 分类 | 内容 |
| --- | --- |
| **应用名** | FTP PC |
| **开发者** | [Vilson Sonkar](https://github.com/Vilson1999) |
| **平台** | Android |
| **主要语言** | Kotlin |
| **构建脚本** | Kotlin DSL (Gradle) |
| **最低安卓版本** | Android 9 (API 28) |
| **应用 ID** | `com.ftppc.vilson` |
| **许可证** | GPL-3.0 |

## 构建

需要 Android Studio，或者兼容的 JDK 与 Android SDK。在仓库根目录执行：

```bash
./gradlew assembleDebug
```

APK 输出到 `app/build/outputs/apk/debug/`。

## 本汉化版

- 汉化分支：`zh-cn`；上游分支：`main`
- APK 由 GitHub Actions 自动构建、签名并发布到 [Releases](https://github.com/flykhan/FTP-PC/releases)
- 每天自动检查上游更新，有新提交时自动合并、构建并发布

## 仓库

[在 GitHub 上查看源码](https://github.com/flykhan/FTP-PC)　|　[上游原版](https://github.com/Vilson1999/FTP-PC)