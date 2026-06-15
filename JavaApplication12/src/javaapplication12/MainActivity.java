/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication12;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class MainActivity extends AppCompatActivity {
    TextView speedResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        speedResult = findViewById(R.id.speedResult);
        new GetSpeedTest().execute();
    }

    private static class AsyncTask<T0, T1, T2> {

        public AsyncTask() {
        }
    }

    private static class Bundle {

        public Bundle() {
        }
    }

    private static class TextView {

        public TextView() {
        }
    }

    private class GetSpeedTest extends AsyncTask<Void, Void, String> {
        protected String doInBackground(Void... voids) {
            try {
                URL url = new URL("http://YOUR_FLASK_SERVER/speedtest");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                Scanner scanner = new Scanner(conn.getInputStream());
                StringBuilder json = new StringBuilder();
                while (scanner.hasNext()) {
                    json.append(scanner.nextLine());
                }
                scanner.close();
                return json.toString();
            } catch (Exception e) {
                return "Error: " + e.getMessage();
            }
        }

        protected void onPostExecute(String result) {
            try {
                JSONObject jsonObject = new JSONObject(result);
                speedResult.setText("Download: " + jsonObject.getString("download_speed") +
                                    "\nUpload: " + jsonObject.getString("upload_speed"));
            } catch (Exception e) {
                speedResult.setText("Error fetching data");
            }
        }

        private void execute() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
}

/**
 *
 * @author Vrinda
 */
public class JavaApplication12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
