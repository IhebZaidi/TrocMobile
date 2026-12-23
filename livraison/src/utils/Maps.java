package utils;

import com.codename1.googlemaps.MapContainer;
import com.codename1.maps.Coord;
import com.codename1.ui.Form;
import com.codename1.ui.layouts.BorderLayout;

public class Maps extends Form {

    public Maps() {
        super(new BorderLayout());
        MapContainer map = new MapContainer();
        add(BorderLayout.CENTER, map);

        Coord tunis = new Coord(36.8065, 10.1815); // Coordonnées de Tunis
        map.setCameraPosition(tunis); // Définir la position de la caméra
        map.zoom(tunis, 10); 

        show();
    }
}
