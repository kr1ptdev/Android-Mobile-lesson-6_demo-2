package com.example.demo2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PersonAdapter extends RecyclerView.Adapter<PersonAdapter.PersonViewHolder> {

    public interface OnPersonClickListener {
        void onClick(Person person);
    }

    private final List<Person> persons;
    private final OnPersonClickListener listener;

    public PersonAdapter(List<Person> persons, OnPersonClickListener listener) {
        this.persons = persons;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PersonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_person, parent, false);
        return new PersonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PersonViewHolder holder, int position) {
        Person person = persons.get(position);
        holder.tvName.setText(person.getName());
        holder.tvSpeciality.setText(person.getSpeciality());
        holder.tvAge.setText(person.getAge() + " лет");
        holder.itemView.setOnClickListener(v -> listener.onClick(person));
    }

    @Override
    public int getItemCount() {
        return persons.size();
    }

    static class PersonViewHolder extends RecyclerView.ViewHolder {
        final TextView tvName;
        final TextView tvSpeciality;
        final TextView tvAge;

        PersonViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvSpeciality = itemView.findViewById(R.id.tvSpeciality);
            tvAge = itemView.findViewById(R.id.tvAge);
        }
    }
}