#!/usr/bin/env python3
"""
会议总结助手 - 使用 Claude API 自动生成结构化会议总结

用法:
    # 从文件读取会议记录
    python main.py transcript.txt

    # 从标准输入读取
    cat transcript.txt | python main.py

    # 直接传入文本
    python main.py --text "会议内容..."
"""

import sys
import os
import argparse
import anthropic


SYSTEM_PROMPT = """你是一位专业的会议记录员和总结专家。你的任务是将原始会议记录、转录文本或笔记转化为清晰、结构化的会议总结。

总结应当：
- 客观、准确地反映会议内容
- 突出关键决策和行动项
- 语言简洁，重点突出
- 中文输出（除非原始内容为其他语言）
"""

SUMMARY_PROMPT = """请根据以下会议内容生成一份结构化的会议总结：

---
{transcript}
---

请按以下格式输出：

### 📋 会议基本信息
- **主题**：（从内容中提取或推断）
- **日期**：（如有提及，否则标注"未提及"）
- **参与人员**：（列出所有提到的参与者，如未提及标注"未提及"）

### 🎯 核心议题
（用简洁的条目列出会议讨论的主要议题）

### 💡 关键决策
（列出会议中达成的所有决策，格式：- 决策内容 → 决策人）

### ✅ 行动项
（列出所有待跟进的行动项，格式：- [ ] 行动事项 | 负责人 | 截止时间）

### ❓ 待解决问题
（列出尚未解决或需要进一步讨论的问题，如无则标注"无"）

### 🔮 下一步计划
（后续跟进计划，如无则标注"无"）

### 📝 备注
（其他重要信息，如无则省略）"""


def read_transcript(args: argparse.Namespace) -> str:
    """从文件、标准输入或命令行参数读取会议记录"""
    if args.text:
        return args.text

    if args.file:
        with open(args.file, "r", encoding="utf-8") as f:
            return f.read()

    if not sys.stdin.isatty():
        return sys.stdin.read()

    print("错误：请提供会议内容。使用 --help 查看用法。", file=sys.stderr)
    sys.exit(1)


def generate_summary(transcript: str) -> None:
    """调用 Claude API 生成会议总结（流式输出）"""
    api_key = os.environ.get("ANTHROPIC_API_KEY")
    if not api_key:
        print("错误：请设置 ANTHROPIC_API_KEY 环境变量", file=sys.stderr)
        sys.exit(1)

    client = anthropic.Anthropic(api_key=api_key)

    print("正在生成会议总结...\n")
    print("=" * 60)

    with client.messages.stream(
        model="claude-opus-4-6",
        max_tokens=4096,
        thinking={"type": "adaptive"},
        system=SYSTEM_PROMPT,
        messages=[
            {
                "role": "user",
                "content": SUMMARY_PROMPT.format(transcript=transcript),
            }
        ],
    ) as stream:
        for event in stream:
            if event.type == "content_block_delta":
                if event.delta.type == "text_delta":
                    print(event.delta.text, end="", flush=True)

        final_message = stream.get_final_message()

    print("\n" + "=" * 60)
    print(
        f"\n✓ 总结完成 | 输入 tokens: {final_message.usage.input_tokens} | "
        f"输出 tokens: {final_message.usage.output_tokens}"
    )


def main() -> None:
    parser = argparse.ArgumentParser(
        description="会议总结助手 - 使用 Claude AI 生成结构化会议总结",
        formatter_class=argparse.RawDescriptionHelpFormatter,
        epilog="""
示例:
  python main.py transcript.txt
  cat meeting_notes.txt | python main.py
  python main.py --text "今天讨论了产品路线图..."
        """,
    )
    parser.add_argument(
        "file",
        nargs="?",
        help="会议记录文件路径（支持 .txt, .md 等文本格式）",
    )
    parser.add_argument(
        "--text",
        "-t",
        help="直接传入会议内容文本",
    )
    args = parser.parse_args()

    transcript = read_transcript(args)
    if not transcript.strip():
        print("错误：会议内容为空", file=sys.stderr)
        sys.exit(1)

    generate_summary(transcript)


if __name__ == "__main__":
    main()
