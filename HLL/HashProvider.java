import java.nio.charset.StandardCharsets;

public class HashProvider { //Algoritmanın giriş noktasıdır. Verinin (string, sayı vb.) rastgele ve üniform bir şekilde dağıtılmasını sağlar.
    // MurmurHash3 benzeri 64-bit karıştırma fonksiyonu
    public static long hash(String data) {
        long h = 0x84222325L;
        byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
        for (byte b : bytes) {
            h ^= b;
            h *= 0x5bd1e995;
            h ^= h >>> 33;
        }
        return h;
    }
}