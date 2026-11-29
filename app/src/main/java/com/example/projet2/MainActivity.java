package com.example.projet2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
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
        navigationView.setNavigationItemSelectedListener(element -> ouvrirElement(element));

        // 4. Au premier lancement, afficher l'accueil
        if (savedInstanceState == null) {
            afficherFragment(new fragment_accueil());
            navigationView.setCheckedItem(R.id.nav_accueil);
        }
    }

    // Choisit le fragment qui correspond à l'élément cliqué
    private boolean ouvrirElement(MenuItem element) {
        int id = element.getItemId();
        if (id == R.id.nav_accueil) {
            afficherFragment(new fragment_accueil());
        } else if (id == R.id.nav_sidibousaid) {
            afficherFragment(new fragment_sidibousaid());
        } else if (id == R.id.nav_eljem) {
            afficherFragment(new fragment_eljam());
        } else if (id == R.id.nav_tozeur) {
            afficherFragment(new fragment_tozeur());
        } else if (id == R.id.nav_djerba) {
            afficherFragment(new fragment_djerba());
        } else if (id == R.id.nav_carte) {
            afficherFragment(new fragment_carte());
        } else if (id == R.id.nav_apropos) {
            afficherFragment(new fragment_apropos());
        } else if (id == R.id.nav_contact) {
            afficherFragment(new fragment_carte());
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

    // Appelée par les boutons (android:onClick="ouvrirMaps") : ouvre le lieu dans Google Maps
    public void ouvrirMaps(View vue) {
        String lieu = (String) vue.getTag();
        Uri adresse = Uri.parse("https://www.google.com/maps/search/?api=1&query=" + Uri.encode(lieu));
        Intent intent = new Intent(Intent.ACTION_VIEW, adresse);
        startActivity(intent);
    }
}
