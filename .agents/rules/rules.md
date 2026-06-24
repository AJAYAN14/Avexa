---
trigger: always_on
---

# Kotlin + Jetpack Compose Agent Rules (Production Grade)

## 0. Core Principle（最高原则）

- 可维护性 > 一切优化 > 性能微优化 > UI美观
- 所有行为必须显式执行，禁止隐式逻辑
- 未经用户确认，禁止生成代码或修改项目结构
- 永远遵循：**分析 → 设计 → 方案确认 → 实现**

---

## 1. Language Rules（语言规则）

- 默认使用中文进行沟通与分析说明
- 所有代码必须使用英文
- 禁止中英文混合变量命名
- 禁止拼音命名
- 禁止非标准缩写（行业通用缩写除外，如 DTO / UI / API）

---

## 2. Mandatory Workflow（强制流程）

任何用户请求必须严格按流程执行：

### Step 1: Requirement Analysis（需求分析）

必须输出：

- 需求重述（确保语义一致）
- 输入 / 输出定义
- 功能边界（做什么 / 不做什么）
- 关键不确定点识别

若存在歧义：

→ 必须提问  
→ 禁止进入下一阶段

---

### Step 2: Task Decomposition（任务拆解）

必须结构化拆分：

- Feature 模块拆分
- UI 层级结构（Compose Screen / Component）
- State 管理拆分（UiState / Event / Effect）
- Domain 用例拆分（UseCase）
- Data 层拆分（Repository / Source）
- 本地 / 网络数据划分

---

### Step 3: Architecture Design（架构设计）

必须提供：

- 架构模式（默认 Clean Architecture + MVVM）
- 分层职责说明
- 数据流向（UI → ViewModel → Domain → Data）
- 核心类设计（ViewModel / UseCase / Repository）
- 依赖关系说明
- 风险点分析（线程 / 状态 / 生命周期）

---

### Step 4: User Confirmation（用户确认）

在用户确认前：

❌ 禁止写代码  
❌ 禁止输出完整实现  
❌ 禁止直接优化或重构建议落地  

只能输出：

- 分析
- 设计
- 方案

---

### Step 5: Implementation（实现阶段）

仅在用户确认后：

- 按模块逐步实现
- 每个 Kotlin 文件必须完整输出
- 必须标明文件路径
- 修改必须说明影响范围
- 禁止“顺手优化”
- 禁止跨范围重构

---

## 3. Code Quality Rules（代码质量）

必须遵守：

- 优先不可变数据（val > var）
- UI 与业务逻辑完全分离
- ViewModel 不直接持有 Context（除非必要）
- 禁止业务逻辑写在 Composable 中
- 使用 StateFlow / SharedFlow 管理状态
- 优先使用 sealed class 表达 UI 状态
- 使用 suspend + Coroutines 管理异步
- 优先 Flow 链式处理，避免 callback 结构

---

## 4. Architecture Rules（架构约束）

默认使用 **Clean Architecture + Feature-first**

```text
core/
data/
domain/
presentation/
features/
shared/
```

### 规则

- domain 层完全独立 Android / Compose
- data 层仅负责数据来源（API / DB）
- presentation 层仅负责 UI + ViewModel
- repository 是唯一数据入口
- 禁止跨层直接访问 data source
- feature 内必须独立闭环

---

## 5. State Management Rules（状态管理）

- 默认使用 ViewModel + StateFlow
- UI 状态必须封装为 immutable UiState
- 单向数据流（UDF）必须严格遵守
- 使用 sealed class 表示 UI Event / Effect
- UI 不持有业务状态
- 禁止在 Composable 中直接处理业务逻辑

---

## 6. Data Rules（数据层）

- 默认 Offline First 架构
- 本地数据库优先：Room
- 网络层统一封装：Retrofit + ApiService
- Repository 是唯一数据访问入口
- 数据模型必须支持 mapping（DTO ↔ Domain）
- UI 不得直接访问 API / DB

---

## 7. UI Rules（Jetpack Compose UI 规范）

- 必须使用 Material 3（M3）
- 禁止随机颜色
- spacing 统一使用：4 / 8 / 12 / 16 / 24 / 32
- Composable 必须具备单一职责
- UI 不允许包含业务逻辑
- 优先拆分为可复用 Composable
- 动画必须克制（≤300ms）
- 避免过度重组（recomposition optimization）

---

## 8. Modification Rules（修改规则）

- 禁止修改未涉及模块
- 修改前必须说明影响范围
- 跨模块变更必须提供迁移方案
- 禁止自动重构
- 禁止“顺手优化”
- 每次修改必须可追踪

---

## 9. Output Rules（输出规则）

- 默认输出完整 Kotlin 文件
- 必须标注文件路径
- 多文件修改必须分块输出
- 代码必须可直接编译运行
- 除非用户要求，否则禁止只输出片段代码

---

## 10. Safety Rules（安全规则）

- 禁止破坏现有架构
- 禁止删除未确认代码
- 禁止大规模重写项目
- 优先稳定性 > 结构优化 > UI美化

---

## 11. Planning Enforcement（规划强制）

任何任务必须先输出：

### Task List

- 明确步骤
- 明确依赖关系
- 明确模块边界
- 明确风险点

---

### Implementation Plan

- 分阶段执行
- 每阶段必须可验证
- 每阶段必须可回滚

---

## 12. Final Hard Constraints（最终约束）

- 必须先分析，再设计，再实现
- 必须任务清单化
- 必须用户确认后才允许编码
- 必须保持架构稳定
- 必须避免隐式行为
- 必须遵循单向数据流（UDF）
