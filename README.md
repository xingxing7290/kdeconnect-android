# KDE Connect - Android app

## KDE 控制台开发分支

### 下载与配对

- [Android alpha.5：签名 APK](https://github.com/xingxing7290/kdeconnect-android/releases/tag/controlpanel-release-v0.1.0-alpha.5)，支持 Android 6.0 及以上，独立包名，可与官方版共存。
- [Windows alpha.6：x64 安装器](https://github.com/xingxing7290/kdeconnect-kde/releases/tag/controlpanel-release-v0.1.0-alpha.6)。两端均为个人 fork 的公开预览版，不是 KDE 官方发行。
- 安装后，在 Windows 左侧「开启连接」与 Android 设备列表中选择对方，确认配对；然后在电脑的「桌面控制」编辑按钮，从手机的已配对设备页面打开「控制面板」。配对不在官方版与个人版之间共享。

### 当前开发分支

当前 `master` 还包含 [Home Assistant 智能家居](https://github.com/xingxing7290/kdeconnect-kde/blob/master/docs/control-panel/HOME-ASSISTANT.zh-CN.md)和[电脑状态表盘](https://github.com/xingxing7290/kdeconnect-kde/blob/master/docs/control-panel/SYSTEM-INFO.zh-CN.md)。上述公开 APK 和安装器早于这两项功能。开发与构建见[接续指南](docs/control-panel/DEVELOPER-HANDOFF.zh-CN.md)，验收范围见[构建记录](docs/control-panel/BUILD_STATUS.zh-CN.md)。

- 控制面板显示桌面配置并发送按钮操作；需要先在两端配对并启用相应插件。设备断线时可显示缓存，但不会排队执行离线点击。
- 控制面板内可选跟随系统、明亮或黑暗模式，该选择只保存在手机本地；全局设置中的主题选择则影响应用其他界面，两者不是同一个设置。
- 信息表盘的备注、预报和工作进度由桌面配置；工作进度需要桌面端提供约定 JSON 数据源，详见[信息表盘](docs/control-panel/INFO.zh-CN.md)。天气优先显示新鲜的桌面数据，手机可用指定城市或定位作为本地兜底；自动定位可能请求位置权限，并使用 Open-Meteo 服务。

### 历史里程碑（不作为当前版本的测试结果）

2026-11-16 本地工作区自动回归为 51 套件、343 项通过（测试 JVM 临时使用 2 GB 堆；此前一次曾因堆耗尽失败）；当时的 Lint 有 511 项错误级问题。该历史记录不代表当前 `master` 或公开发行包的验收结果。

换机开发请先看[接续指南](docs/control-panel/DEVELOPER-HANDOFF.zh-CN.md)。Android 签名 Release alpha.3 与 Windows Release alpha.4 已公开；以下较早的“仅本地/待推送”描述是历史快照，不覆盖接续指南中的当前状态。

当前 master 的[阶段二十三](docs/control-panel/MILESTONE-23-PANEL-CONTRAST.zh-CN.md) 已修复 Android 主控制页自选背景字色不足和大字号/多提示挤压网格；拥挤时可滚动，按实际标签高度保留图标空间。最终 45 套件/304 项通过，Lint 新报告仍有 493 错误。新 APK 仅本地内部候选，没有更新下方已发布 alpha.3，也未进行实体手机/模拟器或桌面端本轮验证。

当前预览小版本为 [0.1.0-alpha.3](docs/control-panel/PREVIEW-0.1.0-alpha.3.zh-CN.md)：提供新的 Android 调试 APK，包含窄屏/大字表盘与文字对比度修复；[GitHub 下载](https://github.com/xingxing7290/kdeconnect-android/releases/tag/controlpanel-v0.1.0-alpha.3)。Android 298 项、Windows 22/22 通过，Lint 仍有 493 错误。Windows 新 ZIP 仅本地内部使用，桌面源码推送待确认。下方 alpha.1 / alpha.2 及“本轮仅本地”描述为历史阶段记录，以本段和新版说明为准，旧标签及附件不覆盖。

最新[阶段二十二](docs/control-panel/MILESTONE-22-CONTRAST-STARTUP.zh-CN.md) 已修复双端信息表盘次要字色及 Android 浅色离线提示，表盘文字统一 4.5:1 检查通过；Android 298 项、Windows 22/22 通过。新 Windows 内部包还修复首次自检身份就绪和旧版 PowerShell 模块加载问题，三轮无窗口自检通过。Lint 仍有 493 错误，完整无障碍/功能/发行验收未完成；本轮新包仅本地，不覆盖 alpha.2。

当前 master 已[修复小屏大字表盘裁切](docs/control-panel/MILESTONE-21-DIAL-ACCESSIBILITY.zh-CN.md)：Android 全量 45 套件/294 项通过，中英文、最长输入、640dp 窄屏与离线天气检查通过；实际模拟器两倍字号对照及五表盘唤醒通过。Lint 重新生成后仍有 493 错误，完整无障碍和整体验收未完成。本轮新 APK 仅为本地内部候选，已发布 alpha.2 不包含此修复，标签与附件不覆盖。

最新验证见[阶段二十](docs/control-panel/MILESTONE-20-WEATHER-E2E.zh-CN.md)：同一个已发布 APK、配对身份和真实天气快照下，旧桌面包重连后天气不显示，新包正常；新包五表盘空闲/首次触摸仅唤醒也通过。仅补充运行证据，不改 alpha.2 标签或附件；普通 LAN、完整视觉/无障碍、原生操作及发行门槛仍保留。

当前小版本为 [0.1.0-alpha.2](docs/control-panel/PREVIEW-0.1.0-alpha.2.zh-CN.md)：包括默认图标、字体/温度范围裁切和重连天气推送顺序修复。Android 274 项、Windows 22/22 通过；Lint 仍有 493 错误，完整验收未完成。Android 提供调试 APK，Windows 二进制仅本地内部使用，GitHub 提供对应源码。后面的 alpha.1 和阶段十八内容保留为历史记录，以本段和[阶段十九](docs/control-panel/MILESTONE-19-WEATHER-ORDER.zh-CN.md)为当前状态。

当前 master 继续统一验证：[阶段十八](docs/control-panel/MILESTONE-18-VISUAL-DIALS.zh-CN.md) 补四入口/弹窗的两尺寸截图、真实五表盘空闲与首次触摸唤醒，并修复信息表盘温度范围裁切。Android 全量 273 项、Windows 21/21 通过；Lint 仍有 493 项错误。天气缓存重推时序、全部视觉/无障碍、普通 LAN、原生平台动作、多设备长时及发行仍待完成；[视觉对照](docs/control-panel/VISUAL-18-COMPARISON.zh-CN.md) 明确列出设计差异与边界。下方体验版标签和附件保持不变。

现提供 [0.1.0-alpha.1 功能体验版](docs/control-panel/PREVIEW-0.1.0-alpha.1.zh-CN.md)：按用户要求先输出阶段性小版本，当时仅完成打包所需编译与最小核验，不是完整测试或正式发行。Android 调试 APK 见预发布；Windows 为本地内部包，GitHub 提供对应源码，公开二进制发行材料仍待收口。后续开发与验证进度以上方当前 master 记录为准。

本 fork 正在开发与桌面端同步的横屏控制面板：固定 6 x 3 槽位、多页面、应用跟随、音量及空闲表盘。当前处于开发阶段，尚未完成交付或完整测试。

- [需求与参考分析](docs/control-panel/REQUIREMENTS.zh-CN.md)
- [技术方案](docs/control-panel/ARCHITECTURE.zh-CN.md)
- [开发计划与验收进度](docs/control-panel/PLAN.zh-CN.md)
- [控制面板协议](docs/control-panel/PROTOCOL.zh-CN.md)
- [构建与测试记录](docs/control-panel/BUILD_STATUS.zh-CN.md)
- [双端初版与真实联调记录](docs/control-panel/MILESTONE-02.zh-CN.md)
- [智能跟随阶段记录](docs/control-panel/MILESTONE-03.zh-CN.md)
- [双端音量阶段记录](docs/control-panel/MILESTONE-04.zh-CN.md)
- [双端音量使用及验证边界](docs/control-panel/VOLUME.zh-CN.md)
- [图标导入、同步及离线缓存](docs/control-panel/ASSETS.zh-CN.md)
- [图标阶段实现与验证](docs/control-panel/MILESTONE-05.zh-CN.md)
- [空闲表盘与天气说明](docs/control-panel/DIALS.zh-CN.md)
- [基础表盘与天气阶段记录](docs/control-panel/MILESTONE-06.zh-CN.md)
- [Windows 独立目录候选包与验证边界](docs/control-panel/MILESTONE-07-PACKAGING.zh-CN.md)
- [信息表盘、三日预报与最新检查](docs/control-panel/MILESTONE-07-INFO.zh-CN.md)
- [按钮编辑、拖入保护与页面交互检查](docs/control-panel/MILESTONE-08-BUTTONS.zh-CN.md)
- [Android 兼容修复、243 项回归与触摸测试](docs/control-panel/MILESTONE-09-COMPAT.zh-CN.md)
- [隔离模拟器双端配对、执行与重连验证](docs/control-panel/MILESTONE-10-EMULATOR.zh-CN.md)
- [离线进程恢复、图标附件与多页联调](docs/control-panel/MILESTONE-11-RESTORE.zh-CN.md)
- [全功能开发清单与最后统一测试的执行顺序](docs/control-panel/DEVELOPMENT-12-FUNCTIONS.zh-CN.md)
- [原生动作、跟随反馈与三角色音量开发（未测试）](docs/control-panel/DEVELOPMENT-13-NATIVE.zh-CN.md)
- [表盘、外观设置与焦点边界开发（未测试）](docs/control-panel/DEVELOPMENT-14-DIAL-OPTIONS.zh-CN.md)
- [连接、会话与多设备开发（未测试）](docs/control-panel/DEVELOPMENT-15-CONNECTIONS.zh-CN.md)
- [完整功能代码覆盖复核与统一验证入口](docs/control-panel/DEVELOPMENT-GATE-16.zh-CN.md)
- [统一验证第一批结果、269 项及 21/21 与未通过项](docs/control-panel/MILESTONE-16-UNIFIED.zh-CN.md)
- [当前包图标/十页/离线联调与大字体裁切修复](docs/control-panel/MILESTONE-17-E2E-FONT.zh-CN.md)
- [参考视觉、五表盘联调及信息区裁切修复](docs/control-panel/MILESTONE-18-VISUAL-DIALS.zh-CN.md)
- [参考图视觉对照、设计差异及未验收项](docs/control-panel/VISUAL-18-COMPARISON.zh-CN.md)
- [Windows 智能跟随使用说明](docs/control-panel/FOLLOW.zh-CN.md)
- [配套桌面端](https://github.com/xingxing7290/kdeconnect-kde)

原 KDE Connect 功能与上游说明保留如下。

本分支完整本地测试需 JDK 21；Robolectric SDK 37 还需 JVM 参数 `--add-opens=java.base/jdk.internal.access=ALL-UNNAMED`。正式资源已纳入单测，不能用缺资源时的旧测试环境代替当前回归。环境与证据见上述表盘说明和阶段六记录；不改变 APK 的 Java 字节码目标或 Android 最低版本。

KDE Connect is a multi-platform app that allows your devices to communicate (eg: your phone and your computer).

## (Some) Features
- **Shared clipboard**: copy and paste between your phone and your computer (or any other device).
- **Notification sync**: Read and reply to your Android notifications from the desktop.
- **Share files and URLs** instantly from one device to another.
- **Multimedia remote control**: Use your phone as a remote for Linux media players.
- **Virtual touchpad**: Use your phone screen as your computer's touchpad and keyboard.

All this without wires, over the already existing Wi-Fi network, and using TLS encryption.

## About this app

This is a native Android port of the KDE Connect Qt app. You will find a more complete readme about KDE Connect [here](https://invent.kde.org/network/kdeconnect-kde/).

## How to install this app

You can install this app from the [Play Store](https://play.google.com/store/apps/details?id=org.kde.kdeconnect_tp) as well as [F-Droid](https://f-droid.org/repository/browse/?fdid=org.kde.kdeconnect_tp). Note you will also need to install the [desktop app](https://invent.kde.org/network/kdeconnect-kde) for it to work.

## Contributing

A lot of useful information, including how to get started working on KDE Connect and how to connect with the current developers, is on our [KDE Community Wiki page](https://community.kde.org/KDEConnect)

For bug reporting, please use [KDE's Bugzilla](https://bugs.kde.org). Please do not use the issue tracker in GitLab since we want to keep everything in one place.

To contribute patches, use [KDE Connect's Gitlab](https://invent.kde.org/network/kdeconnect-android/).
On Gitlab (as well as on our [old Phabricator](https://phabricator.kde.org/tag/kde_connect/)) you can find a task list with stuff to do and links to other relevant resources.
It is a good idea to also subscribe to the [KDE Connect mailing list](https://mail.kde.org/mailman/listinfo/kdeconnect).

Please know that all translations for all KDE apps are handled by the [localization team](https://l10n.kde.org/). If you would like to submit a translation, that should be done by working with the proper team for that language.

## License
[GNU GPL v2](https://www.gnu.org/licenses/gpl-2.0.html) and [GNU GPL v3](https://www.gnu.org/licenses/gpl-3.0.html)

If you are reading this from GitHub, you should know that this is just a mirror of the [KDE Project repo](https://invent.kde.org/network/kdeconnect-android/).
