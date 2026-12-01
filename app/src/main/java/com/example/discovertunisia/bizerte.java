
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


public class bizerte extends Fragment {

    public bizerte() {
        super(R.layout.fragment_bizerte);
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

        actualiserBouton(btn, villes.contains("Bizerte"));

        btn.setOnClickListener(v -> {
            Set<String> liste = new HashSet<>(
                    prefs.getStringSet("villes", new HashSet<>())
            );

            if (liste.contains("Bizerte")) {
                liste.remove("Bizerte");
                actualiserBouton(btn, false);
            } else {
                liste.add("Bizerte");
                actualiserBouton(btn, true);
            }

            prefs.edit().putStringSet("villes", liste).apply();
        });
    }

    private void actualiserBouton(Button btn, boolean favori) {
        btn.setText(favori
                ? "♥ Retirer des favoris"
                : "♡ Ajouter Bizerte aux favoris");
    }
}

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Coordonnées approximatives : à vérifier sur OpenStreetMap
        site vieuxPort = new site(11, "Le Vieux Port de Bizerte", "", "Bizerte", "Patrimoine", 37.2747, 9.8745);
        site medina = new site(12, "Médina de Bizerte", "", "Bizerte", "Culture", 37.2750, 9.8700);
        site ichkeul = new site(13, "Parc national de l'Ichkeul", "", "Bizerte", "Nature", 37.1667, 9.6667);

        configurerBoutons(view, R.id.btnPortMaps, R.id.btnPortCarte, vieuxPort);
        configurerBoutons(view, R.id.btnMedinaMaps, R.id.btnMedinaCarte, medina);
        configurerBoutons(view, R.id.btnIchkeulMaps, R.id.btnIchkeulCarte, ichkeul);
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