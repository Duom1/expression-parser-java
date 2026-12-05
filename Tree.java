
class Tree {
  public Node root;

  public Tree(Node root) {
    this.root = root;
  }

  public static String RPN(Node node) {
    if (node instanceof NumberNode) {
      node.combination = node.content;
      return node.combination;
    }
    if (node instanceof OperatorNode) {
      RPN(((OperatorNode) node).left);
      RPN(((OperatorNode) node).right);
      node.combination = ((OperatorNode) node).left.combination + " " +
          ((OperatorNode) node).right.combination + " " +
          node.content;
      return node.combination;
    }
    return node.combination;
  }
}
