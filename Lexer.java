import java.util.ArrayList;

class Lexer {
  public static boolean isNumeric(char c) {
    return (c >= '0' && c <= '9');
  }

  public static ArrayList<Token> lex(String input) {
    ArrayList<Token> ans = new ArrayList<Token>();
    boolean appendingToNumber = false;
    int numberStartAt = -1;
    String number = "";

    for (int i = 0; i < input.length(); ++i) {
      char c = input.charAt(i);

      // if (c == ' ')
      // continue;

      if (isNumeric(c) && appendingToNumber == false) {
        appendingToNumber = true;
        number += String.valueOf(c);
        numberStartAt = i;
        continue;
      } else if (isNumeric(c) && appendingToNumber == true) {
        number += String.valueOf(c);
        continue;
      } else if (!isNumeric(c) && appendingToNumber == true) {
        ans.add(new Token(number, numberStartAt, TokenType.NUMBER));
        appendingToNumber = false;
        number = "";
        numberStartAt = -1;
      }

      if (c == '+' || c == '-' || c == '*' || c == '/') {
        ans.add(new Token(String.valueOf(c), i, TokenType.OPERATOR));
      } else if (c == '(') {
        ans.add(new Token(String.valueOf(c), i, TokenType.LPAR));
      } else if (c == ')') {
        ans.add(new Token(String.valueOf(c), i, TokenType.RPAR));
      }
    }

    if (appendingToNumber == true)
      ans.add(new Token(number, numberStartAt, TokenType.NUMBER));

    return ans;
  }
}
