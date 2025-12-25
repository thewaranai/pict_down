import java.io.*;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.*;

public class Main {

    private static final String fileUrls = "urls.txt";
    private static final String picPath = "pictures/";

    public static void main(String[] args) {
        try {
            Files.createDirectories(Paths.get(picPath));

            try (BufferedReader reader = new BufferedReader(new FileReader(fileUrls))) {
                String url;
                int count = 0;

                while ((url = reader.readLine()) != null) {
                    if (url.trim().isEmpty()) continue;

                    String savePath = picPath + "picture" + (count + 1) + ".jpg";
                    System.out.println("Скачивание: " + url + "...");

                    try {
                        saveFromUrlNIO(url, savePath);
                        System.out.println(" Успешно сохранено как: " + savePath);
                    } catch (IOException e) {
                        System.out.println(" Ошибка при загрузке: " + url + " — " + e.getMessage());
                    }

                    count++;
                }

                System.out.println("\nВсего скачано картинок: " + count);

            }

        } catch (IOException e) {
            System.out.println("Ошибка при работе с файлами: " + e.getMessage());
        }
    }

    private static void saveFromUrlNIO(String strUrl, String strfile) throws IOException {
        URL url = new URL(strUrl);
        var connection = url.openConnection();
        connection.setRequestProperty("User-Agent",
                "Mozilla/5.0 (Windows NT 10.0; Win64; x64)");

        try (ReadableByteChannel byteChannel = Channels.newChannel(connection.getInputStream());
             FileOutputStream stream = new FileOutputStream(strfile)) {
            stream.getChannel().transferFrom(byteChannel, 0, Long.MAX_VALUE);
        }
    }
}