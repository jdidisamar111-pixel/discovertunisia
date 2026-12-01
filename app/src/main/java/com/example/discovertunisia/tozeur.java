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