package com.example.discovertunisia;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class tozeur extends Fragment {

    public tozeur() {
        super(R.layout.fragment_tozeur);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Noms et coordonnées à vérifier / adapter selon ton XML
        site site1 = new site(71, "Médina de Tozeur (Ouled el Hadef)", "", "Tozeur", "Culture", 33.9190, 8.1330);
        site site2 = new site(72, "Chebika", "", "Tozeur", "Nature", 34.3170, 7.9310);
        site site3 = new site(73, "Chott el Jérid", "", "Tozeur", "Nature", 33.7000, 8.4000);

        configurerBoutons(view, R.id.btn1Maps, R.id.btn1Carte, site1);
        configurerBoutons(view, R.id.btn2Maps, R.id.btn2Carte, site2);
        configurerBoutons(view, R.id.btn3Maps, R.id.btn3Carte, site3);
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