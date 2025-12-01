package org.example;

public class Reel extends Nombre{
    protected double value;

    public Reel(double value,String type) {
        super(type);
        this.value=value;
    }

    public double getValue() {
        return value;
    }

    @Override
    public Nombre plus(Nombre n) {
        if (n instanceof  Reel r) {
            return new Reel(this.value + r.getValue(),"Reel");
        }else if (n instanceof  Entier e){
            return new Reel(this.value + e.getValue(),"Reel");
        }else if (n instanceof  Complexe c){
            return new Complexe(this.value + c.getRe(),c.getIm(),"Complexe");
        }
        return null;
    }

    @Override
    public Nombre moins(Nombre n) {
        if(n instanceof Entier e){
            return new Reel(this.value - e.getValue(),"Reel");
        } else if (n instanceof Complexe c){
            return new Complexe(this.value - c.getRe(),c.getIm(),"Complexe");
        } else if (n instanceof Reel r) {
            return new Reel(this.value - r.getValue(),"Reel");
        }
        return null;
    }

    @Override
    public Nombre fois(Nombre n) {
        if(n instanceof Entier e){
            return new Reel(this.value * e.getValue(),"Reel");
        } else if (n instanceof Complexe c){
            return new Complexe(this.value*c.getRe(),this.value*c.getIm(),"Complexe");
        } else if (n instanceof Reel r) {
            return new Reel(this.value * r.getValue(),"Reel");
        }
        return null;
    }

    @Override
    public Nombre divise(Nombre n) {
        if(n instanceof Entier e){
            if(e.getValue() != 0){
                return new Reel(this.value / e.getValue(),"Reel");
            }
            else {System.out.println("Division Failed");}
        } else if(n instanceof Complexe c){
            return new Complexe((this.value*c.getRe())/(c.getRe()*c.getRe() + c.getIm()*c.getIm()),
                    (this.value*c.getIm())/(c.getRe()*c.getRe() + c.getIm()*c.getIm()),"Complexe");
        } else if (n instanceof Reel r) {
            if(r.getValue() != 0){
                return new Reel(this.value / r.getValue(),"Reel");
            }else {System.out.println("Division Failed");}
        }
        return null;
    }

    @Override
    public Nombre inverse() {
        if (this.value != 0){
            return new Reel(1 / this.value,"Reel");
        }else {System.out.println("Inverse Failed");}
        return null;
    }

    @Override
    public double module() {
        if (this.value > 0){
            return this.value;
        } else {
            return - this.value;
        }
    }

    @Override
    public Nombre conjugue() {
        return null;
    }

    @Override
    public String toString() {
        return "Reel :"+this.value;
    }
}
