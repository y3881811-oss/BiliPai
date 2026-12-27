<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import { fileURLToPath } from 'node:url'
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import { fileURLToPath } from 'node:url'
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import { fileURLToPath } from 'node:url'
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import { fileURLToPath } from 'node:url'
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import { fileURLToPath } from 'node:url'
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import { defineConfig } from 'vitepress'

const rawBase = process.env.VITEPRESS_BASE ?? '/BiliPai/'
const normalizedBase = rawBase.startsWith('/') ? rawBase : `/${rawBase}`
const base = normalizedBase.endsWith('/') ? normalizedBase : `${normalizedBase}/`

export default defineConfig({
  base,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
  vite: {
    server: { fs: { allow: ['../', '../../plugins/tools/', '../../plugins/bpx-cookbook/']
      .map(path => fileURLToPath(new URL(path, import.meta.url))) } }
  },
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
  lang: 'zh-CN',
  title: 'BiliPai 扩展工坊 (Beta)',
  description: 'Beta 公开测试 · 一句话用 AI 造扩展 · 浏览器本地体检 · 手机扫码即装的三材质原生扩展生态',
  cleanUrls: true,
  lastUpdated: true,
  head: [
    ['link', { rel: 'icon', type: 'image/svg+xml', href: `${base}logo.svg` }],
    ['meta', { name: 'theme-color', content: '#e05288' }],
  ],
  themeConfig: {
    logo: '/logo.svg',
    siteTitle: 'BiliPai 扩展工坊',
    search: {
      provider: 'local',
      options: {
        translations: {
          button: { buttonText: '搜索食谱与契约', buttonAriaLabel: '搜索文档' },
          modal: {
            noResultsText: '没有找到相关内容',
            resetButtonTitle: '清空查询',
            footer: { selectText: '跳转', navigateText: '切换', closeText: '关闭' }
          }
        }
      }
    },
    nav: [
      { text: '首页与食谱', link: '/' },
      { text: '在线校验扫码台', link: '/playground' },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
      { text: '六大明星食谱', link: '/cookbook/' },
=======
      { text: '八个插槽示例', link: '/cookbook/' },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
      { text: '八个插槽示例', link: '/cookbook/' },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
      { text: '八个插槽示例', link: '/cookbook/' },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
      { text: '八个插槽示例', link: '/cookbook/' },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
      { text: '八个插槽示例', link: '/cookbook/' },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
      { text: '场景指南', link: '/guides/quickstart' },
      { text: '零门槛投稿', link: '/community/submit' },
      {
        text: '契约与 AI 资产',
        items: [
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
          { text: '.bpx v1 契约字典', link: '/reference/spec' },
=======
          { text: '.bpx v2 契约字典', link: '/reference/spec' },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
          { text: '.bpx v2 契约字典', link: '/reference/spec' },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
          { text: '.bpx v2 契约字典', link: '/reference/spec' },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
          { text: '.bpx v2 契约字典', link: '/reference/spec' },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
          { text: '.bpx v2 契约字典', link: '/reference/spec' },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
          { text: 'AI 开发资产 (llms.txt)', link: '/reference/llms' }
        ]
      }
    ],
    sidebar: {
      '/cookbook/': [
        {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
          text: '六大明星食谱（Cookbook）',
=======
          text: '八个扩展示例（Cookbook）',
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
          text: '八个扩展示例（Cookbook）',
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
          text: '八个扩展示例（Cookbook）',
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
          text: '八个扩展示例（Cookbook）',
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
          text: '八个扩展示例（Cookbook）',
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
          items: [
            { text: '食谱总览与选型', link: '/cookbook/' },
            { text: '1. 去标题党与热点折叠', link: '/cookbook/declickbait' },
            { text: '2. 视频页 AI 省流课代表', link: '/cookbook/ai-summary' },
            { text: '3. 弹弹Play 外挂弹幕混流', link: '/cookbook/external-danmaku' },
            { text: '4. 「冷门宝藏」推荐透镜', link: '/cookbook/hidden-gems-lens' },
            { text: '5. 评论区「指路课代表」置顶', link: '/cookbook/comment-rep' },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            { text: '6. 三材质光学主题装扮', link: '/cookbook/three-material-skin' }
=======
            { text: '6. 三材质光学主题装扮', link: '/cookbook/three-material-skin' },
            { text: '7. 随手摘录', link: '/guides/slots#menu' },
            { text: '8. 评论排版', link: '/guides/slots#composer' }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            { text: '6. 三材质光学主题装扮', link: '/cookbook/three-material-skin' },
            { text: '7. 随手摘录', link: '/guides/slots#menu' },
            { text: '8. 评论排版', link: '/guides/slots#composer' }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            { text: '6. 三材质光学主题装扮', link: '/cookbook/three-material-skin' },
            { text: '7. 随手摘录', link: '/guides/slots#menu' },
            { text: '8. 评论排版', link: '/guides/slots#composer' }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            { text: '6. 三材质光学主题装扮', link: '/cookbook/three-material-skin' },
            { text: '7. 随手摘录', link: '/guides/slots#menu' },
            { text: '8. 评论排版', link: '/guides/slots#composer' }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            { text: '6. 三材质光学主题装扮', link: '/cookbook/three-material-skin' },
            { text: '7. 随手摘录', link: '/guides/slots#menu' },
            { text: '8. 评论排版', link: '/guides/slots#composer' }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
          ]
        }
      ],
      '/guides/': [
        {
          text: '从零到真机',
          items: [
            { text: '3 分钟破冰上手（AI / 在线 / CLI）', link: '/guides/quickstart' },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            { text: '六大原位插槽开发指南', link: '/guides/slots' }
=======
            { text: '八个插槽开发指南', link: '/guides/slots' }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            { text: '八个插槽开发指南', link: '/guides/slots' }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            { text: '八个插槽开发指南', link: '/guides/slots' }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            { text: '八个插槽开发指南', link: '/guides/slots' }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            { text: '八个插槽开发指南', link: '/guides/slots' }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
          ]
        }
      ],
      '/community/': [
        {
          text: '共创飞轮与分发',
          items: [
            { text: '零 Git 表单投稿与自建源', link: '/community/submit' }
          ]
        }
      ],
      '/reference/': [
        {
          text: '契约规范与 AI 资产',
          items: [
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            { text: '.bpx v1 契约与 Schema 字典', link: '/reference/spec' },
=======
            { text: '.bpx v2 契约与 Schema 字典', link: '/reference/spec' },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            { text: '.bpx v2 契约与 Schema 字典', link: '/reference/spec' },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            { text: '.bpx v2 契约与 Schema 字典', link: '/reference/spec' },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            { text: '.bpx v2 契约与 Schema 字典', link: '/reference/spec' },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            { text: '.bpx v2 契约与 Schema 字典', link: '/reference/spec' },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            { text: 'llms.txt 与 IDE Skill 指南', link: '/reference/llms' }
          ]
        }
      ]
    },
    socialLinks: [
      { icon: 'github', link: 'https://github.com/jay3-yy/BiliPai' }
    ],
    outline: {
      level: [2, 3],
      label: '本页目录'
    },
    footer: {
      message: '插件产出结构化语义 · 宿主垄断 MD3 / Miuix / 液态玻璃质感与帧率安全',
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
      copyright: 'BiliPai Open Extension Ecosystem (.bpx v1)'
=======
      copyright: 'BiliPai Open Extension Ecosystem (BPX v2)'
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
      copyright: 'BiliPai Open Extension Ecosystem (BPX v2)'
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
      copyright: 'BiliPai Open Extension Ecosystem (BPX v2)'
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
      copyright: 'BiliPai Open Extension Ecosystem (BPX v2)'
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
      copyright: 'BiliPai Open Extension Ecosystem (BPX v2)'
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
  }
})
