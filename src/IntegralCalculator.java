import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Ana sınıfımız JFrame'i genişletiyor (Swing ile GUI oluşturmak için kullanılır)
public class IntegralCalculator extends JFrame {

    // GUI bileşenlerini tanımlıyoruz
    private JTextField lowerBoundField; // Alt sınır için giriş alanı
    private JTextField upperBoundField; // Üst sınır için giriş alanı
    private JTextField stepsField;      // Adım sayısı için giriş alanı
    private JTextArea resultArea;       // Sonuçların gösterileceği metin alanı
    private JButton calculateButton;    // Hesaplama butonu

    // Constructor: Kullanıcı arayüzünü oluşturur
    public IntegralCalculator() {
        // JFrame ayarları
        setTitle("Integral Calculator");                // Pencere başlığı
        setSize(400, 200);                             // Pencere boyutları
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Pencere kapatma işlemi
        setLayout(new GridLayout(5, 2));               // Bileşenleri düzenlemek için grid düzeni

        // Alt sınır (Lower Bound) için etiket ve giriş alanı ekliyoruz
        add(new JLabel("Lower Bound (a):")); // Kullanıcıdan alt sınırı istemek için etiket
        lowerBoundField = new JTextField(); // Alt sınırın girileceği alan
        add(lowerBoundField);               // Pencereye ekleme

        // Üst sınır (Upper Bound) için etiket ve giriş alanı ekliyoruz
        add(new JLabel("Upper Bound (b):")); // Kullanıcıdan üst sınırı istemek için etiket
        upperBoundField = new JTextField();  // Üst sınırın girileceği alan
        add(upperBoundField);                // Pencereye ekleme

        // Adım sayısı (Number of Steps) için etiket ve giriş alanı ekliyoruz
        add(new JLabel("Number of Steps (n):")); // Kullanıcıdan adım sayısını istemek için etiket
        stepsField = new JTextField();           // Adım sayısının girileceği alan
        add(stepsField);                         // Pencereye ekleme

        // Hesaplama butonunu ekliyoruz
        calculateButton = new JButton("Calculate"); // "Calculate" yazan bir buton oluşturma
        add(calculateButton);                       // Pencereye butonu ekleme

        // Sonuçların gösterileceği metin alanını ekliyoruz
        resultArea = new JTextArea();                  // Çok satırlı metin alanı
        resultArea.setEditable(false);                 // Kullanıcı tarafından düzenlenemez
        add(new JScrollPane(resultArea));              // Kaydırma çubuğu ile birlikte ekleme

        // Butona tıklama olayı için bir dinleyici ekliyoruz
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { // Butona tıklandığında çalışacak metot
                calculateIntegral(); // Sayısal integral hesaplama işlemini çağır
            }
        });
    }

    // Sayısal integral hesaplama fonksiyonu
    private void calculateIntegral() {
        try {
            // Kullanıcıdan gelen verileri alıp dönüştürme
            double a = Double.parseDouble(lowerBoundField.getText()); // Alt sınır (a)
            double b = Double.parseDouble(upperBoundField.getText()); // Üst sınır (b)
            int n = Integer.parseInt(stepsField.getText());           // Adım sayısı (n)

            // Geçersiz girişler için kontrol
            if (n <= 0 || a >= b) { // Adım sayısı pozitif olmalı, alt sınır üst sınırdan küçük olmalı
                resultArea.setText("Invalid bounds or steps"); // Hata mesajı göster
                return; // Hesaplama işlemini durdur
            }

            // Trapez yöntemiyle integral hesaplama
            double h = (b - a) / n; // Her bir adımın genişliği
            double sum = 0.5 * (f(a) + f(b)); // İlk ve son nokta değerlerinin ortalaması
            for (int i = 1; i < n; i++) { // Ara noktaları döngü ile hesapla
                double x = a + i * h; // Geçerli x değeri
                sum += f(x);         // Fonksiyon değerini toplama ekle
            }
            double integral = sum * h; // Toplamı adım genişliğiyle çarparak integral sonucu

            // Sonucu ekranda göster
            resultArea.setText("The integral result is: " + integral);
        } catch (Exception ex) { // Hata oluşursa
            resultArea.setText("Error: Invalid input."); // Hata mesajı göster
        }
    }

    // Hesaplama yapılacak sabit fonksiyon (x^2 yerine f(x) = x seçilmiştir)
    private double f(double x) {
        return x; // f(x) = x
    }

    // Programın ana metodu
    public static void main(String[] args) {
        // Swing bileşenlerini başlat ve pencereyi görünür hale getir
        SwingUtilities.invokeLater(() -> {
            IntegralCalculator frame = new IntegralCalculator(); // Yeni pencere oluştur
            frame.setVisible(true);                              // Pencereyi görünür yap
        });
    }
}
