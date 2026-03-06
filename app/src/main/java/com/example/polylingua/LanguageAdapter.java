package com.example.polylingua.activities;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.polylingua.R;
import com.example.polylingua.model.LanguageItem;

import java.util.List;

public class LanguageAdapter extends RecyclerView.Adapter<LanguageAdapter.ViewHolder> {

    Context context;
    List<LanguageItem> list;

    public LanguageAdapter(Context context, List<LanguageItem> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_language, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        LanguageItem item = list.get(position);

        // Add flag emoji with language name
        holder.languageName.setText(getFlag(item.name) + " " + item.name);

        // Keep original color
        holder.card.setCardBackgroundColor(item.color);

        // Rounded corners
        holder.card.setRadius(40f);

        // Small shadow
        holder.card.setCardElevation(10f);

        holder.card.setOnClickListener(v -> {

            Intent intent = new Intent(context, LevelSelectionActivity.class);
            intent.putExtra("language", item.name);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // FLAG METHOD
    private String getFlag(String language){

        switch (language){

            case "Telugu": return "🇮🇳";
            case "Hindi": return "🇮🇳";
            case "English": return "🇺🇸";
            case "Spanish": return "🇪🇸";
            case "French": return "🇫🇷";
            case "German": return "🇩🇪";
            case "Japanese": return "🇯🇵";
            case "Korean": return "🇰🇷";
            case "Chinese": return "🇨🇳";
            case "Portuguese": return "🇵🇹";
            case "Russian": return "🇷🇺";

            default: return "";
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView languageName;
        CardView card;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            languageName = itemView.findViewById(R.id.languageName);
            card = itemView.findViewById(R.id.languageCard);
        }
    }
}