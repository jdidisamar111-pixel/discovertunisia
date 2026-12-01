package com.example.discovertunisia;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class monastir extends Fragment {

    public monastir() {
        super(R.layout.fragment_monastir);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Coordonnées approximatives : à vérifier sur OpenStreetMap
        site ribat = new site(41, "Ribat de Monastir", "", "Monastir", "Patrimoine", 35.7769, 10.8353);
        site mausolee = new site(42, "Mausolée Habib Bourguiba", "", "Monastir", "Culture", 35.7700, 10.8260);
        site marina = new site(43, "Marina de Monastir", "", "Monastir", "Nature", 35.7790, 10.8330);

        configurerBoutons(view, R.id.btnRibatMaps, R.id.btnRibatCarte, ribat);
        configurerBoutons(view, R.id.btnMausoleeMaps, R.id.btnMausoleeCarte, mausolee);
        configurerBoutons(view, R.id.btnMarinaMaps, R.id.btnMarinaCarte, marina);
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