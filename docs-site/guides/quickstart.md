# 3 分钟破冰上手：三级创作阶梯

无论你是只想定制一条去标题党规则的普通 B 站用户，还是熟悉 TypeScript 的脚本开发者，都可以选择最顺手的路径在 **3～5 分钟**内跑通第一个 `.bpx` 扩展。

---

## 路径 A：AI 一句话共创流（零编程基础首选）

1. 打开 [**在线校验扫码台**](/playground)，在顶部的「AI 配方生成器」点选你想改造的位置（例如 **「视频页半屏伴侣面板」** 或 **「推荐流净化与角标」**）。
2. 在需求框写下你的想法（例如：`帮我把标题带「震惊」「家人们谁懂」的前缀删掉，并给超过 30 分钟的视频打上「深度长片」角标`），点击 **「复制完整 AI 提示词」**。
3. 把提示词发给 DeepSeek、Claude、豆包或 ChatGPT，复制它吐出的代码块。
4. 粘回 [**在线校验扫码台**](/playground)：
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
   - 若出现校验提示，点击错误卡片右侧的 **「复制 AI 修复指令」** 发回聊天框即可一轮修好；
=======
   - 若出现校验提示，点击错误卡片右侧的 **「复制 AI 修复指令」** 发回聊天框，再检查修改结果；
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
   - 若出现校验提示，点击错误卡片右侧的 **「复制 AI 修复指令」** 发回聊天框，再检查修改结果；
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
   - 若出现校验提示，点击错误卡片右侧的 **「复制 AI 修复指令」** 发回聊天框，再检查修改结果；
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
   - 若出现校验提示，点击错误卡片右侧的 **「复制 AI 修复指令」** 发回聊天框，再检查修改结果；
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
   - 若出现校验提示，点击错误卡片右侧的 **「复制 AI 修复指令」** 发回聊天框，再检查修改结果；
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
   - 校验全绿后，用手机打开 BiliPai 扫描右侧自动生成的 `bilipai://` 二维码，核验权限后即刻原位生效！

---

## 路径 B：浏览器改食谱直出（2 分钟微调）

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
1. 在 [**六大明星食谱**](/cookbook/) 中挑一个最接近你想法的成品，点击 **「在工坊打开并扫码」**。
=======
1. 在 [**八个明星食谱**](/cookbook/) 中挑一个最接近你想法的成品，点击 **「在工坊打开并扫码」**。
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
1. 在 [**八个明星食谱**](/cookbook/) 中挑一个最接近你想法的成品，点击 **「在工坊打开并扫码」**。
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
1. 在 [**八个明星食谱**](/cookbook/) 中挑一个最接近你想法的成品，点击 **「在工坊打开并扫码」**。
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
1. 在 [**八个明星食谱**](/cookbook/) 中挑一个最接近你想法的成品，点击 **「在工坊打开并扫码」**。
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
1. 在 [**八个明星食谱**](/cookbook/) 中挑一个最接近你想法的成品，点击 **「在工坊打开并扫码」**。
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
2. 直接在网页编辑器里改两行关键词、API 域名或主题色值，记得把 `author.name` 和 `author.biliMid` 改成你自己的昵称与 B 站 UID。
3. 右侧二维码会随输入实时更新（压缩体积 `≤ 2048 Bytes` 时支持纯离线扫码；超长脚本或皮肤包点击 **「导出 .bpx 文件」** 发送到手机打开即可）。

---

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
## 路径 C：本地工程化热重载流（进阶开发者）

需要编写多模块逻辑、调试 SSE/WebSocket 或制作包含多张贴图的主题装扮包时，使用仓库自带的 CLI 工具链：

```bash
# 1. 使用脚手架初始化带类型提示的 .bpx 工程
node plugins/tools/create-bpx.mjs community.myname.awesome_ext

# 2. 本地运行与投稿机器人完全一致的静态合规体检
node plugins/tools/validate-bpx.mjs ./awesome_ext
```

=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
## 路径 C：本地 QuickJS 开发推送（进阶开发者）

BPX v2 脚本扩展运行在应用内轻量 **QuickJS 沙盒**（24 MiB 内存上限、原生超时中断、物理无 B 站 Cookie、内置 Jsoup `BiliPai.html.parse` 与原生设置页 DSL）。脚本由独立进程执行。使用仓库自带的 CLI 监听文件变动，保存后在插件中心审查并确认安装。

```bash
# 1. 使用脚手架初始化带 bpx-env.d.ts 完整类型补全的 .bpx v2 工程
node plugins/tools/create-bpx.mjs community.myname.awesome_ext --slot=detail.companion

# 2. 本地运行与官方源准入一致的静态合规体检
node plugins/tools/validate-bpx.mjs ./awesome_ext

# 3. 在调试版插件中心开启「本地开发推送」，保持该页面在前台
adb forward tcp:42691 tcp:42691
# 粘贴页面显示的临时凭证值，避免把凭证写进命令历史
read -rs BPX_DEV_TOKEN
export BPX_DEV_TOKEN
node plugins/tools/dev-push-bpx.mjs ./awesome_ext/awesome_ext.bpx.js --watch
```

凭证在 10 分钟后失效，退出插件中心或应用退到后台时推送停止。安装前可通过「审查源码」核对代码。安装后在「日志 → 离线试运行」查看输出和耗时。试运行使用样例上下文和默认设置，禁用网络和存储，不读取已保存的密钥。

新建菜单动作或订阅扩展事件时，请参阅[挂载位置和生命周期通知](./slots.md)。

### 创作者四条红线

1. **明文可读**：严禁混淆/压缩，保证用户可在源码审查器中逐行核查。
2. **最小权限**：仅在 `permissions.networkDomains` 声明精确域名（禁通配符与内网 IP），仅按需声明 `permissions.storage: true`。复制与打开外部 HTTPS 链接分别声明 `permissions.clipboardWrite` 和 `permissions.openExternalLink`。
3. **密钥隔离**：API Key 等敏感配置必须使用 `type: "secret"`（不可写 `default`，跨设备迁移自动剥离）。
4. **安全与合规**：禁止诱导提供 B 站登录 Cookie、绕过付费授权或接入盗版资源。

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
配合仓库内置的 [`.agents/skills/bpx-authoring/SKILL.md`](https://github.com/jay3-yy/BiliPai/blob/main/.agents/skills/bpx-authoring/SKILL.md) 或 [`/llms-full.txt`](/llms-full.txt)，在 Cursor / Claude Code / Antigravity 中可获得完整的沙盒 API 补全与红线检查。
