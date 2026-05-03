package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/**
 * Adapter der styrer hvordan hver begivenhed vises i listen.
 */
public class EventAdapter extends ArrayAdapter<Event> {
    private final OnEventClickListener listener;

    // Interface til at håndtere klik på knapper i listen
    public interface OnEventClickListener {
        void onDetailsClick(Event event);
        void onSignUpClick(Event event);
    }

    public EventAdapter(Context context, List<Event> events, OnEventClickListener listener) {
        super(context, 0, events);
        this.listener = listener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Event event = getItem(position);
        View listItemView = convertView;

        // Oppuster layoutet hvis et eksisterende view ikke kan genbruges
        if (listItemView == null) {
            listItemView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_event, parent, false);
        }

        if (event != null) {
            ImageView ivLogo = listItemView.findViewById(R.id.ivEventLogo);
            TextView tvName = listItemView.findViewById(R.id.tvEventName);
            TextView tvDate = listItemView.findViewById(R.id.tvEventDate);
            TextView tvShortDesc = listItemView.findViewById(R.id.tvEventShortDesc);
            Button btnDetails = listItemView.findViewById(R.id.btnDetails);
            Button btnSignUp = listItemView.findViewById(R.id.btnSignUp);

            // Indsætter data fra Event-objektet i de enkelte views
            ivLogo.setImageResource(event.getImageResourceId());
            tvName.setText(event.getName());
            tvDate.setText(event.getDate());
            tvShortDesc.setText(event.getShortDescription());

            // Ændrer knappens tekst og status baseret på om man er tilmeldt
            if (event.isSignedUp()) {
                btnSignUp.setText("Tilmeldt ✓");
                btnSignUp.setEnabled(false);
            } else {
                btnSignUp.setText("Tilmeld");
                btnSignUp.setEnabled(true);
            }

            // Sender klik-hændelser videre til de definerede metoder
            btnDetails.setOnClickListener(v -> listener.onDetailsClick(event));
            btnSignUp.setOnClickListener(v -> listener.onSignUpClick(event));
        }

        return listItemView;
    }
}
