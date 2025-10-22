package edu.pe.senati.example.myapplication.ui;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import edu.pe.senati.example.myapplication.R;
import edu.pe.senati.example.myapplication.databinding.FragmentMenuBinding;
import edu.pe.senati.example.myapplication.databinding.FragmentOlvidasteBinding;

public class Olvidaste extends Fragment {
    FragmentOlvidasteBinding binding;
    View view;
    Context context;
    NavController navController;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentOlvidasteBinding.inflate(inflater, container,false);
        return view = binding.getRoot();
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view,savedInstanceState);
        context = getContext();
        navController = Navigation.findNavController(view);
    }

}