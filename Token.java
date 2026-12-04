class Token {
  public String content;
  public int startsAt;
  public TokenType type;

  public Token(String content, int startsAt, TokenType type) {
    this.content = content;
    this.startsAt = startsAt;
    this.type = type;
  }

  public String toString() {
    return new String(this.type + "(" + this.startsAt + "):\t"
        + "\"" + this.content + "\"");
  }
}
