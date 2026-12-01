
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
