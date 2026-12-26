# 自由剪流 / MoreFreeStreamClip

A personal fork of [pisces312/StreamClip](https://github.com/pisces312/StreamClip) (轻剪辑), based on upstream 2.3.1 (`d5df09e`). See the original repository for the full feature description.

[pisces312/StreamClip](https://github.com/pisces312/StreamClip)（轻剪辑）的个人修改版，基于上游 2.3.1（`d5df09e`）。上游的完整功能说明见原仓库。

## ✨ 本仓库新增的功能 / Added in this fork

### 自定义命令页 / Custom command tab

- **常用命令 / Saved commands**：把常用的 FFmpeg / FFprobe 命令存成条目，之后从列表里点一下就填回命令框；可删除，同名保存直接覆盖。
- **选输入文件、选输出目录 / Pick input file, pick output folder**：用系统文件选择器选文件，解析出的真实路径自动写回命令，不用再手打绝对路径。

### 无损截取 / Lossless trim

- **无损截取2 / Lossless Trim 2**：该页面的代码原本就在仓库里，但没有放进默认标签列表，现已加入默认标签。

## 🔧 相较原仓库的改动 / Changes against upstream

| 改动 | 说明 |
| --- | --- |
| 独立包名与显示名 | `applicationId` 改为 `com.tby.streamclip`，显示名改为「自由剪流」，可与正版 StreamClip 并存安装 |
| 常用命令改为列表 | 下拉只在选中项变化时回调，重复点同一条没有反应；改为列表后每次点击都会把保存的命令填回命令框 |
| 存为常用不预填名称 | 名称框为空，同名仍然直接覆盖 |
| 输入框不被软键盘遮挡 | 命令输入框移到页面顶部并改为固定高度，其余控件挪到它下面 |
| 无损截取2 进入默认标签 | `TabOrderManager.DEFAULT_ORDER` 加入 `trim2` |

`namespace` 仍为 `com.pisces312.streamclip`，代码包名没有改动。

---

## 📄 许可 / License

本项目基于 [GPL-3.0](LICENSE) 发布，完整遵循该协议要求：

- **ffmpeg-kit 源码**：[github.com/pisces312/ffmpeg-kit](https://github.com/pisces312/ffmpeg-kit)
- **ffmpeg 源码**：[github.com/pisces312/FFmpeg](https://github.com/pisces312/FFmpeg)

对应源码与本项目使用完全相同的 GPL-3.0 许可证，可自由获取、修改和分发。
