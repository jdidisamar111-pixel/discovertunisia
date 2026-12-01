package com.example.discovertunisia;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ItineraireStorage {

    private static final String PREFS_NAME = "discover_tunisia_itineraires";
    private static final String KEY_ITINERAIRES = "liste_itineraires_json";

    public static void sauvegarderItineraires(Context context, List<Itineraire> itineraires) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        JSONArray array = new JSONArray();

        for (Itineraire it : itineraires) {
            try {
                JSONObject obj = new JSONObject();
                obj.put("id", it.getId());
                obj.put("nom", it.getNom());

                JSONArray sitesArray = new JSONArray();
                for (String site : it.getSites()) {
                    sitesArray.put(site);
                }
                obj.put("sites", sitesArray);

                array.put(obj);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        prefs.edit().putString(KEY_ITINERAIRES, array.toString()).apply();
    }

    public static List<Itineraire> chargerItineraires(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String jsonStr = prefs.getString(KEY_ITINERAIRES, null);
        List<Itineraire> resultat = new ArrayList<>();

        if (jsonStr == null || jsonStr.trim().isEmpty()) {
            return resultat;
        }

        try {
            JSONArray array = new JSONArray(jsonStr);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                String id = obj.optString("id", "");
                String nom = obj.optString("nom", "Sans nom");

                List<String> sites = new ArrayList<>();
                JSONArray sitesArray = obj.optJSONArray("sites");
                if (sitesArray != null) {
                    for (int j = 0; j < sitesArray.length(); j++) {
                        sites.add(sitesArray.getString(j));
                    }
                }

                resultat.add(new Itineraire(id, nom, sites));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return resultat;
    }
}