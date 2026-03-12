public class HyperLogLog {
        private final int p;
        private final HLLRegister register;
        private final double alphaMM;

        public HyperLogLog(int p) {
            this.p = p;
            this.register = new HLLRegister(p);
            this.alphaMM = calculateAlpha(1 << p);
        }

        public void observe(String value) {
            long h = HashProvider.hash(value);
            register.add(h);
        }

        public long estimate() { //Registerlarda biriken veriyi anlamlı bir sayıya dönüştüren matematiksel birimdir.
            double sum = 0;
            for (byte val : register.getBuckets()) {
                sum += Math.pow(2, -val);
            }

            double rawEstimate = alphaMM * register.getM() * register.getM() * (1.0 / sum);
            return applyCorrections(rawEstimate);
        }

        private long applyCorrections(double estimate) { //Algoritmanın zayıf olduğu uç durumları yönetir.
            int m = register.getM();
            // Küçük veri seti düzeltmesi (Linear Counting)
            if (estimate <= 2.5 * m) {
                int v = 0;
                for (byte b : register.getBuckets()) if (b == 0) v++;
                if (v > 0) return Math.round(m * Math.log((double) m / v));
            }
            return Math.round(estimate);
        }

        public void merge(HyperLogLog other) {
            byte[] thisBuckets = this.register.getBuckets();
            byte[] otherBuckets = other.register.getBuckets();
            for (int i = 0; i < thisBuckets.length; i++) {
                thisBuckets[i] = (byte) Math.max(thisBuckets[i], otherBuckets[i]);
            }
        }

        private double calculateAlpha(int m) {
            if (m == 16) return 0.673;
            if (m == 32) return 0.697;
            if (m == 64) return 0.709;
            return 0.7213 / (1 + 1.079 / m);
        }
    }