
import java.util.ArrayList;

class RecursiveDecent {
  /*
   *
   * Implementing grammar:
   *
   * expr = term + term | term - term
   * term = factor * factor | factor / factor
   * factor = number | ( expr )
   *
   */

  public ArrayList<Token> tokens;
  private int current;
  public Tree tree;
  public String originalStr;

  public RecursiveDecent(ArrayList<Token> tokens, String og) {
    this.tokens = tokens;
    this.current = 0;
    this.tree = null;
    this.originalStr = og;
  }

  private String multiSpace(int n) {
    String ans = new String("");
    for (int i = 0; i < n; ++i) {
      ans += " ";
    }
    return ans;
  }

  private String unexpectedTokenMessage() {
    String space = multiSpace(peek().startsAt);
    return "\nUnexpected token {" + peek() + "}:\n" + space + "|\n" + space +
        "V\n" + originalStr;
  }

  private Token peek() {
    Token token = null;
    try {
      token = this.tokens.get(this.current);
    } catch (IndexOutOfBoundsException e) {
      token = new Token("", -1, TokenType.END);
    }
    return token;
  }

  private Token consume() {
    Token token = peek();
    ++this.current;
    return token;
  }

  public boolean parse() throws UnexpedtedToken {
    this.tree = new Tree(this.expr());
    return true;
  }

  /*
   * The folowing functions where implemented according to this:
   * https://grokipedia.com/page/Recursive_descent_parser#pseudocode-example
   */

  public Node expr() throws UnexpedtedToken {
    Node term = term();
    while (peek().type == TokenType.OPERATOR && peek().content.equals("+") ||
        peek().content.equals("-")) {
      Token operator = consume();
      Node term2 = term();
      OperatorNode newTerm = new OperatorNode(operator.content, operator.startsAt);
      newTerm.left = term;
      newTerm.right = term2;
      term = newTerm;
    }
    return term;
  }

  public Node term() throws UnexpedtedToken {
    Node factor = factor();
    while (peek().type == TokenType.OPERATOR && peek().content.equals("*") ||
        peek().content.equals("/")) {
      Token operator = consume();
      Node factor2 = factor();
      OperatorNode newFactor = new OperatorNode(operator.content, operator.startsAt);
      newFactor.left = factor;
      newFactor.right = factor2;
      factor = newFactor;
    }
    return factor;
  }

  public Node factor() throws UnexpedtedToken {
    if (peek().type == TokenType.NUMBER) {
      Token token = consume();
      return new NumberNode(token.content, token.startsAt);
    } else if (peek().type == TokenType.LPAR) {
      consume();
      Node expr = expr();
      if (peek().type == TokenType.RPAR) {
        consume();
      } else {
        throw new UnexpedtedToken(unexpectedTokenMessage());
      }
      return expr;
    }
    throw new UnexpedtedToken(unexpectedTokenMessage());
  }
}
