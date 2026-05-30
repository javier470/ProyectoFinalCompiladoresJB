// Generated from IndustrialDSLJB.g4 by ANTLR 4.13.2

package generated;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link IndustrialDSLJBParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface IndustrialDSLJBVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLJBParser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(IndustrialDSLJBParser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLJBParser#sentencia}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentencia(IndustrialDSLJBParser.SentenciaContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLJBParser#maquina}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMaquina(IndustrialDSLJBParser.MaquinaContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLJBParser#accion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccion(IndustrialDSLJBParser.AccionContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLJBParser#alarma}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAlarma(IndustrialDSLJBParser.AlarmaContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLJBParser#estado}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEstado(IndustrialDSLJBParser.EstadoContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLJBParser#asignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignacion(IndustrialDSLJBParser.AsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLJBParser#valor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValor(IndustrialDSLJBParser.ValorContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLJBParser#condicion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicion(IndustrialDSLJBParser.CondicionContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLJBParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresion(IndustrialDSLJBParser.ExpresionContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLJBParser#operador}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperador(IndustrialDSLJBParser.OperadorContext ctx);
}