public class Main {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};

        // 1. Tüm dizinin toplamını bir kere hesapla (10 + 20 + 30 + 40 = 100)
        int tumToplam = 0;
        for (int num : arr) {
            tumToplam += num;
        }

        // 2. Yarısına kadar olan tüm alt kümelerin toplamlarını gez
        for (int k = 0; k <= arr.length / 2; k++) {
            toplamlariGez(arr, k, 0, 0, tumToplam);
        }
    }

    static void toplamlariGez(int[] arr, int k, int baslangic, int mevcutToplam, int tumToplam) {
        // k eleman seçtiğimiz an dur ve karşılaştırmanı yap
        if (k == 0) {
            int kalanToplam = tumToplam - mevcutToplam;
            int fark = Math.abs(mevcutToplam - kalanToplam);

            System.out.println("Seçilen toplam: " + mevcutToplam + 
                               " | Kalan toplam: " + kalanToplam + 
                               " | Fark: " + fark);
            return;
        }

        for (int i = baslangic; i < arr.length; i++) {
            // Listeye eklemek yerine doğrudan mevcutToplam + arr[i] gönderiyoruz
            toplamlariGez(arr, k - 1, i + 1, mevcutToplam + arr[i], tumToplam);
        }
    }
}