public class HLLRegister {
    private final byte[] buckets;
    private final int p;
    private final int m;

    public HLLRegister(int p) {
        this.p = p;
        this.m = 1 << p;
        this.buckets = new byte[m]; //kovalama mekanizması
    }

    public void add(long hash) {
        // İlk p biti kova indeksi olarak kullan (Bucketing)
        int index = (int) (hash >>> (64 - p));

        // Geri kalan bitlerdeki ilk '1'in konumunu bul (Rho)
        long w = hash << p | (1L << (p - 1));
        int rho = Long.numberOfLeadingZeros(w) + 1;

        // Sadece daha büyük bir "ardışık sıfır" serisi bulunursa güncelle
        buckets[index] = (byte) Math.max(buckets[index], rho);
    }

    public byte[] getBuckets() { return buckets; }
    public int getM() { return m; }
}