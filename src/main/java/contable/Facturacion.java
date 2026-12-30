/*   */ package contable;
/*   */ public class Facturacion {
/*   */   public static double calcular(double subtotal, double descuento) {
/* 4 */     double base = subtotal - descuento;
            return base + base * 0.15D;
/*   */   }
/*   */ }


/* Location:              C:\Users\Usuario\Downloads\Reingenieria-Semana9\SistemaGestionContable.jar!\contable\Facturacion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */