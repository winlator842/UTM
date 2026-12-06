# UTM for Android 🖥️

把 [UTM](https://github.com/utmapp/UTM) 的界面层和配置层移植到 Android。

## 移植策略

- ​**​QEMU 底层不动​**​：复用 QEMU aarch64 二进制
- ​**​SwiftUI → Jetpack Compose​**​：重写 UI 层
- ​**​Configuration → Kotlin data class​**​：翻译配置模型
- ​**​CocoaSpice → VNC over WebSocket/JNI​**​：替代 macOS 显示方案

## 当前进度

| 模块 | 状态 | 说明 |
|------|------|------|
| PORTING_PLAN.md | ✅ | 移植计划文档 |
| android-config/ | ✅ | VMConfig 数据类 |
| android-services/ | ✅ | ViewModel + 状态机 + QEMU 进程管理 |
| android-platform/ | ✅ | Compose UI（列表页 + 设置页 + VNC占位） |
| VNC 真实渲染 | ⬜ | 需接入 libvncclient |
| Gradle 工程 | ⬜ | 补 build.gradle.kts 即可编译 |

## 后续 Roadmap

1. 接入真实 VNC 渲染（libvncclient JNI / noVNC WebView）
2. 写 Gradle Android 工程骨架
3. 实现磁盘镜像选择 + ISO 加载
4. 加入剪贴板同步、键鼠映射

## License

原项目 MIT License，本移植同样遵循 MIT。
