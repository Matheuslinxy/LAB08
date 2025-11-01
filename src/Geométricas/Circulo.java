package Geométricas;

public class Circulo extends Forma{

        private double raio;

        public Circulo(double raio) {
            this.raio = raio;
        }

        @Override
        public double calcularArea() {
            return Math.PI * raio * raio;
        }

        @Override
        public void desenhar() {
            System.out.println(" Desenhando um círculo com raio " + raio);
        }
}
