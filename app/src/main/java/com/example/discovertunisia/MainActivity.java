package com.example.discovertunisia;
import android.widget.EditText;
import android.text.TextWatcher;
import android.text.Editable;

import android.os.Bundle;

import android.view.MenuItem;

import androidx.appcompat.app.ActionBarDrawerToggle;

import androidx.appcompat.app.AppCompatActivity;

import androidx.drawerlayout.widget.DrawerLayout;

import androidx.fragment.app.Fragment;

import com.google.android.material.appbar.MaterialToolbar;

import com.google.android.material.navigation.NavigationView;



public class MainActivity extends AppCompatActivity {



    private DrawerLayout drawerLayout;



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


        NavigationView navigationView = findViewById(R.id.navigationView);

        navigationView.setNavigationItemSelectedListener(
                element -> ouvrirElement(element)
        );

        EditText rechercheVille = navigationView.getHeaderView(0)
                .findViewById(R.id.rechercheVille);

        rechercheVille.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String texte = s.toString().toLowerCase().trim();

                for (int i = 0; i < navigationView.getMenu().size(); i++) {

                    MenuItem ville = navigationView.getMenu().getItem(i);

                    boolean visible = ville.getTitle().toString()
                            .toLowerCase().contains(texte);

                    ville.setVisible(visible);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Afficher la page Accueil au démarrage
        if (savedInstanceState == null) {
            afficherFragment(new AccueilFragment());
        }
    }


// 4. Au premier lancement, afficher l'accueil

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

        }else if (id == R.id.nav_monastir) {

            afficherFragment(new monastir());

        } else if (id == R.id.nav_tozeur) {

            afficherFragment(new tozeur());

        } else if (id == R.id.nav_sidibousaid) {

        afficherFragment(new sidibousaid());

    } else if (id == R.id.nav_tataouine) {

            afficherFragment(new tataouine());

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