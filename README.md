# HyperLogLog (HLL) Cardinality Estimator

Bu proje, **Büyük Veri Analitiği** disiplininde milyarlarca benzersiz öğeyi (cardinality) %98+ doğruluk oranıyla ve sabit bir bellek kullanımıyla tahmin etmeye yarayan **HyperLogLog (HLL)** algoritmasının Java implementasyonudur.

## 📌 Proje Amacı
Geleneksel yöntemler (örneğin Java `HashSet`), benzersiz öğe sayısı arttıkça bellekte doğrusal olarak büyür ($O(n)$). Bu proje, olasılıksal bir veri yapısı olan HLL kullanarak, bellek kullanımını logaritmik seviyede ($O(\log(\log n))$) tutarak tahmini sonuçlar üretmeyi amaçlar.

## 🛠️ Teknik Bileşenler
Algoritma, modülerlik ve teknik derinlik açısından üç ana bileşene ayrılmıştır:

1. **HashProvider:** Verilerin kovalara (buckets) üniform dağılmasını sağlamak için 64-bitlik yüksek kaliteli karıştırma fonksiyonu kullanır.
2. **HLLRegister:** Hash değerinin ilk $p$ bitini kova indeksi olarak ayırır (Bucketing) ve her kovadaki maksimum ardışık sıfır sayısını ($\rho$) takip eder.
3. **HyperLogLog Engine:** Harmonik ortalama formülünü uygulayan ve küçük veri setleri için *Linear Counting* düzeltmesi yapan ana motor kısmıdır.

## 📊 Algoritma Analizi

### 1. Hata Sınırları
Algoritmanın standart hata payı ($SE$), kova sayısı ($m$) ile ters orantılıdır:
$$SE = \frac{1.04}{\sqrt{m}}$$
Bu projede varsayılan olarak kullanılan $p=12$ ($m=4096$) değeri için beklenen hata oranı yaklaşık **%1.6**'dır.

### 2. Harmonik Ortalama Neden Kullanıldı?
Aritmetik ortalama yerine **Harmonik Ortalama** tercih edilmiştir. Bunun sebebi, olasılıksal sayım sırasında tesadüfen oluşan çok büyük değerlerin (outliers) tahmini saptırmasını engellemek ve varyansı minimize etmektir.

### 3. Birleştirilebilirlik (Mergeability)
Sistem, iki farklı HLL nesnesini `merge()` metodu ile kayıpsız birleştirebilir. Bu özellik, büyük verinin parçalı işlendiği (MapReduce) sistemlerde ağ trafiğinden tasarruf sağlar.

