import java.util.ArrayList;

class Lexer {
  public static boolean isNumeric(char c) {
    return (c >= '0' && c <= '9');
  }

  public static ArrayList<Token> lex(String input) {
    ArrayList<Token> tokens = new ArrayList<Token>();
    boolean appendingToNumber = false;
    int numberStartAt = -1;
    String number = "";

    for (int i = 0; i < input.length(); ++i) {
      char currentChar = input.charAt(i);

      if (isNumeric(currentChar) && appendingToNumber == false) {
        appendingToNumber = true;
        number += String.valueOf(currentChar);
        numberStartAt = i;
        continue;
      } else if (isNumeric(currentChar) && appendingToNumber == true) {
        number += String.valueOf(currentChar);
        continue;
      } else if (!isNumeric(currentChar) && appendingToNumber == true) {
        tokens.add(new Token(number, numberStartAt, TokenType.NUMBER));
        appendingToNumber = false;
        number = "";
        numberStartAt = -1;
      }

      if (currentChar == '+' || currentChar == '-' || currentChar == '*' ||
          currentChar == '/') {
        tokens.add(
            new Token(String.valueOf(currentChar), i, TokenType.OPERATOR));
      } else if (currentChar == '(') {
        tokens.add(new Token(String.valueOf(currentChar), i, TokenType.LPAR));
      } else if (currentChar == ')') {
        tokens.add(new Token(String.valueOf(currentChar), i, TokenType.RPAR));
      }
    }

    if (appendingToNumber == true)
      tokens.add(new Token(number, numberStartAt, TokenType.NUMBER));

    return tokens;
  }
}
