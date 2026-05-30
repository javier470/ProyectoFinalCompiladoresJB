package visitor;

import semantic.SemanticAnalyzer;
import generated.*;

public class SemanticVisitor extends IndustrialDSLJBBaseVisitor<Void> {

    private SemanticAnalyzer analyzer = new SemanticAnalyzer();

    @Override
    public Void visitAsignacion(IndustrialDSLJBParser.AsignacionContext ctx) {

        String variable = ctx.ID().getText();
        String type;
        if (ctx.valor().NUMBER() != null) {
            type = "INT";
        } else {
            type = "STRING";
        }
        analyzer.declareVariable(variable, type);
        return null;
    }

    @Override
    public Void visitExpresion(IndustrialDSLJBParser.ExpresionContext ctx) {

        String variable = ctx.ID().getText();
        analyzer.validateVariable(variable);
        analyzer.validateNumeric(variable);
        return null;
    }

    public void printTable() {
        analyzer.printSymbols();
    }
}