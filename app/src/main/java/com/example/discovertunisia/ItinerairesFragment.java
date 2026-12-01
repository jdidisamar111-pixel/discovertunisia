package com.example.discovertunisia;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ItinerairesFragment extends Fragment {

    private List<Itineraire> listeItineraires = new ArrayList<>();
    private Itineraire itineraireSelectionne = null;

    private ListView listViewItineraires;
    private TextView tvListeItinerairesVide;
    private LinearLayout zoneDetailItineraire;
    private TextView tvItineraireActif;
    private TextView tvSitesVides;
    private ListView listViewSitesItineraire;

    private final String[] sitesDisponibles = {
            "Corniche & Cap Blanc (Bizerte)",
            "Fort Ribat (Monastir)",
            "Lagune & Plages (Jerba)",
            "Ksar & Oasis (Tozeur)",
            "Sidi Bou Saïd",
            "Habitations troglodytes (Matmata)",
            "Ksour de Tataouine",
            "Forêts & Nature (Béja)"
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_itineraires, container, false);

        Button btnCreer = view.findViewById(R.id.btnCreerItineraire);
        tvListeItinerairesVide = view.findViewById(R.id.tvListeItinerairesVide);
        listViewItineraires = view.findViewById(R.id.listViewItineraires);
        zoneDetailItineraire = view.findViewById(R.id.zoneDetailItineraire);
        tvItineraireActif = view.findViewById(R.id.tvItineraireActif);
        Button btnAjouterSite = view.findViewById(R.id.btnAjouterSite);
        Button btnSauvegarder = view.findViewById(R.id.btnSauvegarderItineraire);
        tvSitesVides = view.findViewById(R.id.tvSitesVides);
        listViewSitesItineraire = view.findViewById(R.id.listViewSitesItineraire);

        listeItineraires = ItineraireStorage.chargerItineraires(requireContext());
        rafraichirListeItineraires();

        btnCreer.setOnClickListener(v -> afficherDialogCreation());

        listViewItineraires.setOnItemClickListener((parent, itemView, position, id) -> {
            itineraireSelectionne = listeItineraires.get(position);
            zoneDetailItineraire.setVisibility(View.VISIBLE);
            rafraichirSitesItineraire();
        });

        btnAjouterSite.setOnClickListener(v -> {
            if (itineraireSelectionne == null) {
                Toast.makeText(getContext(), "Sélectionnez d'abord un itinéraire", Toast.LENGTH_SHORT).show();
                return;
            }
            afficherDialogAjoutSite();
        });

        btnSauvegarder.setOnClickListener(v -> {
            ItineraireStorage.sauvegarderItineraires(requireContext(), listeItineraires);
            Toast.makeText(getContext(), "Itinéraires sauvegardés", Toast.LENGTH_SHORT).show();
        });

        listViewSitesItineraire.setOnItemClickListener((parent, itemView, position, id) -> {
            if (itineraireSelectionne == null) return;
            afficherDialogActionSite(position);
        });

        return view;
    }

    private void afficherDialogCreation() {
        EditText inputNom = new EditText(getContext());
        inputNom.setHint("Ex: Découverte du Nord");

        new AlertDialog.Builder(getContext())
                .setTitle("Nouvel itinéraire")
                .setView(inputNom)
                .setPositiveButton("Créer", (dialog, which) -> {
                    String nom = inputNom.getText().toString().trim();
                    if (nom.isEmpty()) {
                        Toast.makeText(getContext(), "Le nom de l'itinéraire est obligatoire", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Itineraire nouveau = new Itineraire(nom);
                    listeItineraires.add(nouveau);
                    itineraireSelectionne = nouveau;
                    ItineraireStorage.sauvegarderItineraires(requireContext(), listeItineraires);

                    rafraichirListeItineraires();
                    zoneDetailItineraire.setVisibility(View.VISIBLE);
                    rafraichirSitesItineraire();
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void afficherDialogAjoutSite() {
        new AlertDialog.Builder(getContext())
                .setTitle("Ajouter un site")
                .setItems(sitesDisponibles, (dialog, which) -> {
                    String siteChoisi = sitesDisponibles[which];
                    if (itineraireSelectionne.getSites().contains(siteChoisi)) {
                        Toast.makeText(getContext(), "Ce site est déjà dans l'itinéraire", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    itineraireSelectionne.getSites().add(siteChoisi);
                    ItineraireStorage.sauvegarderItineraires(requireContext(), listeItineraires);
                    rafraichirSitesItineraire();
                })
                .show();
    }

    private void afficherDialogActionSite(int position) {
        List<String> sites = itineraireSelectionne.getSites();
        String site = sites.get(position);

        String[] actions = {"Monter (↑)", "Descendre (↓)", "Retirer du parcours"};

        new AlertDialog.Builder(getContext())
                .setTitle(site)
                .setItems(actions, (dialog, which) -> {
                    if (which == 0) {
                        if (position > 0) {
                            Collections.swap(sites, position, position - 1);
                            ItineraireStorage.sauvegarderItineraires(requireContext(), listeItineraires);
                            rafraichirSitesItineraire();
                        } else {
                            Toast.makeText(getContext(), "Déjà en première position", Toast.LENGTH_SHORT).show();
                        }
                    } else if (which == 1) {
                        if (position < sites.size() - 1) {
                            Collections.swap(sites, position, position + 1);
                            ItineraireStorage.sauvegarderItineraires(requireContext(), listeItineraires);
                            rafraichirSitesItineraire();
                        } else {
                            Toast.makeText(getContext(), "Déjà en dernière position", Toast.LENGTH_SHORT).show();
                        }
                    } else if (which == 2) {
                        sites.remove(position);
                        ItineraireStorage.sauvegarderItineraires(requireContext(), listeItineraires);
                        rafraichirSitesItineraire();
                    }
                })
                .show();
    }

    private void rafraichirListeItineraires() {
        if (listeItineraires.isEmpty()) {
            tvListeItinerairesVide.setVisibility(View.VISIBLE);
            listViewItineraires.setVisibility(View.GONE);
            zoneDetailItineraire.setVisibility(View.GONE);
            return;
        }

        tvListeItinerairesVide.setVisibility(View.GONE);
        listViewItineraires.setVisibility(View.VISIBLE);

        List<String> labels = new ArrayList<>();
        for (Itineraire it : listeItineraires) {
            labels.add(it.getNom() + " (" + it.getSites().size() + " sites)");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                labels
        );
        listViewItineraires.setAdapter(adapter);
    }

    private void rafraichirSitesItineraire() {
        if (itineraireSelectionne == null) return;

        tvItineraireActif.setText("Itinéraire : " + itineraireSelectionne.getNom());
        List<String> sites = itineraireSelectionne.getSites();

        if (sites.isEmpty()) {
            tvSitesVides.setVisibility(View.VISIBLE);
            listViewSitesItineraire.setVisibility(View.GONE);
            return;
        }

        tvSitesVides.setVisibility(View.GONE);
        listViewSitesItineraire.setVisibility(View.VISIBLE);

        List<String> lignes = new ArrayList<>();
        for (int i = 0; i < sites.size(); i++) {
            lignes.add((i + 1) + ". " + sites.get(i));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                lignes
        );
        listViewSitesItineraire.setAdapter(adapter);
    }
}