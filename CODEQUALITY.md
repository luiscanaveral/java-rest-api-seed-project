











| **Tool**        | **Primary Focus**                                            | **What it** ***does well\***                                 | **Typical Use Case**                                         | **Trade-offs / What it** ***doesn’t\*** **cover well**       |
| --------------- | ------------------------------------------------------------ | ------------------------------------------------------------ | ------------------------------------------------------------ | ------------------------------------------------------------ |
| **PMD**         | Source-code static analysis (style, design, complexity)      | Finds unused code, duplicate code, large methods, design issues. | Useful for maintainability, enforce architecture/design rules in your project. | Doesn’t catch many runtime bugs or deep bytecode flows; style issues may need other tools. |
| **SpotBugs**    | Bytecode analysis for bug patterns (“find bugs”)             | Detects possible NPEs, threading issues, bad equals/hashCode, etc. | Great for catching logic defects and runtime-risk patterns before production. | Less focused on style, naming, formatting, or design architecture; needs compiled classes. |
| **Spotless**    | Code formatting & consistency                                | Ensures code adheres to consistent style (Google Java Format, import order, etc.) | Useful for day-to-day developer productivity and keeping codebase tidy. | Doesn’t evaluate logic correctness, design quality or bug risk. |
| **Checkstyle**  | Code style and naming conventions                            | Enforces coding standards, naming rules, formatting rules, etc. | Suitable for teams that want consistent code style and easier reviews. | Doesn’t catch deeper complexity/design issues or runtime bug patterns. |
| **SonarQube**   | Full code quality platform (bugs, code smells, security, coverage) | Aggregates multiple analysis types, offers dashboards, quality gates, multi-language support. | Excellent for CI/CD, cross-project governance, tracking technical debt over time. | Heavier setup; may be overkill for simple local dev; you still need local tools for fast feedback. |
| **Error Prone** | Compiler-based static analysis for Java                      | Catches many subtle Java mistakes at compile time (Google open-source tool) | Great for early detection, IDE integration, catching mistakes as you type. | Doesn’t cover as many style/design rules; may require config to avoid too many false alarms. |

