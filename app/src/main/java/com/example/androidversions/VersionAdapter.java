package com.example.androidversions;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

class VersionAdapter extends RecyclerView.Adapter<VersionAdapter.Holder> {
    private List<AndroidVersion> items;

    VersionAdapter(List<AndroidVersion> items) {
        this.items = items;
    }

    void update(List<AndroidVersion> versions) {
        items = versions;
        notifyDataSetChanged();
    }

    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int type) {
        View row = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_version, parent, false);
        return new Holder(row);
    }

    @Override
    public void onBindViewHolder(Holder holder, int position) {
        AndroidVersion item = items.get(position);
        Context context = holder.card.getContext();
        holder.logo.setImageResource(item.imageResId);
        holder.name.setText(item.codeName);
        holder.number.setText(context.getString(R.string.number, item.version));
        holder.card.setCardBackgroundColor(context.getColor(position % 2 == 0 ? R.color.even : R.color.odd));
        holder.card.setOnClickListener(v -> {
            Toast.makeText(context, context.getString(R.string.selected, item.codeName, item.version),
                    Toast.LENGTH_SHORT).show();
            new AlertDialog.Builder(context)
                    .setIcon(item.imageResId)
                    .setTitle(item.codeName)
                    .setMessage(context.getString(R.string.number, item.version))
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
        });
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class Holder extends RecyclerView.ViewHolder {
        final CardView card;
        final ImageView logo;
        final TextView name, number;

        Holder(View view) {
            super(view);
            card = (CardView) view;
            logo = view.findViewById(R.id.logo);
            name = view.findViewById(R.id.name);
            number = view.findViewById(R.id.number);
        }
    }
}
