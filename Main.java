import java.util.ArrayList;

class Main {
    public static String p1(Node n) {
        if (n instanceof NumberNode) {
            n.combination = n.content;
            return n.combination;
        }
        if (n instanceof OperatorNode) {
            p1(((OperatorNode) n).left);
            p1(((OperatorNode) n).right);
            n.combination = ((OperatorNode) n).left.combination + " " +
                    ((OperatorNode) n).right.combination + " " + n.content;
            return n.combination;
        }
        return n.combination;
    }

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

        String A = "1337* ( 476 -6) / 478";
        ArrayList<Token> B = Lexer.lex(A);
        for (Token t : B) {
            System.out.println(t);
        }
    }
}
