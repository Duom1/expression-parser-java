import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.Stack;

class RPN {

  private static UnexpedtedToken unexpedtedToken(Token token, String og) {

    String S = new String("");
    for (int i = 0; i < token.startsAt; ++i) {
      S += " ";
    }
    return new UnexpedtedToken("\nUnexpected token {" + token + "}:\n" + S +
        "|\n" + S + "V\n" + og);
  }

  public static Tree toTree(ArrayList<Token> tokens, String og)
      throws UnexpedtedToken {
    Stack<Node> stack = new Stack<Node>();

    for (Token token : tokens) {
      if (token.type == TokenType.LPAR || token.type == TokenType.RPAR) {
        throw unexpedtedToken(token, og);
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
          throw unexpedtedToken(token, og);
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
