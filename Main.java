
class Main {

    public static void main(String[] args) {
        // OperatorNode root = new OperatorNode("+", 0);
        // NumberNode a = new NumberNode("8", 0);
        // OperatorNode b = new OperatorNode("*", 0);
        // NumberNode c = new NumberNode("2", 0);
        // NumberNode d = new NumberNode("5", 0);
        // root.left = b;
        // root.right = a;
        // b.left = c;
        // b.right = d;
        // System.out.println(p1(root));

        String S = "1337* ( 476 -6) / 478";
        RecursiveDecent R = new RecursiveDecent(Lexer.lex(S), S);
        try {
            R.parse();
        } catch (UnexpedtedToken e) {
            System.err.println(e);
        }
        System.out.println(Tree.RPN(R.tree.root));
    }
}
