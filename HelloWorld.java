import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

public class HelloWorld {
    public static void main(String[] args) {
        String text = "Привет, мир!, Hello Vitaly!";
        try (OutputStreamWriter writer = new OutputStreamWriter(System.out, Charset.forName("CP866"))) {
            writer.write(text);
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
