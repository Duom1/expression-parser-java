# Expression parser written in java

This repository contains an expression parsing program that
can turn normal expressions in to reverse polish notation and the
other way around. It can also generate graphs of the expressions
for graphwiz and mermaid.

## What is in each file?

| file | purpose |
| --- | --- |
| Lexer.java | Turn asn expression string into a token list |
| Main.java | The main program it self |
| Node.java | A node of the tree |
| NumberNode.java | Node that represents a number specifically |
| OperatorNode.java | Node that represents an operator |
| RecursiveDecent.java | Implements a recursive decent parser for the normal expression grammar |
| RPN.java | Contains a function to turn a Reverse Polish Notation expression to a Tree |
| Token.java | Class for the Token that the lexer outputs |
| TokenType.java | Enum for the type of the token |
| Tree.java | Class and functions for representing the tree structure |
| UnexpectedToken.java | Exception to be thrown when an unexpected token is encountered by the parser |

## Who did what?

I wrote all of the java code.

I used AI to create the `.gradle` build system files.

## Are there bugs?

Probably. I have not done much testing at all, but from the little i have done
manually it looks fine.

## Examples

```
78 * (45 - 56) / 3
```

Turns into tree:

```mermaid
graph TD
	n0["78"]
	n4["45"]
	n7["56"]
	n6["-"]
	n6 --> n4
	n6 --> n7
	n2["*"]
	n2 --> n0
	n2 --> n6
	n11["3"]
	n10["/"]
	n10 --> n2
	n10 --> n11
```

