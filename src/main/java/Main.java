import generated.IndustrialDSLJBLexer;
import generated.IndustrialDSLJBParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import visitor.SemanticVisitor;
import codegen.CodeGen;

public class Main {

    public static void main(String[] args) {

        try {
            CharStream input = CharStreams.fromFileName("examples/errorLexico.dsl");

            IndustrialDSLJBLexer lexer = new IndustrialDSLJBLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            IndustrialDSLJBParser parser = new IndustrialDSLJBParser(tokens);

            ParseTree tree = parser.programa();

            SemanticVisitor semanticVisitor = new SemanticVisitor();
            semanticVisitor.visit(tree);
            semanticVisitor.printTable();

            System.out.println("\nAnalisis semantico correcto\n");

            CodeGen generator = new CodeGen();
            String generatedCode = generator.visit(tree);

            System.out.println("CODIGO INTERMEDIO:\n");
            System.out.println(generatedCode);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}