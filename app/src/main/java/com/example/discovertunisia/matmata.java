package com.example.discovertunisia;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class matmata extends Fragment {

    public matmata() {
        super(R.layout.fragment_matmata);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Coordonnées approximatives : à vérifier sur OpenStreetMap
        site maisons = new site(31, "Maisons troglodytiques de Matmata", "", "Gabès", "Patrimoine", 33.5439, 9.9672);
        site sidiDriss = new site(32, "Hôtel Sidi Driss", "", "Gabès", "Patrimoine", 33.5445, 9.9690);
        site village = new site(33, "Village de Matmata", "", "Gabès", "Culture", 33.5440, 9.9680);

        configurerBoutons(view, R.id.btnMaisonsMaps, R.id.btnMaisonsCarte, maisons);
        configurerBoutons(view, R.id.btnSidiDrissMaps, R.id.btnSidiDrissCarte, sidiDriss);
        configurerBoutons(view, R.id.btnVillageMaps, R.id.btnVillageCarte, village);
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