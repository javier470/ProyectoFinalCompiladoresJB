package semantic;

public class SemanticAnalyzer {

    private SymbolTable symbolTable = new SymbolTable();

    public void declareVariable(String name, String type) {
        if (symbolTable.exists(name)) {
            throw new RuntimeException("Error semantico: variable '" + name + "' ya declarada");
        }

        symbolTable.define(new Symbol(name, type));
    }

    public void validateVariable(String name) {
        if (!symbolTable.exists(name)) {
            throw new RuntimeException("Error semantico: variable '" + name + "' no declarada");
        }
    }

    public void validateNumeric(String name) {
        Symbol symbol = symbolTable.resolve(name);
        if (!symbol.getType().equals("INT")) {
            throw new RuntimeException("Error semantico: variable '" + name + "' no es numerica");
        }
    }

    public void printSymbols() {
        symbolTable.printTable();
    }
}