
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

public class tataouine extends Fragment {

    public tataouine() {
        super(R.layout.fragment_tataouine);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Coordonnées approximatives : à vérifier sur OpenStreetMap
        site ouledSoltane = new site(61, "Ksar Ouled Soltane", "", "Tataouine", "Patrimoine", 32.8700, 10.4600);
        site chenini = new site(62, "Village de Chenini", "", "Tataouine", "Culture", 32.9100, 10.2830);
        site hadada = new site(63, "Ksar Hadada", "", "Tataouine", "Patrimoine", 32.7500, 10.3500);
        site douiret = new site(64, "Village de Douiret", "", "Tataouine", "Culture", 32.8600, 10.2000);

        configurerBoutons(view, R.id.btnSoltaneMaps, R.id.btnSoltaneCarte, ouledSoltane);
        configurerBoutons(view, R.id.btnCheniniMaps, R.id.btnCheniniCarte, chenini);
        configurerBoutons(view, R.id.btnHadadaMaps, R.id.btnHadadaCarte, hadada);
        configurerBoutons(view, R.id.btnDouiretMaps, R.id.btnDouiretCarte, douiret);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btn = view.findViewById(R.id.btnFavoriVille);
        SharedPreferences prefs = requireContext().getSharedPreferences("MesFavoris", 0);

        Set<String> villes = new HashSet<>(prefs.getStringSet("villes", new HashSet<>()));
        actualiser(btn, villes.contains("Tataouine"));

        btn.setOnClickListener(v -> {
            Set<String> liste = new HashSet<>(prefs.getStringSet("villes", new HashSet<>()));

            if (liste.contains("Tataouine")) {
                liste.remove("Tataouine");
                actualiser(btn, false);
            } else {
                liste.add("Tataouine");
                actualiser(btn, true);
            }

            prefs.edit().putStringSet("villes", liste).apply();
        });
    }

    private void actualiser(Button btn, boolean favori) {
        btn.setText(favori ? "♥ Retirer des favoris" : "♡ Ajouter Tataouine aux favoris");
    }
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