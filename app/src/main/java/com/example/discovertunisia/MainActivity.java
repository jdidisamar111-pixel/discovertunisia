package com.example.discovertunisia;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private String texteRecherche = "";
    private String categorieChoisie = "Toutes";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. La barre d'outils devient la barre d'action de l'activité
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // 2. Le bouton ☰ ouvre et ferme le menu latéral
        drawerLayout = findViewById(R.id.drawerLayout);
        ActionBarDrawerToggle boutonMenu = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.menu_ouvrir, R.string.menu_fermer);
        drawerLayout.addDrawerListener(boutonMenu);
        boutonMenu.syncState();

        // 3. Un clic sur un élément du menu appelle ouvrirElement
        navigationView = findViewById(R.id.navigationView);
        navigationView.setNavigationItemSelectedListener(
                element -> ouvrirElement(element)
        );

        View headerView = navigationView.getHeaderView(0);
        EditText rechercheVille = headerView.findViewById(R.id.rechercheVille);
        Spinner spinnerCategorie = headerView.findViewById(R.id.spinnerCategorie);

        // Préparer la liste des catégories dans le Spinner
        String[] categories = {"Toutes", "Plage", "Nature", "Culture", "Patrimoine"};
        ArrayAdapter<String> adapterCategorie = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categories
        );
        adapterCategorie.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategorie.setAdapter(adapterCategorie);

        // Recherche par nom de ville
        rechercheVille.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                texteRecherche = s.toString().toLowerCase().trim();
                filtrerMenu();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Filtrage par catégorie
        spinnerCategorie.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                categorieChoisie = parent.getItemAtPosition(position).toString();
                filtrerMenu();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                categorieChoisie = "Toutes";
                filtrerMenu();
            }
        });

        // 4. Au premier lancement, afficher l'accueil
        if (savedInstanceState == null) {
            afficherFragment(new AccueilFragment());
        }
    }

    // Associe chaque ville du menu à sa catégorie (à ajuster selon ton choix)
    private String getCategorieVille(int itemId) {
        if (itemId == R.id.nav_bizerte || itemId == R.id.nav_jerba || itemId == R.id.nav_monastir) {
            return "Plage";
        } else if (itemId == R.id.nav_beja || itemId == R.id.nav_tozeur) {
            return "Nature";
        } else if (itemId == R.id.nav_sidibousaid) {
            return "Culture";
        } else if (itemId == R.id.nav_matmata || itemId == R.id.nav_tataouine) {
            return "Patrimoine";
        } else if (itemId == R.id.nav_itineraires) {
            return "Toutes";
        }
        return "Toutes";
    }

    // Filtre le menu selon le texte saisi et la catégorie sélectionnée
    private void filtrerMenu() {
        for (int i = 0; i < navigationView.getMenu().size(); i++) {
            MenuItem ville = navigationView.getMenu().getItem(i);

            boolean correspondTexte = texteRecherche.isEmpty()
                    || ville.getTitle().toString().toLowerCase().contains(texteRecherche);

            String catVille = getCategorieVille(ville.getItemId());
            boolean correspondCategorie = categorieChoisie.equals("Toutes")
                    || catVille.equalsIgnoreCase(categorieChoisie);

            ville.setVisible(correspondTexte && correspondCategorie);
        }
    }

    // Choisit le fragment qui correspond à l'élément cliqué
    private boolean ouvrirElement(MenuItem element) {
        int id = element.getItemId();

        if (id == R.id.nav_beja) {
            afficherFragment(new beja());
        } else if (id == R.id.nav_bizerte) {
            afficherFragment(new bizerte());
        } else if (id == R.id.nav_jerba) {
            afficherFragment(new jerba());
        } else if (id == R.id.nav_matmata) {
            afficherFragment(new matmata());
        } else if (id == R.id.nav_monastir) {
            afficherFragment(new monastir());
        } else if (id == R.id.nav_tozeur) {
            afficherFragment(new tozeur());
        } else if (id == R.id.nav_sidibousaid) {
            afficherFragment(new sidibousaid());
        } else if (id == R.id.nav_tataouine) {
            afficherFragment(new tataouine());
        } else if (id == R.id.nav_itineraires) {
            afficherFragment(new ItinerairesFragment());
        } else if (id == R.id.nav_itineraires) {
            afficherFragment(new ItinerairesFragment());
        }


        else if (element.getItemId() == R.id.nav_favoris) {
            afficherFragment(new MesFavorisFragment());
        }



        drawerLayout.closeDrawers();
        return true;
    }

    // Place un fragment dans la zone conteneurFragment
    private void afficherFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.conteneurFragment, fragment)
                .commit();
    }
}