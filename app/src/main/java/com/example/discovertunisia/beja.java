
package com.example.discovertunisia;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.HashSet;
import java.util.Set;

public class beja extends Fragment {

    public beja() {
        super(R.layout.fragment_beja);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btn = view.findViewById(R.id.btnFavoriVille);

        SharedPreferences prefs = requireContext()
                .getSharedPreferences("MesFavoris", 0);

        Set<String> villes = new HashSet<>(
                prefs.getStringSet("villes", new HashSet<>())
        );

        actualiserBouton(btn, villes.contains("Béja"));

        btn.setOnClickListener(v -> {

            Set<String> liste = new HashSet<>(
                    prefs.getStringSet("villes", new HashSet<>())
            );

            if (liste.contains("Béja")) {
                liste.remove("Béja");
                actualiserBouton(btn, false);
            } else {
                liste.add("Béja");
                actualiserBouton(btn, true);
            }

            prefs.edit().putStringSet("villes", liste).apply();
        });
    }

    private void actualiserBouton(Button btn, boolean favori) {
        if (favori) {
            btn.setText("♥ Retirer des favoris");
        } else {
            btn.setText("♡ Ajouter Béja aux favoris");
        }
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Coordonnées approximatives : à vérifier sur OpenStreetMap
        site kasbah = new site(1, "Kasbah of Béja", "", "Béja", "Patrimoine", 36.7266, 9.1830);
        site medina = new site(2, "Médina de Béja", "", "Béja", "Culture", 36.7256, 9.1817);
        site henchir = new site(3, "Henchir El Fouar", "", "Béja", "Patrimoine", 36.5000, 9.2000);

        configurerBoutons(view, R.id.btnKasbahMaps, R.id.btnKasbahCarte, kasbah);
        configurerBoutons(view, R.id.btnMedinaMaps, R.id.btnMedinaCarte, medina);
        configurerBoutons(view, R.id.btnHenchirMaps, R.id.btnHenchirCarte, henchir);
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
