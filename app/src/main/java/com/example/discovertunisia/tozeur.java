package com.example.discovertunisia;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.HashSet;
import java.util.Set;

public class tozeur extends Fragment {

    public tozeur() {
        super(R.layout.fragment_tozeur);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // ===== Favoris (code du membre) =====
        Button btn = view.findViewById(R.id.btnFavoriVille);
        SharedPreferences prefs = requireContext().getSharedPreferences("MesFavoris", 0);

        Set<String> villes = new HashSet<>(prefs.getStringSet("villes", new HashSet<>()));
        actualiser(btn, villes.contains("Tozeur"));

        btn.setOnClickListener(v -> {
            Set<String> liste = new HashSet<>(prefs.getStringSet("villes", new HashSet<>()));

            if (liste.contains("Tozeur")) {
                liste.remove("Tozeur");
                actualiser(btn, false);
            } else {
                liste.add("Tozeur");
                actualiser(btn, true);
            }

            prefs.edit().putStringSet("villes", liste).apply();
        });

        // ===== Géolocalisation =====
        // Coordonnées approximatives : à vérifier sur OpenStreetMap
        site chebika = new site(71, "Oasis de Chebika", "", "Tozeur", "Nature", 34.3170, 7.9310);
        site tamerza = new site(72, "Oasis de Tamerza", "", "Tozeur", "Nature", 34.3890, 7.9400);
        site ongJmel = new site(73, "Ong Jmel", "", "Tozeur", "Nature", 33.9500, 7.8500);
        site medina = new site(74, "Médina de Tozeur", "", "Tozeur", "Culture", 33.9190, 8.1330);

        configurerBoutons(view, R.id.btnChebikaMaps, R.id.btnChebikaCarte, chebika);
        configurerBoutons(view, R.id.btnTamerzaMaps, R.id.btnTamerzaCarte, tamerza);
        configurerBoutons(view, R.id.btnOngJmelMaps, R.id.btnOngJmelCarte, ongJmel);
        configurerBoutons(view, R.id.btnMedinaMaps, R.id.btnMedinaCarte, medina);
    }

    private void actualiser(Button btn, boolean favori) {
        btn.setText(favori ? "♥ Retirer des favoris" : "♡ Ajouter Tozeur aux favoris");
    }

    private void configurerBoutons(View view, int idExterne, int idIntegree, site s) {
        Button btnExterne = view.findViewById(idExterne);
        btnExterne.setOnClickListener(v -> maputils.ouvrirDansCarte(requireContext(), s));

        Button btnIntegree = view.findViewById(idIntegree);
        btnIntegree.setOnClickListener(v -> {
            Intent i = new Intent(requireContext(), CarteActivity.class);
            i.putExtra("nom", s.getNom());
            i.putExtra("lat", s.getLatitude());
            i.putExtra("lng", s.getLongitude());
            startActivity(i);
        });
    }
}