import java.util.ArrayList;

class Main {

    public static void printHelp() {
        System.out.println(
                "expression parser written in java\n"
                        + "Usage: java Main expr|rpn input {--rpn} {--expr} {--mermaid}"
                        + " {--graphwiz}\n"
                        + "\texpr|rpn : Choose the format of the input\n"
                        + "\tinput : The actual input expression\n"
                        + "\t--mermaid : Output text for a mermaid graph\n"
                        + "\t--graphwiz : Output text for a graphwiz .dot file\n"
                        + "\t--rpn : Output expression as Reverse Polish Network\n"
                        + "\t--expr : Output expression as a normal expression\n");
    }

    public static void main(String[] args) {
        Tree tree = null;
        ArrayList<Token> tokens = null;
        int i = 0;
        boolean inputIsExpr = true;
        String inputStr = null;
        boolean outputRPN = false;
        boolean outputExpr = false;
        boolean outputMermaid = false;
        boolean outputGraphwiz = false;
        for (String arg : args) {
            if (i == 0) {
                if (arg.compareTo("rpn") == 0) {
                    inputIsExpr = false;
                }
                if (arg.compareTo("--help") == 0) {
                    printHelp();
                    System.exit(0);
                }
            } else if (i == 1) {
                inputStr = arg;
            } else {
                if (arg.compareTo("--rpn") == 0) {
                    outputRPN = true;
                } else if (arg.compareTo("--expr") == 0) {
                    outputExpr = true;
                } else if (arg.compareTo("--mermaid") == 0) {
                    outputMermaid = true;
                } else if (arg.compareTo("--graphwiz") == 0) {
                    outputGraphwiz = true;
                }
            }
            ++i;
        }
        tokens = Lexer.lex(inputStr);
        if (inputIsExpr) {
            RecursiveDecent r = new RecursiveDecent(tokens, inputStr);
            try {
                r.parse();
            } catch (UnexpedtedToken e) {
                System.err.println(e);
                System.exit(1);
            }
            tree = r.tree;
        } else {
            try {
                tree = RPN.toTree(tokens, inputStr);
            } catch (UnexpedtedToken e) {
                System.err.println(e);
                System.exit(1);
            }
        }
        if (outputExpr) {
            System.out.println(Tree.expression(tree.root));
        }
        if (outputRPN) {
            System.out.println(Tree.RPN(tree.root));
        }
        if (outputGraphwiz) {
            System.out.println(Tree.graphWiz(tree.root));
        }
        if (outputMermaid) {
            System.out.println(Tree.mermaid(tree.root));
        }
    }
}
