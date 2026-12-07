import sys


def solve():
    read = sys.stdin.buffer.readline
    n, m = map(int, read().split())
    names = [b""] + [read().strip() for _ in range(n)]
    numbers = {name: str(index).encode() for index, name in enumerate(names) if index}
    answers = []
    for _ in range(m):
        query = read().strip()
        if query.isdigit():
            answers.append(names[int(query)])
        else:
            answers.append(numbers[query])
    sys.stdout.buffer.write(b"\n".join(answers))


if __name__ == "__main__":
    solve()
