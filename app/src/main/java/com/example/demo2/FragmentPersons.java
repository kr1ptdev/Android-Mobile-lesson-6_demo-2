package com.example.demo2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import java.util.ArrayList;
import java.util.List;

public class FragmentPersons extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_persons, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        List<Person> list = new ArrayList<>();
        list.add(new Person("William Blake", "Android programmer", 25));
        list.add(new Person("Sarah White", "Selling manager", 29));
        list.add(new Person("Steven Brown", "PHP programmer", 21));
        list.add(new Person("John Orange", "Web designer", 32));
        list.add(new Person("Emma Lynch", "Advertising manager", 27));
        list.add(new Person("Susanna Peach", "Insurance agent", 24));

        recyclerView.setAdapter(new PersonAdapter(list, person ->
                Snackbar.make(view, getString(R.string.person_clicked, person.getName()),
                        Snackbar.LENGTH_SHORT).show()));
    }
}