import java.util.Scanner;

public class CaesarCipher {

    // Bu fonksiyon metni verilen kaydırma miktarına göre şifreler
    // Örneğin kaydırma 3 ise A -> D, B -> E, C -> F olur.
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder(); // Sonucu tutmak için StringBuilder kullanıyoruz

        // Metindeki her karakteri tek tek dolaşıyoruz
        for (char character : text.toCharArray()) {
            // Eğer karakter bir harfse işlem yapıyoruz
            if (Character.isLetter(character)) {
                // Küçük harf mi büyük harf mi kontrol ediyoruz
                char base = Character.isLowerCase(character) ? 'a' : 'A';
                // Harfi alfabe içinde kaydırıyoruz
                char encryptedChar = (char) ((character - base + shift) % 26 + base);
                result.append(encryptedChar); // Yeni harfi ekliyoruz
            } else {
                // Eğer harf değilse (örneğin boşluk, nokta, sayı) direkt ekliyoruz
                result.append(character);
            }
        }

        return result.toString(); // Şifrelenmiş metni döndürüyoruz
    }

    // Bu fonksiyon şifrelenmiş metni çözmek için kullanılır
    // Şifre çözme aslında şifrelemenin tersi olduğundan,
    // kaydırmayı 26 - shift kadar yaparsak çözüme ulaşırız
    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - (shift % 26));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Kullanıcıdan veri almak için Scanner

        System.out.println("=== Caesar Cipher Programı ===");
        System.out.println("1 - Metni Şifrele");
        System.out.println("2 - Metni Çöz");
        System.out.print("Seçiminizi girin (1 veya 2): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // nextInt() sonrası satır sonunu temizlemek için

        System.out.print("Metni girin: ");
        String text = scanner.nextLine();

        System.out.print("Kaydırma miktarını girin: ");
        int shift = scanner.nextInt();

        // Kullanıcının seçimine göre işlem yapıyoruz
        if (choice == 1) {
            String encrypted = encrypt(text, shift);
            System.out.println("Şifrelenmiş metin: " + encrypted);
        } else if (choice == 2) {
            String decrypted = decrypt(text, shift);
            System.out.println("Çözülmüş metin: " + decrypted);
        } else {
            System.out.println("Geçersiz seçim yaptınız!");
        }

        scanner.close(); // Scanner'ı kapatıyoruz
    }
}
