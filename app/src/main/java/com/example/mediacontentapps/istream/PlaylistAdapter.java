package com.example.mediacontentapps.istream;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mediacontentapps.R;
import com.example.mediacontentapps.data.PlaylistItem;

import java.util.List;

public class PlaylistAdapter extends RecyclerView.Adapter<PlaylistAdapter.PlaylistViewHolder> {
    public interface OnPlaylistClickListener {
        void onPlaylistClick(PlaylistItem item);
    }

    public interface OnDeleteClickListener {
        void onDeleteClick(PlaylistItem item);
    }

    private final List<PlaylistItem> items;
    private final OnPlaylistClickListener clickListener;
    private final OnDeleteClickListener deleteClickListener;

    public PlaylistAdapter(List<PlaylistItem> items, OnPlaylistClickListener clickListener,
                           OnDeleteClickListener deleteClickListener) {
        this.items = items;
        this.clickListener = clickListener;
        this.deleteClickListener = deleteClickListener;
    }

    @NonNull
    @Override
    public PlaylistViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_playlist, parent, false);
        return new PlaylistViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaylistViewHolder holder, int position) {
        PlaylistItem item = items.get(position);
        holder.txtVideoUrl.setText(item.videoUrl);
        holder.itemView.setOnClickListener(v -> clickListener.onPlaylistClick(item));
        holder.btnDelete.setOnClickListener(v -> deleteClickListener.onDeleteClick(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class PlaylistViewHolder extends RecyclerView.ViewHolder {
        TextView txtVideoUrl;
        Button btnDelete;

        PlaylistViewHolder(@NonNull View itemView) {
            super(itemView);
            txtVideoUrl = itemView.findViewById(R.id.txtVideoUrl);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
