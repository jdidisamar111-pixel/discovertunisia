
package com.example.discovertunisia;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.HashSet;
import java.util.Set;

public class sidibousaid extends Fragment {

    public sidibousaid() {
        super(R.layout.fragment_sidibousaid);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btn = view.findViewById(R.id.btnFavoriVille);
        SharedPreferences prefs = requireContext().getSharedPreferences("MesFavoris", 0);

        Set<String> villes = new HashSet<>(prefs.getStringSet("villes", new HashSet<>()));
        actualiser(btn, villes.contains("Sidi Bou Said"));

        btn.setOnClickListener(v -> {
            Set<String> liste = new HashSet<>(prefs.getStringSet("villes", new HashSet<>()));

            if (liste.contains("Sidi Bou Said")) {
                liste.remove("Sidi Bou Said");
                actualiser(btn, false);
            } else {
                liste.add("Sidi Bou Said");
                actualiser(btn, true);
            }

            prefs.edit().putStringSet("villes", liste).apply();
        });
    }

    private void actualiser(Button btn, boolean favori) {
        btn.setText(favori ? "♥ Retirer des favoris" : "♡ Ajouter Sidi Bou Said aux favoris");
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Coordonnées approximatives : à vérifier sur OpenStreetMap
        site cafe = new site(51, "Café des Délices", "", "Tunis", "Patrimoine", 36.8703, 10.3470);
        site palais = new site(52, "Palais Ennejma Ezzahra", "", "Tunis", "Culture", 36.8723, 10.3475);
        site port = new site(53, "Port de plaisance de Sidi Bou Saïd", "", "Tunis", "Nature", 36.8680, 10.3510);

        configurerBoutons(view, R.id.btnCafeMaps, R.id.btnCafeCarte, cafe);
        configurerBoutons(view, R.id.btnPalaisMaps, R.id.btnPalaisCarte, palais);
        configurerBoutons(view, R.id.btnPortMaps, R.id.btnPortCarte, port);
    }

    private void configurerBoutons(View view, int idExterne, int idIntegree, site site) {
        Button btnExterne = view.findViewById(idExterne);
        btnExterne.setOnClickListener(v -> maputils.ouvrirDansCarte(requireContext(), site));

        Button btnIntegree = view.findViewById(idIntegree);
        btnIntegree.setOnClickListener(v -> {
            Intent i = new Intent(requireContext(), CarteActivity.class);
            i.putExtra("nom", site.getNom());
            i.putExtra("lat", site.getLatitude());
            i.putExtra("lng", site.getLongitude());
            startActivity(i);
        });
    }
}
