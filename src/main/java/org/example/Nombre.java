package org.example;

    public abstract class Nombre {

        protected String type;

        public Nombre(String type) {
            this.type = type;
        }

        public abstract Nombre plus(Nombre n);
        public abstract Nombre moins(Nombre n);
        public abstract Nombre fois(Nombre n);
        public abstract Nombre divise(Nombre n);
        public abstract Nombre inverse();
        public abstract double module();
        public abstract Nombre conjugue();

        @Override
        public abstract String toString();
    }
