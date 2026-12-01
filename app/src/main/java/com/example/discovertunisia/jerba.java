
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

public class jerba extends Fragment {

    public jerba() {
        super(R.layout.fragment_jerba);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btn = view.findViewById(R.id.btnFavoriVille);
        SharedPreferences prefs = requireContext().getSharedPreferences("MesFavoris", 0);

        Set<String> villes = new HashSet<>(prefs.getStringSet("villes", new HashSet<>()));
        actualiser(btn, villes.contains("Djerba"));

        btn.setOnClickListener(v -> {
            Set<String> liste = new HashSet<>(prefs.getStringSet("villes", new HashSet<>()));

            if (liste.contains("Djerba")) {
                liste.remove("Djerba");
                actualiser(btn, false);
            } else {
                liste.add("Djerba");
                actualiser(btn, true);
            }

            prefs.edit().putStringSet("villes", liste).apply();
        });
    }

    private void actualiser(Button btn, boolean favori) {
        btn.setText(favori ? "♥ Retirer des favoris" : "♡ Ajouter Djerba aux favoris");
    }
}

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Coordonnées approximatives : à vérifier sur OpenStreetMap
        site houmtSouk = new site(21, "Houmt Souk", "", "Médenine", "Culture", 33.8756, 10.8575);
        site djerbahood = new site(22, "Djerbahood (Erriadh)", "", "Médenine", "Culture", 33.8070, 10.8610);
        site guellala = new site(23, "Guellala", "", "Médenine", "Culture", 33.7240, 10.8670);

        configurerBoutons(view, R.id.btnHoumtMaps, R.id.btnHoumtCarte, houmtSouk);
        configurerBoutons(view, R.id.btnDjerbahoodMaps, R.id.btnDjerbahoodCarte, djerbahood);
        configurerBoutons(view, R.id.btnGuellalaMaps, R.id.btnGuellalaCarte, guellala);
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