public class Main {
    public static void main(String[] args) {
        // m = 2^10 = 1024 kova ile başlatıyoruz
        HyperLogLog hllA = new HyperLogLog(10);
        HyperLogLog hllB = new HyperLogLog(10);

        // Veri seti A
        for (int i = 0; i < 5000; i++) hllA.observe("user_" + i);
        System.out.println("Set A Tahmini: " + hllA.estimate());

        // Veri seti B
        for (int i = 4000; i < 9000; i++) hllB.observe("user_" + i);
        System.out.println("Set B Tahmini: " + hllB.estimate());

        // Birleştirme (A ve B'nin birleşimi)
        hllA.merge(hllB);
        System.out.println("Birleştirilmiş (A+B) Tahmin: " + hllA.estimate());
    }
}