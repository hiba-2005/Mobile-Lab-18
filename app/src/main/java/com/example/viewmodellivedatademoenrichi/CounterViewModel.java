package com.example.viewmodellivedatademoenrichi;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/*
 * CounterViewModel
 * ----------------
 * Cette classe contient la logique métier de l’application.
 * Le ViewModel survit aux rotations d’écran.
 */

public class CounterViewModel extends ViewModel {

    // MutableLiveData = données observables modifiables
    private final MutableLiveData<Integer> countLiveData = new MutableLiveData<>();

    // Constructeur appelé une seule fois
    public CounterViewModel() {

        // Valeur initiale du compteur
        countLiveData.setValue(0);
    }

    // Incrémenter le compteur
    public void increment() {

        Integer current = countLiveData.getValue();

        if (current != null) {

            // Mise à jour de la valeur
            countLiveData.setValue(current + 1);
        }
    }

    // Décrémenter le compteur
    public void decrement() {

        Integer current = countLiveData.getValue();

        if (current != null) {

            countLiveData.setValue(current - 1);
        }
    }

    // Réinitialiser le compteur
    public void reset() {

        countLiveData.setValue(0);
    }

    /*
     * Exemple avancé :
     * Mise à jour depuis un thread background
     * postValue() est thread-safe
     */
    public void incrementFromBackground() {

        new Thread(() -> {

            Integer current = countLiveData.getValue();

            if (current != null) {

                countLiveData.postValue(current + 1);
            }

        }).start();
    }

    // Retourne un LiveData en lecture seule
    public LiveData<Integer> getCount() {

        return countLiveData;
    }
}