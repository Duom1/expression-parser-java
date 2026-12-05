
class Node {
  // public Node left;
  // public Node right;
  public String combination;
  public String content;
  public int startsAt;

  public Node(String content, int startsAt) {
    this.content = content;
    this.startsAt = startsAt;
  }

  public String toString() {
    return new String(this.content + " " + String.valueOf(this.startsAt));
  }
}
