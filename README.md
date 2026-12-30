# Excel Assistant

用 Kotlin 和 Spring Boot 构建的本地电商对账工具。目标是核对平台订单和仓库出库明细，让每条差异都能追溯到两份表格中的原始行。

目前是可运行的最小工程。已经包含应用入口、Gradle Wrapper 和 Spring 上下文测试。还没有读写 Excel、计算差异或调用模型。

## 在本机运行

准备 JDK 21。首次构建会下载 Gradle 和项目依赖，无需单独安装 Gradle。无需数据库、网店账号或模型密钥。

在仓库根目录运行以下命令。

```sh
./gradlew clean build
java -jar build/libs/excel-assistant-0.0.1-SNAPSHOT.jar
```

Windows PowerShell 中将 `./gradlew` 换成 `.\gradlew.bat`。启动日志出现 `Started ExcelAssistantApplicationKt` 后，程序正常退出。当前版本没有常驻服务或网页。

只运行测试时使用 `./gradlew test`。

## 计划中的处理流程

1. 在本地读取两份 Excel，保留文本编号和来源行号。
2. 确认列名含义，用确定的业务规则匹配明细，单列有歧义的记录。
3. 生成可复核的差异报告。后续可选用模型辅助识别列名和解释差异。

请用虚构数据开发和测试。真实订单、输出文件和本地配置应留在仓库之外。
