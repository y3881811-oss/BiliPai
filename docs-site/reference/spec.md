<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
# `.bpx` v1 契约与 Schema 字典

本页是 BiliPai 扩展系统 2.0（`bpxVersion: 1`）的唯一技术规范参考。AI 辅助开发可直接将全量单文件上下文 [`/llms-full.txt`](/llms-full.txt) 投喂给任意大模型。

---

## 1. 交付形态与识别规则

BiliPai 统一安装器支持三种等价的 `.bpx` 载体，用户无需区分导入入口：

| 形态 | 适用场景 | 运行时路径 | 二维码离线直装 |
| :--- | :--- | :--- | :--- |
| **`.bpx.json`** | 纯过滤/改标题规则、纯色板 Token 皮肤 | **Kotlin 原生零分配快路径**（不启动 JS 引擎） | 支持（压后 `≤ 2KB`） |
| **`.bpx.js`** | AI 伴侣、外挂弹幕、算法透镜、评论提炼、跨源频道 | **QuickJS 后台隔离沙盒**（冷启动 `< 3ms`） | 支持（压后 `≤ 2KB`） |
| **`.bpx` (ZIP)** | 带本地图标、进度条游标贴图、Lottie 动效与签名文件的复合包 | 按 `mounts` 自动分流快路径或 QuickJS | 走文件导入或 CLI 局域网直传 |

---

## 2. `manifest` 顶层字段规范

| 字段 | 类型 | 必填 | 校验规则与说明 |
| :--- | :--- | :---: | :--- |
| `bpxVersion` | `1` | 是 | 固定整数 `1` |
| `id` | `string` | 是 | 反向域名格式，正则 `^[a-z0-9]+(\.[a-z0-9_]+){1,4}$`，长度 `5..64`，版本升级保持不变 |
| `name` | `string` | 是 | 展示名称，`1..32` 字符 |
| `version` | `string` | 是 | 标准语义化版本，如 `1.0.0` |
| `description` | `string` | 是 | 一句话核心用途说明，展示在安装核验单与工坊卡片（建议 `≤ 60` 字） |
| `author` | `AuthorInfo` | 是 | 创作者名片信息：`{ name, biliMid?, github?, bio?, avatar? }`；提供 `biliMid` 时，App 内核验单与详情页自动渲染「访问 TA 的 B 站空间」原生跳转按钮 |
| `mounts` | `MountDecl[]` | 是 | 至少声明 1 个挂载插槽，安装核验单据此生成可视化位置预览 |
| `permissions` | `Permissions` | 否 | 最小权限声明；未声明的上下文与网络域名在沙盒层直接拦截 |
| `settings` | `SettingField[]` | 否 | 声明式设置项；宿主自动生成符合 MD3 / Miuix / 液态玻璃规范的配置子页并接入全局设置搜索 |
| `licenseNote` | `string` | 条件 | 当包含 `theme.skin` 插槽或投稿至官方精选源时必填，声明原创或可再分发授权来源 |

---

## 3. 六大宿主插槽（Host Slots）契约总表

| `slot` 枚举值 | 挂载界面位置 | 执行预算与熔断线 | 允许输出的语义模型 |
| :--- | :--- | :--- | :--- |
| `feed.pipe` | 首页推荐、热门、搜索与相关视频流管线 | 批处理 `≤ 16ms` / 20 张卡 | `hide`（隐藏）、`fold`（同类折叠胶囊）、`badge`（毛玻璃角标）、`rewriteTitle`（正则净化标题） |
| `detail.companion` | 视频详情页简介下方「扩展胶囊」→ 半屏玻璃弹窗 | 异步流式 `≤ 15s`（退出页面自动取消） | `markdown`、`timestamps`（点击直跳秒数）、`kv`、`actions`（复制/外部 URI） |
| `player.track` | 播放器进度条区间层、弹幕层、双语字幕轨 | 异步加载 `≤ 10s` | `segments`（跳过/高能标记）、`danmaku`（混流弹幕）、`subtitles`（外挂字幕轨） |
| `home.lens` | 首页顶栏透镜切换器 / 可固定平级频道 Tab | 重排 `≤ 50ms`；跨源请求 `≤ 10s` | `rerank`（候选打分与推荐理由签）或 `channel`（吸顶分类 Chip + 媒体流列表） |
| `community.craft` | 视频评论区顶栏摘要位 & 弹幕选中气泡菜单 | 批处理 `≤ 20ms` | `pinnedCard`（指路/课代表速览卡）、`foldRpids`（刷屏折叠）、弹幕词条释义 |
| `theme.skin` | 首页顶底栏、抽屉、个人页、进度条游标、点赞动效 | 纯资源映射（0 脚本开销） | `light` / `dark` 语义色、`liquidGlass` 折射染色（`tintOpacity: 0.08..0.45`）及声明式素材路径 |

---

## 4. Schema 驱动配置项（`settings`）

无需手写任何 UI 代码，宿主自动按 `AppUiStyle` 与液态玻璃开关渲染原生设置控件：

- `switch`：布尔开关（对应 `AppAdaptiveSwitch`）
- `segment`：2～4 个互斥短选项分段器（对应等宽玻璃/原生分段槽）
- `select`：多选项弹出菜单（对应 `AppGlassMenu`，不在设置页平铺占行）
- `slider`：数值范围滑块（声明 `min`、`max`、`step`、`unit`）
- `text` / `secret`：单行文本或脱敏密钥输入框（`required: true` 时自动出现在安装核验单首屏速配区）
- `stringList`：可增删的关键词/正则词条集合

---

## 5. QuickJS 沙盒桥 API 与安全边界

1. **账号凭证零接触**：`BiliPai.http` 运行在无 Cookie 隔离客户端上，宿主永远不会向第三方扩展暴露 `SESSDATA`、`bili_jct` 或刷新令牌。
2. **主线程与播放器零直连**：扩展无法拿到 `ExoPlayer` 引用；所有进度跳转、轨道挂载均以纯数据指令返回宿主，由宿主切回主线程安全校验后执行。
3. **后台内存自愈**：应用退入后台满 15 秒时，宿主自动销毁空闲 QuickJS Isolate 并释放编译缓存。
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
# BPX v2 扩展开发契约

新扩展使用 BPX v2。宿主负责渲染界面，作者提供规则或脚本。传统内容源 `.bilipai.js` 使用独立的 `BiliPaiPlugin` 和 `requiredApi`（当前支持 1、2）。传统接口使用同步 HTTP、`response.code` 和 `BiliPai.dom.parse`，请勿直接套用 BPX 示例。

## 最小示例

保存为 `hello.bpx.js`。在插件中心导入并启用后，从视频详情快捷菜单触发。省略 `entry` 时，宿主调用 `onAction`。

```js
globalThis.BPX = {
  manifest: {
    bpxVersion: 2,
    id: "community.example.hello",
    name: "查看标题",
    version: "1.0.0",
    author: { name: "示例作者" },
    mounts: [{ slot: "action.menu" }],
    permissions: { videoContext: ["metadata"] }
  },
  handlers: {
    onAction(ctx) { return { toast: ctx.title || "暂无标题" } }
  }
}
```

脚本用可静态提取的字面量声明 `manifest`。纯声明式 `.bpx.json` 顶层直接写清单字段。单文件上限 192 KiB。ID 匹配 `^[a-z0-9]+(\.[a-z0-9_]+){1,4}$`，最多 64 个字符。填写非空 `name`、`author.name` 和至少一个 `mounts`。同一插槽内的挂载 `id` 唯一，默认 `main`。可以补充 `description`、`license` 和 `licenseNote`。

## 版本兼容与迁移

| 字段 | 作用 | 处理方式 |
| --- | --- | --- |
| `bpxVersion` | 协议版本 | 支持 1 和 2。v1 进入兼容维护期，工具给出 `DEPRECATED_BPX_VERSION` 提示，仍可安装。未知协议拒绝加载。历史清单缺省时按 2 处理。 |
| `minAppVersionCode` | 可选的最低应用版本码 | 正整数，上限 2147483647。取作者要求、功能要求与订阅源下限的最大值。v2 源条目下限为 685，评论输入为 686。v1 未指定时 1 表示没有额外要求。 |
| `version` | 扩展自己的发行版本 | 使用 `1.2.0`、`1.2.0-rc.2` 等版本号。相同核心版本下，正式版高于预发布版，数字标识按数值排序，忽略 `+build`。历史清单缺省按 `1.0.0` 处理。 |
| `registryVersion` | 订阅源格式 | 目前为 1，独立于 BPX 协议。缺省按 1 处理。 |

升级扩展时保留原 ID，提高 `version`。使用新增能力时，声明所需最低版本码。订阅列表先检查条目，下载后再检查源码清单。本地文件、粘贴、回退和恢复也检查清单。不兼容的更新不能覆盖当前安装。老客户端可能忽略清单新增字段，发布时务必保留源条目的最低版本码。

- v1 迁移到 v2 时，先保留原处理函数与权限，再分别启用新入口。非详情菜单、生命周期事件和评论脚本按键要求 v2。
- `BiliPai.bpxVersion` 表示宿主支持的最高协议版本，`BiliPai.appVersionCode` 表示应用版本码。早期客户端可能没有这两个属性，可选功能应先检测对应方法是否存在。
- 兼容版本仅新增可选字段。弃用时先在校验器和类型说明中给出替代方案，保留旧协议读取能力。破坏性变更须升级协议并提供迁移说明。当前没有 v1 停用日期。
- 旧皮肤的 `PLAYER_CHROME` 映射到 `PLAYER_PROGRESS`。弹幕时间优先写 `timeSec`，旧 `timeMs` 仍可读取。请勿同时提供两种时间单位。

## 十一个插槽

脚本处理函数接收按权限裁剪的 `ctx` 和类型化 `settings`。下表前八项可以省略 `mount.entry`，也可指定自定义函数名。所有函数都放在 `handlers` 中。

| 插槽 | 默认入口与时限 | 输入与返回 |
| --- | --- | --- |
| `detail.companion` | `onOpenSheet`，25 秒 | 视频元数据、字幕。返回 `{ blocks, title?, pageId?, navigation? }`，可用第三个参数 `emit` 推送完整文档。支持 `markdown`、`timestamps`、`kv`、`callout`、`table`、`form`、`list`、`imageCard`、`actions`。交互按钮/列表/卡片可用 `callbackAction` 和 `callbackPayload` 回传到 `ctx.callback`；`navigation: "push" | "pop" | "replace"` 支持多级页面返回栈。 |
| `action.menu` | `onAction`，10 秒 | 根据 `target` 提供上下文。返回至少一个有效的 `toast`、`copyText`、`openUri`、`sheet`。 |
| `player.track` | `loadTracks`，12 秒 | 视频元数据。返回章节 `markers[{startSec,endSec,label}]`、字幕 `subtitles[{fromSec,toSec,content}]` 或弹幕 `danmaku[{timeSec,text}]`。 |
| `player.control` | `onPlayerEvent`，2 秒（离线） | 仅 BPX v2 脚本。订阅 `player.started`、`player.position`（每 5 秒节流）、`player.paused`、`player.ended`、`player.rateChanged`。返回 `{ action: "none" | "seek" | "setRate" | "pause" | "toast", seekSec?, playbackRate?, toast?, reason? }`。`seek`/`setRate`/`pause` 需声明 `permissions.playerControl: true`，倍速限制 `0.25..3.0` 并执行 1.5 秒冷却与 3 秒去重。 |
| `home.lens` | `rerankCandidates`，2.5 秒 | 最多 60 条 `candidates` 和可选 `consumedBvids`。返回 `[{bvid,score,reasonBadge}]`。仅重排已有候选，不创建频道。 |
| `channel.feed` | `loadChannelFeed`，15 秒 | 仅 BPX v2 脚本。接收 `{ channelId, page, pageSize, cursor?, filter? }`，返回 `{ items: BpxFeedItem[], hasMore?, nextCursor?, emptyHint? }`（最多 100 条；`coverUrl` 须匹配 `networkDomains`，`openUri` 须 `openExternalLink: true`，`bvid` 须为合法 BV 号）。 |
| `search.source` | `search`，10 秒 | 仅 BPX v2 脚本。接收 `{ query, page, pageSize }`，返回 `{ items: BpxFeedItem[], hasMore?, total? }`（校验规则同 `channel.feed`）。 |
| `community.craft` | `enhanceComments`，2.5 秒 | 根据 `comments` 返回 `pinnedCard` 和 `foldRpids`。保留字符串形式的长评论 ID。 |
| `comment.composer` | `composer.tabs`，脚本按键 10 秒 | JSON 支持键盘、颜文字和表情。JS 的 `action: "script"` 按键先用按键 `entry`，否则用挂载 `entry`，至少指定一处。返回 `insertText`、`replaceText`、`choices` 或 `toast`。只编辑草稿，发送由用户决定。 |
| `feed.pipe` | 声明式 `rules` | 使用 hide、fold、badge、rewriteTitle。`fold` 与 `hide` 都会从主列表过滤命中项，`badge` 写入推荐理由。最多 256 条规则，条件深度最多 16，正则最多 512 字符。不调用 JS 批处理函数。 |
| `theme.skin` | 声明式 `skin` | 设置 `surfaces` 与 `tokens.light`、`tokens.dark`、`tokens.liquidGlass`。填写至少 4 字符的 `licenseNote`。若指定 `tintOpacity`，范围为 0.08 至 0.45。 |

## 权限与运行时

- `permissions.videoContext` 允许 `metadata`、`subtitles`、`comments`、`candidates`、`historySummary`、`playbackPosition`。只传当前入口可用的内容。`historySummary` 仅提供已消费的视频 ID 摘要。
- 菜单 `target` 可选 `video_detail`（默认）、`video_card`、`related_video`、`comment`、`player_more`。评论入口需要 `comments` 才能读 `ctx.comment`，播放器入口需要 `playbackPosition` 才能读 `positionMs`。
- `draftRead` 仅在用户点击评论脚本按键时提供 `draft` 与 `selection`。复制和打开 HTTPS 外链分别需要 `clipboardWrite`、`openExternalLink`。`externalPlayback` 为预留权限。
- `BiliPai.http.get/post` 异步返回 `{status,ok,body,headers}`。`streamSse(url, init, onEvent)` 通过回调传递 `{data}`，完成时不返回响应对象。`networkDomains` 最多 64 个精确公网域名。仅允许 HTTPS，禁止通配符、IP、内网和重定向。宿主不提供登录 Cookie。
- `BiliPai.html.parse(html, baseUri?)` 支持 `select`、`selectOne`。`BiliPai.crypto` 提供 md5、sha256、hmacSha256、base64Encode、base64Decode。`storage: true` 开放异步 `BiliPai.storage.get/set/remove`，按账号与扩展隔离，单值最多 64 KiB，最多 128 个键。
- 使用 `BiliPai.log` 或 `console` 记录非敏感信息。独立 QuickJS 进程限制为 24 MiB 内存、1 MiB 栈。没有浏览器 DOM、fetch、WebSocket 或 `BiliPai.ws`。
- `settings` 控件支持 header、divider、switch、segment、select、slider、text、secret、stringList。用 `visibleWhen: {key, equals}` 控制显示。可编辑项的 key 唯一。secret 禁止默认值。密钥不写进源码或日志。
- `permissions.events` 可订阅 installed、updated、enabled、settingsChanged、restored、accountChanged、resumed。实现 `handlers.onEvent({type, version, sequence})`。回调离线运行，限时 2 秒，不提供设置或身份信息，不保证重放。

## 自检与发布

主仓库使用 `plugins/tools/`，独立仓库使用 `scripts/`。以下命令从主仓库根目录执行。

```bash
node plugins/tools/create-bpx.mjs community.example.demo --slot=detail.companion
node plugins/tools/validate-bpx.mjs ./demo --target-app-code=686
node plugins/tools/run-bpx.mjs ./demo/demo.bpx.js --target-app-code=686
```

静态检查不执行扩展。社区工具额外检查源码可读性、疑似混淆和正则风险。使用 `node --test plugins/tools/bpx-compatibility.test.mjs` 可单独检查兼容行为。错误阻止通过，警告保留预览和投稿能力。未提供目标版本时，校验器报告最低要求，试跑器按参考应用版本执行。仅试跑可信代码，Node 模拟器无法代替 QuickJS 的隔离、网络和原生渲染。发布工具 `build-registry.mjs` 自动计算每个条目的最低版本，`--min-app-version-code` 只能提高下限。签名覆盖规范化扩展源码，请把硬性要求写入源码清单。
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
