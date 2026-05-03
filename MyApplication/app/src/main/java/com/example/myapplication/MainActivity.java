package com.example.myapplication;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

/**
 * Applikationens hovedskærm der viser en liste over begivenheder.
 */
public class MainActivity extends AppCompatActivity implements EventAdapter.OnEventClickListener {

    private List<Event> allEvents;
    private List<Event> displayedEvents;
    private EventAdapter adapter;
    private EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialiserer datalisten
        setupEvents();

        etSearch = findViewById(R.id.etSearch);
        ListView listView = findViewById(R.id.listView);

        // Opsætter listen og tilknytter adapteren
        displayedEvents = new ArrayList<>(allEvents);
        adapter = new EventAdapter(this, displayedEvents, this);
        listView.setAdapter(adapter);

        // Lytter på søgeknappen for at filtrere listen
        findViewById(R.id.btnSearch).setOnClickListener(v -> filterEvents());
    }

    // Opretter de hardcodede begivenheder til listen
    private void setupEvents() {
        allEvents = new ArrayList<>();
        
        allEvents.add(new Event(
                "Fodbold Turnering", 
                "12. Nov 2023", 
                "Årlig indendørs turnering for alle aldre.", 
                "Kom og vær med til årets sjoveste fodbolddag! Vi dyster i lokale hold, og der er præmier til vinderne.", 
                "https://www.dbu.dk", 
                R.drawable.fodbold));

        allEvents.add(new Event(
                "Bogklub Møde", 
                "18. Nov 2023", 
                "Vi diskuterer månedens bog i hyggelige rammer.", 
                "Denne måned læser vi 'Den Gamle Mand og Havet'. Vi mødes over en kop kaffe.", 
                "https://www.bibliotek.dk",
                R.drawable.biblotek));

        allEvents.add(new Event(
                "Natur Pleje", 
                "25. Nov 2023", 
                "Hjælp os med at plante nye træer i lokalområdet.", 
                "Vi mødes ved skoven kl. 10:00. Foreningen sørger for redskaber og frokost.", 
                "https://www.dn.dk",
                R.drawable.bn));
    }

    // Filtrerer listen baseret på tekst i søgefeltet
    private void filterEvents() {
        String query = etSearch.getText().toString().toLowerCase().trim();
        displayedEvents.clear();
        
        if (query.isEmpty()) {
            displayedEvents.addAll(allEvents);
        } else {
            for (Event event : allEvents) {
                if (event.getName().toLowerCase().contains(query)) {
                    displayedEvents.add(event);
                }
            }
        }
        // Opdaterer den grafiske liste
        adapter.notifyDataSetChanged();
    }

    // Navigerer til detaljeskærmen for den valgte begivenhed
    @Override
    public void onDetailsClick(Event event) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra("EVENT_DATA", event);
        startActivity(intent);
    }

    // Viser en dialogboks for at bekræfte tilmelding
    @Override
    public void onSignUpClick(Event event) {
        new AlertDialog.Builder(this)
                .setTitle("Bekræft Tilmelding")
                .setMessage("Vil du tilmelde dig: " + event.getName() + "?")
                .setPositiveButton("Ja, tilmeld mig", (dialog, which) -> {
                    event.setSignedUp(true);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "Du er nu tilmeldt!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Fortryd", null)
                .show();
    }
}
