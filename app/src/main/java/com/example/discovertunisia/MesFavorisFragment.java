
package com.example.discovertunisia;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Set;

public class MesFavorisFragment extends Fragment {

    public MesFavorisFragment() {
        super(R.layout.fragment_mes_favoris);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        LinearLayout liste = view.findViewById(R.id.listeFavoris);

        SharedPreferences prefs = requireContext()
                .getSharedPreferences("MesFavoris", 0);

        Set<String> villes = prefs.getStringSet("villes", null);

        liste.removeAllViews();

        if (villes == null || villes.isEmpty()) {
            TextView vide = new TextView(requireContext());
            vide.setText("Aucune ville dans vos favoris ❤️");
            vide.setTextSize(18);
            vide.setPadding(10, 20, 10, 20);
            liste.addView(vide);
        } else {
            for (String ville : villes) {
                TextView item = new TextView(requireContext());
                item.setText("♥  " + ville);
                item.setTextSize(20);
                item.setTextColor(0xFF263D2B);
                item.setPadding(15, 20, 15, 20);
                liste.addView(item);
            }
        }
    }
}
