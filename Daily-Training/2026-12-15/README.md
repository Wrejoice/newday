# 物品清单 · 按同名数量排序

预计 40 分钟。你已经实现了按编号和名称排序，这次试着让每件物品的排序位置取决于整份清单。

在 `src/main/java/InventoryRanking.java` 中实现 `rank`。输入的每件物品有唯一整数编号 id 和非空名称 name，输入列表及元素保证非 null。名称区分大小写。

1. 同名物品越多，排得越靠前。
2. 数量相同时，按名称的 String 自然顺序升序。
3. 名称相同时，按 id 升序。
4. 返回新的列表，保留每件物品，不改变原列表。空列表也要支持。

例如输入 4-pen、3-bag、5-book、2-pen、1-book，输出 1-book、5-book、2-pen、4-pen、3-bag。book 和 pen 都有两件，所以先比较名称。

## 在 IDEA 里做题

用 JDK 17 打开本目录的 pom.xml，作为 Maven 项目加载。运行 src/test/java 下的 InventoryRankingTest。初始模板会抛出异常，完成后应通过 4 项测试。也可以在本目录运行 `mvn test`。

提交时只需推送你的实现。想一想，如果每次比较两件物品都遍历整份列表统计数量，会花多少时间？

本题根据已有物品管理练习独立设计。延伸练习可参考 [Exercism Java](https://github.com/exercism/java)（MIT），未复制其代码。
