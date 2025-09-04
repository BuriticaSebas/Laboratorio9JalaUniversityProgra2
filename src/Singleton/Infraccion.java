package Singleton;

public class Infraccion {
   private AgenteTransito agente;
   private Infractor infractor;

   public Infraccion(AgenteTransito agente, Infractor infractor){
       this.agente = agente;
       this.infractor = infractor;
   }

   public void generarMulta(String razon){
       agente.multar(razon);
       System.out.println("Se le ha multado por: " + razon);
   };
}
