import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;

 class AnalisarFaces {
    private static final String API_KEY = "";
    private static final String ENDPOINT = "";
    
    //github bloqueou APIkey e endpoint
    
    public static void main(String[] args) {
        try {
            System.out.println("Lendo imagem...");
            byte[] imagemBytes = Files.readAllBytes(Paths.get("imagem_teste.jpg"));
            
            System.out.println("Conectando a Face API...");
            String urlString = ENDPOINT + "/face/v1.0/detect";
            URL url = new URL(urlString);
            
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Ocp-Apim-Subscription-Key", API_KEY);
            conn.setRequestProperty("Content-Type", "application/octet-stream");
            conn.setDoOutput(true);
            
            conn.getOutputStream().write(imagemBytes);
            
            int codigo = conn.getResponseCode();
            System.out.println("Codigo resposta: " + codigo);
            
            if (codigo == 200) {
                java.io.BufferedReader reader = new java.io.BufferedReader(
                    new java.io.InputStreamReader(conn.getInputStream()));
                String linha;
                StringBuilder resposta = new StringBuilder();
                while ((linha = reader.readLine()) != null) {
                    resposta.append(linha);
                }
                reader.close();
                
                System.out.println("Resposta da API:");
                System.out.println(resposta.toString());

                if (resposta.toString().contains("faceRectangle")) {
                    System.out.println("\nRosto detectado com sucesso!");
                } else {
                    System.out.println("\nNenhum rosto detectado.");
                }
            } else {
                System.out.println("Erro na requisicao.");
            }
            
            conn.disconnect();
            
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}