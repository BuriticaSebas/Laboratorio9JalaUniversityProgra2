import Facade.GenerateNotesReportFacade;
import FactoryMethod.ToyAbstract;
import FactoryMethod.ToyFactory;
import Singleton.AgenteTransito;
import Singleton.CodigoNacionalTransitoSingleton;
import Singleton.Infraccion;
import Singleton.Infractor;
import Strategy.Tienda;
import Strategy.subStrategies.DescuentoEstudiante;
import Strategy.subStrategies.DescuentoVIP;
import Strategy.subStrategies.SinDescuento;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //-----------------------------------------------------------------------
        //Esta Porcion es para implementar Factory;
        /* ToyFactory fabricaJuguetes = new ToyFactory();

        System.out.println("Que jueguete quieres");
        Scanner sc = new Scanner(System.in);
        String typeToy = sc.next();


        ToyAbstract toy = fabricaJuguetes.getTypeToy(typeToy);

        System.out.println(toy.play()); */

        //-----------------------------------------------------------------------
        //Esta porcion es para implementar Singleton
        /*
        CodigoNacionalTransitoSingleton.getInstance().llenarReglas();
        AgenteTransito agente1 = new AgenteTransito("agente1");
        Infractor infractor1 = new Infractor("infractor1");

        Infraccion infraccion1 = new Infraccion(agente1,infractor1);

        if (agente1.buscarMulta(1)){
            infraccion1.generarMulta("Pasar semaforo en rojo");
        }

        AgenteTransito agente2 = new AgenteTransito("agente1");
        Infractor infractor2 = new Infractor("infractor1");

        Infraccion infraccion2 = new Infraccion(agente2,infractor2);

        if (agente1.buscarMulta(2)){
            infraccion2.generarMulta("No LLevar casco");
        }*/

        //--------------------------------------------------------------------------

        //Esta porcion es para implementar Facade
       /* GenerateNotesReportFacade newReport = new  GenerateNotesReportFacade();
        newReport.generateReport();*/


        //---------------------------------------------------------------------------

        //Esta porcion es para implementar Strategy
       /* double precioBase = 100.0;

        Tienda tienda = new Tienda(new SinDescuento());
        System.out.println("Sin descuento: " + tienda.precioFinal(precioBase)); // 100.0

        tienda.setEstrategia(new DescuentoEstudiante());
        System.out.println("Estudiante: " + tienda.precioFinal(precioBase));    // 90.0

        tienda.setEstrategia(new DescuentoVIP());
        System.out.println("VIP: " + tienda.precioFinal(precioBase));*/

    }
}