package utils;

import com.codename1.io.ConnectionRequest;
import com.codename1.io.NetworkManager;
import com.codename1.ui.Form;
import com.codename1.ui.layouts.BorderLayout;

public class Livreur extends Form {

    private static final String API_URL = "http://127.0.0.1:8000/livreurs-stats";

    public Livreur() {
        super("Livreur Stats", new BorderLayout());
    }

    public static void getLivreurStats() {

        ConnectionRequest request = new ConnectionRequest(API_URL);
        request.setHttpMethod("GET");
        request.addResponseListener(e -> {
            String response = new String(request.getResponseData());
            // Traitez la réponse JSON pour obtenir les statistiques des livreurs
            // et effectuez les actions nécessaires dans votre application
        });

        NetworkManager.getInstance().addToQueue(request);

    }

}
