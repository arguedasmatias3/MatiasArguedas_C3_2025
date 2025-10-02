/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package evaluacion1_matiasarguedas;
import javax.swing.JOptionPane;

public class Evaluacion1_MatiasArguedas {
// El programa debe solicitar
//el nombre de la persona y el apellido por separado, el salario individual y calcular el
//monto total a pagar aplicando los siguientes rubros:
//- Seguro de Enfermedad y Maternidad (SEM) CCSS al 9.25% del salario.
//- Invalidez, Vejez y Muerte (IVM) CCSS al 5.08% del salario.
//- Impuesto al salario (Gobierno):
//- Además del monto con deducciones se le debe de calcular 2.5% para la asociación
//(Asociación de la empresa).
//    En consecuencia, la empresa deberá pagar a la CCSS un total de ₡#######.##.
//Resultado esperado para el programa:
//- La empresa deberá abonar a la CCSS el monto de #######.## por concepto
//de SEM y IVM.
//- La empresa deberá abonar al gobierno un monto de #######.## por concepto
//impuesto al salario
//- Para la asociación de la empresa se le asigna un valor #######.##
//- El salario del empleado es de #######.##
    
    public static void main(String[] args) {
        String nombre; 
         nombre=JOptionPane.showInputDialog("Digite su nombre: ");
         
        String apellido; 
         apellido=JOptionPane.showInputDialog("Digite su apellido:");
         
        String lectura; 
         lectura=JOptionPane.showInputDialog("Digite su salario base:");
         int base = Integer.parseInt(lectura);
         
        double SEM;
        SEM=base*0.0925;
        
        double IVM;
        IVM=base*0.0508;
        
        double CCSS;
        CCSS=IVM+SEM;
        

        double gobierno;
        
        
        
        double asociacion;
        asociacion=base*0.025;
        
        double salario;
        
        
           if (base < 922000){
                 gobierno=(base-0)*0;
                 salario=base-CCSS-gobierno-asociacion;
                 JOptionPane.showMessageDialog(null," Nombre completo del empleado: "+ nombre+" " + apellido+"\n"
                +" La empresa deberá abonar a la CCSS el monto de " + CCSS + " por concepto de SEM y IVM"+"\n"+
                " La empresa deberá abonar al gobierno un monto de "+gobierno+" por concepto impuesto al salario"+"\n"+
                " Para la asociación de la empresa se le asigna un valor de: "+asociacion+"\n"+
                " El salario del empleado es de: "+salario);
                 
             }else if (base > 922000 && base < 1352000){

                  gobierno=(base-922000)*0.10;
                  salario=base-CCSS-gobierno-asociacion;
                  JOptionPane.showMessageDialog(null," Nombre completo del empleado: "+ nombre+" " + apellido+"\n"
                +" La empresa deberá abonar a la CCSS el monto de " + CCSS + " por concepto de SEM y IVM"+"\n"+
                " La empresa deberá abonar al gobierno un monto de "+gobierno+" por concepto impuesto al salario"+"\n"+
                " Para la asociación de la empresa se le asigna un valor de: "+asociacion+"\n"+
                " El salario del empleado es de: "+salario);
                 
             }else if (base > 1352000 && base < 2373000){

                  gobierno=(base-1352000)*0.15;
                  salario=base-CCSS-gobierno-asociacion;
                  JOptionPane.showMessageDialog(null," Nombre completo del empleado: "+ nombre+" " + apellido+"\n"
                +" La empresa deberá abonar a la CCSS el monto de " + CCSS + " por concepto de SEM y IVM"+"\n"+
                " La empresa deberá abonar al gobierno un monto de "+gobierno+" por concepto impuesto al salario"+"\n"+
                " Para la asociación de la empresa se le asigna un valor de: "+asociacion+"\n"+
                " El salario del empleado es de: "+salario);
                  
             } else if (base > 2373000){
                 gobierno=(base-2373000)*0.20;
                 salario=base-CCSS-gobierno-asociacion;
                 JOptionPane.showMessageDialog(null," Nombre completo del empleado: "+ nombre+" " + apellido+"\n"
                +" La empresa deberá abonar a la CCSS el monto de " + CCSS + " por concepto de SEM y IVM"+"\n"+
                " La empresa deberá abonar al gobierno un monto de "+gobierno+" por concepto impuesto al salario"+"\n"+
                " Para la asociación de la empresa se le asigna un valor de: "+asociacion+"\n"+
                " El salario del empleado es de: "+salario);
             } 
                     
        
        
    }
    
}
