package codegen;

import generated.*;

public class CodeGen extends IndustrialDSLJBBaseVisitor<String> {

    private int labelCounter = 1;

    @Override
    public String visitPrograma(IndustrialDSLJBParser.ProgramaContext ctx) {

        StringBuilder code = new StringBuilder();
        for (var sentencia : ctx.sentencia()) {
            code.append(visit(sentencia));
        }
        return code.toString();
    }

    @Override
    public String visitMaquina(IndustrialDSLJBParser.MaquinaContext ctx) {

        String nombre = ctx.ID().getText();
        String accion = ctx.accion().getText();

        if (accion.equals("iniciar")) {
            return "START_MACHINE " + nombre + "\n";
        } else if (accion.equals("detener")) {
            return "STOP_MACHINE " + nombre + "\n";
        }
        return "";
    }

    @Override
    public String visitAlarma(IndustrialDSLJBParser.AlarmaContext ctx) {

        String estado = ctx.estado().getText();
        if (estado.equals("encender")) {
            return "ALARM_ON\n";
        } else if (estado.equals("apagar")) {
            return "ALARM_OFF\n";
        }
        return "";
    }

    @Override
    public String visitAsignacion(IndustrialDSLJBParser.AsignacionContext ctx) {

        String variable = ctx.ID().getText();
        String valor = ctx.valor().getText();
        return "SET " + variable + " " + valor + "\n";
    }

    @Override
    public String visitCondicion(IndustrialDSLJBParser.CondicionContext ctx) {

        String variable = ctx.expresion().ID().getText();
        String numero = ctx.expresion().NUMBER().getText();
        String label = "L" + labelCounter++;

        StringBuilder code = new StringBuilder();
        String operador = ctx.expresion().operador().getText();

        code.append( "IF " + variable + operador +  numero + " GOTO " +  label + "\n" );
        code.append(label + ":\n");

        for (var sentencia : ctx.sentencia()) {
            code.append(visit(sentencia));
        }
        return code.toString();
    }
}