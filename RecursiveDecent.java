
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
  public String og;

  public RecursiveDecent(ArrayList<Token> tokens, String og) {
    this.tokens = tokens;
    this.current = 0;
    this.tree = null;
    this.og = og;
  }

  private String multiSpace(int n) {
    String ans = new String("");
    for (int i = 0; i < n; ++i) {
      ans += " ";
    }
    return ans;
  }

  private String unexpectedTokenMessage() {
    String S = multiSpace(peek().startsAt);
    return "\nUnexpected token {" + peek() + "}:\n" + S + "|\n" + S + "V\n" +
        og;
  }

  private Token peek() {
    Token t = null;
    try {
      t = this.tokens.get(this.current);
    } catch (IndexOutOfBoundsException e) {
      t = new Token("", -1, TokenType.END);
    }
    return t;
  }

  private Token consume() {
    Token t = peek();
    ++this.current;
    return t;
  }

  public boolean parse() throws UnexpedtedToken {
    this.tree = new Tree(this.expr());
    return true;
  }

  public Node expr() throws UnexpedtedToken {
    Node t = term();
    while (peek().type == TokenType.OPERATOR && peek().content.equals("+") ||
        peek().content.equals("-")) {
      Token op = consume();
      Node t1 = term();
      OperatorNode nt = new OperatorNode(op.content, op.startsAt);
      nt.left = t;
      nt.right = t1;
      t = nt;
    }
    return t;
  }

  public Node term() throws UnexpedtedToken {
    Node t = factor();
    while (peek().type == TokenType.OPERATOR && peek().content.equals("*") ||
        peek().content.equals("/")) {
      Token op = consume();
      Node t1 = factor();
      OperatorNode nt = new OperatorNode(op.content, op.startsAt);
      nt.left = t;
      nt.right = t1;
      t = nt;
    }
    return t;
  }

  public Node factor() throws UnexpedtedToken {
    if (peek().type == TokenType.NUMBER) {
      Token t = consume();
      return new NumberNode(t.content, t.startsAt);
    } else if (peek().type == TokenType.LPAR) {
      consume();
      Node e = expr();
      if (peek().type == TokenType.RPAR) { // else should error
        consume();
      } else {
        throw new UnexpedtedToken(unexpectedTokenMessage());
      }
      return e;
    }
    // return new Node("", -1); // this should not be reached
    throw new UnexpedtedToken(unexpectedTokenMessage());
  }
}
