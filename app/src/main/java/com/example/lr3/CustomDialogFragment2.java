package com.example.lr3;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;
import androidx.annotation.NonNull;

import java.util.ArrayList;

public class CustomDialogFragment2 extends DialogFragment {

    String[] animals = {"Корова", "Тигр", "Овца", "Лев", "Слон"};
    ArrayList<Integer> selectedItems = new ArrayList<>();

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
    AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle("Выберите всех хищников")
                .setMultiChoiceItems(animals, null, new DialogInterface.OnMultiChoiceClickListener() {
        @Override
        public void onClick(DialogInterface dialog, int which, boolean isChecked) {
            if (isChecked) {
                selectedItems.add(which);
            } else {
                selectedItems.remove(Integer.valueOf(which));
            }
        }
    })
            .setPositiveButton("Проверить", new DialogInterface.OnClickListener() {
        @Override
        public void onClick(DialogInterface dialog, int which) {
            boolean correct = selectedItems.contains(1)
                    && selectedItems.contains(3)
                    && selectedItems.size() == 2;

            if (correct) {
                Toast.makeText(getActivity(), "Все верно!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getActivity(), "Ошибка! Все кнопки скрыты.", Toast.LENGTH_SHORT).show();
                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).hideAllButtons();
                }
            }
        }
    })
            .setNegativeButton("Отмена", (dialog, which) -> dialog.dismiss());

        return builder.create();
}
}
