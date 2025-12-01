package org.example;

public class Service {
    public Nombre Addition(Nombre a,Nombre b){
        return a.plus(b);
    }
    public Nombre Subtraction(Nombre a,Nombre b){
        return a.moins(b);
    }
    public Nombre Multiplication(Nombre a,Nombre b){
        return a.fois(b);
    }
    public Nombre Division(Nombre a,Nombre b){
        return a.divise(b);
    }
    public Double Modulo(Nombre a){
        return a.module();
    }
    public Nombre Inverse(Nombre a){
        return a.inverse();
    }
    public Nombre Conjugate(Nombre a){
        return a.conjugue();
    }
}