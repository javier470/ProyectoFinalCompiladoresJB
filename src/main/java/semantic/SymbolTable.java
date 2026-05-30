package semantic;

import java.util.HashMap;
import java.util.Map;

public class SymbolTable {

    private Map<String, Symbol> symbols = new HashMap<>();

    public void define(Symbol symbol) {
        symbols.put(symbol.getName(), symbol);
    }

    public boolean exists(String name) {
        return symbols.containsKey(name);
    }

    public Symbol resolve(String name) {
        return symbols.get(name);
    }

    public void printTable() {

        System.out.println("TABLA DE SIMBOLOS");

        for (Symbol symbol : symbols.values()) {

            System.out.println(
                    "Variable: " +
                            symbol.getName() +
                            " | Tipo: " +
                            symbol.getType()
            );
        }
    }
}