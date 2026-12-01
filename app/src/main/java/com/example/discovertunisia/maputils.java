package com.example.discovertunisia;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

public class maputils {

    public static void ouvrirDansCarte(Context context, site site) {
        String label = Uri.encode(site.getNom());
        Uri geoUri = Uri.parse("geo:" + site.getLatitude() + "," + site.getLongitude()
                + "?q=" + site.getLatitude() + "," + site.getLongitude() + "(" + label + ")");
        Intent intent = new Intent(Intent.ACTION_VIEW, geoUri);

        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            try {
                Uri web = Uri.parse("https://www.google.com/maps/search/?api=1&query="
                        + site.getLatitude() + "," + site.getLongitude());
                context.startActivity(new Intent(Intent.ACTION_VIEW, web));
            } catch (Exception e2) {
                Toast.makeText(context, "Aucune application de carte disponible",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }
}