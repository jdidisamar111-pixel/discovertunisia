
package com.example.discovertunisia;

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
}
