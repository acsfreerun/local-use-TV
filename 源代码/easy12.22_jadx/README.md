# easy12.22.jar 反编译产物

- 源文件：`../easy12.22.jar`（内含 `classes.dex`，Android Dalvik 字节码，SHA1 见 META-INF/MANIFEST.MF）
- 反编译工具：jadx 1.5.7（GitHub: skylot/jadx），运行于 Temurin JRE 17
- 运行参数：`jadx --config none -d out -j 4 --show-bad-code --add-debug-lines input.jar`
- 编译产物：2058 个 .java 文件（含 jadx 按原始包结构展开的内部类/匿名类）

## 目录说明

- `sources/`：jadx 直接还原的 Java 源码（主产物，保持原始包名与混淆后的类名）
- `resources/`：jar 内非代码资源（仅 META-INF 签名与清单文件）
- `fallback_raw/`：对 jadx 无法完成结构化还原的 17 个类，使用 `-m fallback --comments-level debug` 重新导出的“原始指令级”版本。此版本不做控制流重建，直接给出寄存器级指令，但保证每个方法的方法体完整无省略，用于与 `sources/` 对照核查或补齐无法还原的方法。

## 已知反编译受限点（原始信息未丢失，均在 fallback_raw 中有完整指令版）

1. 7 个方法触发 jadx 内部限制，`sources/` 中以 `Method not decompiled` 占位：
   - `com.github.catvod.spider.XBPQ#playerContent$EasyParse`（类型推断更新次数超限）
   - `com.github.catvod.spider.merge.C0.d0.b#a0()`（区域数量超限）
   - `com.github.catvod.spider.merge.C0.e0.P#g()`（RegionMaker StackOverflow）
   - `com.github.catvod.spider.merge.FM.M.P#i()`（RegionMaker StackOverflow）
   - `com.github.catvod.spider.merge.I.f#i()`（RegionMaker StackOverflow）
   - `com.github.catvod.spider.merge.js.b.e#compare(Object,Object)`（方法代码生成错误）
   - `com.github.catvod.spider.merge.js.p.w#d(r0,c)`（IfRegionVisitor 异常）
2. 13 处 `Code decompiled incorrectly` 警告分布在 16 个类中，代码仍已输出，但个别语句为 jadx 的最佳努力还原，语义需以 `fallback_raw/` 对应类为准。
