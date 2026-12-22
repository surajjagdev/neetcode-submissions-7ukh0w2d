class Solution:
    def getNumbers(self, stk: List[int]) -> Tuple[int, int]:
        n2 = stk.pop()  # right operand
        n1 = stk.pop()  # left operand
        return n1, n2

    def evalRPN(self, tokens: List[str]) -> int:
        stk = []
        operands = {'+', '-', '*', '/'}

        for tk in tokens:
            if tk in operands:
                n1, n2 = self.getNumbers(stk)

                if tk == '+':
                    n3 = n1 + n2
                elif tk == '-':
                    n3 = n1 - n2
                elif tk == '*':
                    n3 = n1 * n2
                else:
                    # Integer division truncated toward zero
                    sign = -1 if (n1 < 0) != (n2 < 0) else 1
                    n3 = sign * (abs(n1) // abs(n2))

                stk.append(n3)
            else:
                stk.append(int(tk))

        return stk[-1]