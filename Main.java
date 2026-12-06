
class Main {
    public static void main(String[] args) {
        String S = "1337* ( 476 -6) / 478";
        RecursiveDecent R = new RecursiveDecent(Lexer.lex(S), S);
        try {
            R.parse();
            System.out.println(Tree.RPN(R.tree.root));
            // System.out.println(Tree.graphWiz(R.tree.root));
            // System.out.println(Tree.expression(R.tree.root));
            // System.out.println(Tree.mermaid(R.tree.root));
        } catch (UnexpedtedToken e) {
            System.err.println(e);
        }

        System.out.println("\n\n\n");

        S = "1337 476 6 - * 478 /";
        try {
            Tree T = RPN.toTree(Lexer.lex(S), S);
            System.out.println(Tree.RPN(T.root));
            // System.out.println(Tree.graphWiz(T.root));
            System.out.println(Tree.expression(T.root));
            // System.out.println(Tree.mermaid(T.root));
        } catch (UnexpedtedToken e) {
            System.err.println(e);
        }
    }
}
