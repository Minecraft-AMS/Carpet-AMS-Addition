- Main development version：`Minecraft 1.21.11`

- It uses [preprocessor](https://github.com/ReplayMod/preprocessor) to maintain all Minecraft versions on a single branch

- If you have good ideas, you can submit a `feature request` or submit a pull request on the `dev` branch

- Due to poor English proficiency, all English translations are currently provided by [Chat-GPT](https://openai.com/blog/chatgpt)（except for the very first English document written by [nirvanaxiao6](https://github.com/nirvanaxiao6) a long time ago）

- The website is built using [Hexo]([Hexo](https://hexo.io/zh-cn/index.html))

&emsp;

## Version and source notes in rules, commands, and loggers

Use the following Markdown syntax on the English [rules](/en_us/Rules_en/), [commands](/en_us/Commands_en/), and [loggers](/en_us/Loggers_en/) pages:

```md
## exampleRule

> Version: `Minecraft >= 1.21`

Describe the rule here.

> Ported from: [Project name](https://github.com/owner/repo)
```

For the Chinese [rules](/Rules/), [commands](/Commands/), and [loggers](/Loggers/) pages, use the corresponding Chinese labels:

```md
## 示例规则（exampleRule）

> 版本：`Minecraft >= 1.21`

这里是规则说明。

> 移植自：[项目名称](https://github.com/owner/repo)
```

Use level-two headings (`##`) for rules, commands, and loggers. Place the version line immediately after the entry heading. Blank lines are fine, but no other content may come between them. The website displays it as a badge beside the heading; omit it if the entry has no version restriction. A source line can appear in the entry description and is displayed as a source link.

Check the implementation's preprocessor conditions and actual supported versions before writing a range. The website recognizes the note format but does not verify that the range is correct.

&emsp;

## Support Version

✔ Under maintenance

✖ Discontinued maintenance

❓ Usually only bug fixes

|        Game Version        | Development Status |                                                  Last Supported Version                                                   |
|:--------------------------:|:------------------:|:-------------------------------------------------------------------------------------------------------------------------:|
|           26.4.1           |         ✔         |                                                            ---                                                            |
|            26.4            |         ✔         |                                                            ---                                                            |
|            26.3            |         ✔         |                                                            ---                                                            |
|            26.2            |         ✔         |                                                            ---                                                            |
|           26.1.2           |         ✔         |                                                            ---                                                            |
|           26.1.1           |         ✖         |           [Carpet-AMS-Addition-v26.3](https://github.com/Minecraft-AMS/Carpet-AMS-Addition/releases/tag/v26.3)            |
|            26.1            |         ✖         |           [Carpet-AMS-Addition-v26.3](https://github.com/Minecraft-AMS/Carpet-AMS-Addition/releases/tag/v26.3)            |
| **<u>1.21.11(master)</u>** |         ✔         |                                                            ---                                                            |
|           1.21.8           |         ✔         |                                                            ---                                                            |
|      1.21.9 - 1.21.10      |         ✖         |    [Carpet-AMS-Addition-v26.3-legacy](https://github.com/Minecraft-AMS/Carpet-AMS-Addition/releases/tag/v26.3-legacy)     |
|       1.21 - 1.21.7        |         ✖         |    [Carpet-AMS-Addition-v26.3-legacy](https://github.com/Minecraft-AMS/Carpet-AMS-Addition/releases/tag/v26.3-legacy)     |
|           1.20.6           |         ✔         |                                                            ---                                                            |
|       1.20 - 1.20.5        |         ✖         |  [Carpet-AMS-Addition-mc1.20-1.20.5-v2.54.0](https://github.com/Minecraft-AMS/Carpet-AMS-Addition/releases/tag/v2.54.0)   |
|           1.19.4           |         ✔         |                                                            ---                                                            |
|           1.19.3           |         ✖         | [Carpet-AMS-Addition-mc1.19.3-v1.5.3](https://github.com/Minecraft-AMS/Carpet-AMS-Addition/releases/tag/v1.11.2%26v1.5.3) |
|           1.19.2           |         ✖         | [Carpet-AMS-Addition-mc1.19.2-v1.5.3](https://github.com/Minecraft-AMS/Carpet-AMS-Addition/releases/tag/v1.11.2%26v1.5.3) |
|           1.18.2           |         ✔         |                                                            ---                                                            |
|           1.17.1           |         ✔         |                                                            ---                                                            |
|           1.16.5           |         ✔         |                                                            ---                                                            |
|           1.15.2           |         ✖         |                [ Carpet-AMS-Addition-Legacy](https://github.com/1024-byteeeee/Carpet-AMS-Addition-Legacy)                 |
|           1.14.4           |         ✖         |                [ Carpet-AMS-Addition-Legacy](https://github.com/1024-byteeeee/Carpet-AMS-Addition-Legacy)                 |

&emsp;

## Dependencies
|  Dependency   |                   Link                   |
| :-----------: | :--------------------------------------: |
| Fabric-Carpet | https://github.com/gnembon/fabric-carpet |

&emsp;

## License
This project is available under the [ LGPL-v3.0 ](https://choosealicense.com/licenses/lgpl-3.0/) license. Feel free to learn from it and incorporate it in your own projects.
