package aula4;

//GerenteDeFiguras.java

import java.util.ArrayList;
import java.util.List;

public class GerenteDeFiguras {

 private List<FiguraGeometrica> figuras;

 public GerenteDeFiguras() {
     figuras = new ArrayList<FiguraGeometrica>();
 }

 public void adicionaFigura(FiguraGeometrica figura) {
     figuras.add(figura);
 }

 public double calculaAreaTotalDeFiguras() {
     double total = 0;

     for (FiguraGeometrica figura : figuras) {
         total += figura.calculaArea();
     }

     return total;
 }

 public List<FiguraGeometrica> getFiguras() {
     return figuras;
 }

 public void imprimeFiguras() {
     for (FiguraGeometrica figura : figuras) {
         System.out.println(figura.getNomeFigura());
     }
 }

 public double getMaiorAreaDeFigura() {
     double maiorArea = 0;

     for (FiguraGeometrica figura : figuras) {
         if (figura.calculaArea() > maiorArea) {
             maiorArea = figura.calculaArea();
         }
     }

     return maiorArea;
 }
}