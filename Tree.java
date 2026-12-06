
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

  public static String expression(Node node) {
    if (node instanceof NumberNode) {
      node.combination = node.content;
      return node.combination;
    }
    if (node instanceof OperatorNode) {
      expression(((OperatorNode) node).left);
      expression(((OperatorNode) node).right);
      node.combination = "(" + ((OperatorNode) node).left.combination + " " +
          node.content + " " +
          ((OperatorNode) node).right.combination + ")";
      return node.combination;
    }
    return node.combination;
  }

  public static String graphWiz(Node node) {
    StringBuilder content = new StringBuilder();
    graphWizReal(node, content);
    return "digraph G {\n" + content + "}\n";
  }

  private static String graphWizReal(Node node, StringBuilder sum) {
    if (node instanceof NumberNode) {
      String id = "n" + String.valueOf(node.startsAt);
      sum.append(id + "[label=\"" + node.content + "\"]\n");
      node.combination = id;
      return id;
    }
    if (node instanceof OperatorNode) {
      graphWizReal(((OperatorNode) node).left, sum);
      graphWizReal(((OperatorNode) node).right, sum);
      String id = "n" + String.valueOf(node.startsAt);
      sum.append(id + "[label=\"" + node.content + "\"]\n");
      sum.append(id + " -> " + ((OperatorNode) node).left.combination + "\n");
      sum.append(id + " -> " + ((OperatorNode) node).right.combination + "\n");
      node.combination = id;
      return id;
    }
    return "true";
  }

  public static String mermaid(Node node) {
    StringBuilder content = new StringBuilder();
    mermaidReal(node, content);
    return "graph TD\n" + content + "\n";
  }

  private static String mermaidReal(Node node, StringBuilder sum) {
    if (node instanceof NumberNode) {
      String id = "n" + String.valueOf(node.startsAt);
      sum.append("\t" + id + "[\"" + node.content + "\"]\n");
      node.combination = id;
      return id;
    }
    if (node instanceof OperatorNode) {
      mermaidReal(((OperatorNode) node).left, sum);
      mermaidReal(((OperatorNode) node).right, sum);
      String id = "n" + String.valueOf(node.startsAt);
      sum.append("\t" + id + "[\"" + node.content + "\"]\n");
      sum.append("\t" + id + " --> " + ((OperatorNode) node).left.combination +
          "\n");
      sum.append("\t" + id + " --> " + ((OperatorNode) node).right.combination +
          "\n");
      node.combination = id;
      return id;
    }
    return "true";
  }
}
