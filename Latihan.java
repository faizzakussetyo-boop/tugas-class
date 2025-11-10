public class Latihan {
    public static void main(String[] args) {

        persegi square = new persegi(5, 0, 0);
        System.out.println("Luas Persegi: " + square.luas());
        System.out.println("Keliling Persegi: " + square.keliling());

        System.out.println("-------------------------");

        segitiga triangle = new segitiga(3, 4, 0, 0);
        System.out.println("Luas Segitiga: " + triangle.luas());
        System.out.println("Keliling Segitiga: " + triangle.keliling());

        System.out.println("-------------------------");

        lingkaran circle = new lingkaran(7);
        System.out.println("Luas Lingkaran: " + circle.luas());
        System.out.println("Keliling Lingkaran: " + circle.keliling());

        System.out.println("-------------------------");
    }

    }


    
    class segitiga{
        private double alas;
        private double tinggi; 

        public segitiga(double alas, double tinggi, double luas, double keliling) {
            this.alas = alas;
            this.tinggi = tinggi;

        }
        public double getAlas() {
            return alas;
        }
        public double getTinggi() {
            return tinggi;
        }
        public double luas(){
            return 0.5 * alas * tinggi;
        }
        public double keliling(){
            double sisiMiring = Math.sqrt((alas * alas) + (tinggi * tinggi));
            return alas + tinggi + sisiMiring;
        }
        
    }






    class persegi{
        private double sisi;

        public persegi(double sisi, double luas, double keliling) {
            this.sisi = sisi;

        }
        public double getSisi() {
            return sisi;
        }
        public double luas(){
            return sisi * sisi;
        }
        public double keliling(){
            return 4 * sisi;
        }
    }


    class lingkaran{
        private double r;

        public lingkaran(double r) {
            this.r = r;

        }
        public double getr() {
            return r;
        }
        public double luas(){
            return Math.PI * r * r;
        }
        public double keliling(){
            return 2 * Math.PI * r;
        }
    }
