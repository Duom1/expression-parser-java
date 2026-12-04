
class OperatorNode extends Node {
  public Node left;
  public Node right;

  public OperatorNode(String content, int startsAt) {
    super(content, startsAt);
  }
}
