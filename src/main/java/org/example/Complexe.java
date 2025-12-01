package org.example;

public class Complexe extends Nombre{
    protected double re;
    protected double im;

    public Complexe(double re, double im, String type){
        super(type);
        this.re=re;
        this.im=im;
    }

    public double getRe() {return re;}
    public double getIm() {return im;}

    @Override
    public Nombre plus(Nombre n) {
        if(n instanceof Entier e){
            return new Complexe(this.re+e.getValue(),this.im,"Complexe");
        } else if (n instanceof Complexe c){
            return new Complexe( this.re+c.getRe(),this.im+c.getIm(),"Complexe");
        } else if (n instanceof Reel r) {
            return new Complexe(this.re+r.getValue(),this.im,"Complexe");
        }
        return null;
    }

    @Override
    public Nombre moins(Nombre n) {
        if(n instanceof Entier e){
            return new Complexe(this.re-e.getValue(),this.im,"Complexe");
        } else if (n instanceof Complexe c){
            return new Complexe( this.re-c.getRe(),this.im-c.getIm(),"Complexe");
        } else if (n instanceof Reel r) {
            return new Complexe(this.re-r.getValue(),this.im,"Complexe");
        }
        return null;
    }

    @Override
    public Nombre fois(Nombre n) {
        if(n instanceof Entier e){
            return new Complexe(this.re*e.getValue(),this.im*e.getValue(),"Complexe");
        } else if (n instanceof Complexe c){
            return new Complexe(
                    this.re * c.getRe() - this.im * c.getIm(),
                    this.re * c.getIm() + this.im * c.getRe(),
                    "Complexe");
        } else if (n instanceof Reel r) {
            return new Complexe(this.re*r.getValue(),this.im*r.getValue(),"Complexe");
        }
        return null;
    }

    @Override
    public Nombre divise(Nombre n) {
        if(n instanceof Entier e){
            return new Complexe(this.re/e.getValue(),this.im/e.getValue(),"Complexe");
        } else if (n instanceof Complexe c){
            double x = c.re * c.re + c.im * c.im;
            return new Complexe(
                    (this.re * c.getRe() + this.im * c.getIm()) / x,
                    (this.im * c.getRe() - this.re * c.getIm()) / x,
                    "Complexe");
        } else if (n instanceof Reel r) {
            return new Complexe(this.re/r.getValue(),this.im/r.getValue(),"Complexe");
        }
        return null;
    }

    @Override
    public Nombre inverse() {
        double x = this.re * this.re + this.im * this.im;
        return new Complexe(this.re / x, -this.im / x,"Complexe");
    }

    @Override
    public double module() {
        return Math.sqrt(this.re * this.re + this.im * this.im);
    }

    @Override
    public Nombre conjugue() {
        return new Complexe(this.re, -this.im,"Complexe");
    }

    @Override
    public String toString() {
        return "Complexe: (" + this.re + " + " + this.im + "i)";
    }
}
