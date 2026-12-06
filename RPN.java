import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.Stack;

class RPN {
  private static UnexpedtedToken unexpedtedToken(Token token,
      String originalStr) {
    String emptySpace = new String("");
    for (int i = 0; i < token.startsAt; ++i) {
      emptySpace += " ";
    }
    return new UnexpedtedToken("\nUnexpected token {" + token + "}:\n" +
        emptySpace + "|\n" + emptySpace + "V\n" +
        originalStr);
  }

  public static Tree toTree(ArrayList<Token> tokens, String originalStr)
      throws UnexpedtedToken {
    Stack<Node> stack = new Stack<Node>();

    for (Token token : tokens) {
      if (token.type == TokenType.LPAR || token.type == TokenType.RPAR) {
        throw unexpedtedToken(token, originalStr);
      }
      if (token.type == TokenType.NUMBER) {
        Node numNode = new NumberNode(token.content, token.startsAt);
        stack.add(numNode);
      }
      if (token.type == TokenType.OPERATOR) {
        Node right = null;
        Node left = null;
        try {
          right = stack.pop();
          left = stack.pop();
        } catch (EmptyStackException e) {
          throw unexpedtedToken(token, originalStr);
        }
        OperatorNode opNode = new OperatorNode(token.content, token.startsAt);
        opNode.left = left;
        opNode.right = right;
        stack.add(opNode);
      }
    }

    return new Tree(stack.pop());
  }
}
