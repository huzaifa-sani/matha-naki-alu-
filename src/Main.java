import java.io.File;

public class Main {
    public static void main(String[] args) {
        System.out.println("🎭 দ্য ফানি প্র্যাঙ্ক ও গেম বক্স চালু হচ্ছে...");
        try {
            File htmlFile = new File("index.html");
            String path = htmlFile.getAbsolutePath();
            System.out.println("Chrome ব্রাউজারে ওপেন করা হচ্ছে: " + path);

            String os = System.getProperty("os.name");
            if (os != null && os.toLowerCase().contains("win")) {
                new ProcessBuilder("cmd.exe", "/c", "start", "chrome", path).start();
            } else if (os != null && os.toLowerCase().contains("mac")) {
                new ProcessBuilder("open", "-a", "Google Chrome", path).start();
            } else {
                new ProcessBuilder("xdg-open", path).start();
            }

            System.out.println("সফলভাবে ব্রাউজারে রান হয়েছে! 🚀");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
