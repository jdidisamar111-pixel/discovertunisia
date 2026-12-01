package com.example.discovertunisia;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class sidibousaid extends Fragment {

    public sidibousaid() {
        super(R.layout.fragment_sidibousaid);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Noms et coordonnées à vérifier / adapter selon ton XML
        site site1 = new site(51, "Café des Nattes", "", "Tunis", "Culture", 36.8700, 10.3413);
        site site2 = new site(52, "Port de Sidi Bou Saïd", "", "Tunis", "Culture", 36.8710, 10.3470);
        site site3 = new site(53, "Ennejma Ezzahra", "", "Tunis", "Patrimoine", 36.8723, 10.3475);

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