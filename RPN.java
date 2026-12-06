import java.util.ArrayList;
import java.util.Stack;

class RPN {
  public static Tree toTree(ArrayList<Token> tokens, String og)
      throws UnexpedtedToken {
    Stack<Node> stack = new Stack<Node>();

    for (Token token : tokens) {
      if (token.type == TokenType.LPAR || token.type == TokenType.RPAR) {
        throw new UnexpedtedToken(
            "RPN expression may not contain parenthesies."); // TODO: better
                                                             // error message
      }
      if (token.type == TokenType.NUMBER) {
        Node numNode = new NumberNode(token.content, token.startsAt);
        stack.add(numNode);
      }
      if (token.type == TokenType.OPERATOR) {
        Node right = stack.pop();
        Node left = stack.pop();
        OperatorNode opNode = new OperatorNode(token.content, token.startsAt);
        opNode.left = left;
        opNode.right = right;
        stack.add(opNode);
      }
    }

    return new Tree(stack.pop());
  }
}
