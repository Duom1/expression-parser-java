
class Main {
    public static void main(String[] args) {
        String S = "1337* ( 476 -6) / 478";
        RecursiveDecent R = new RecursiveDecent(Lexer.lex(S), S);
        try {
            R.parse();
            // System.out.println(Tree.RPN(R.tree.root));
            // System.out.println(Tree.graphWiz(R.tree.root));
            // System.out.println(Tree.expression(R.tree.root));
            System.out.println(Tree.mermaid(R.tree.root));
        } catch (UnexpedtedToken e) {
            System.err.println(e);
        }
    }
}
