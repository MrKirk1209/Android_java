package com.example.lr5;

import android.app.AlertDialog;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FeedbackFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FeedbackFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    private Button button_push;
    private EditText editTextText2, editTextText3, editTextText4, editTextTextEmailAddress2;

    public FeedbackFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment FeedbackFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static FeedbackFragment newInstance(String param1, String param2) {
        FeedbackFragment fragment = new FeedbackFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_feedback, container, false);

        button_push = view.findViewById(R.id.button_push);
        editTextText2 = view.findViewById(R.id.editTextText2);
        editTextText3 = view.findViewById(R.id.editTextText3);
        editTextText4 = view.findViewById(R.id.editTextText4);
        editTextTextEmailAddress2 = view.findViewById(R.id.editTextTextEmailAddress2);


        button_push.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (isAnyFieldFilled()){
                    clearFields();
                    showSuccessDialog();
                }
            }
        });

        return view;
    }
    private void showSuccessDialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        builder.setTitle("Заявка")
                .setMessage("Ваша заявка принята")
                .setPositiveButton("OK", null) // null - просто закрывает диалог
                .show();
    }
    private boolean clearFields() {
        if (editTextText2 != null) editTextText2.setText("");
        if (editTextText3 != null) editTextText3.setText("");
        if (editTextText4 != null) editTextText4.setText("");
        if (editTextTextEmailAddress2 != null) editTextTextEmailAddress2.setText("");
        return true;
    }
    private boolean isAnyFieldFilled() {
        return !editTextText2.getText().toString().trim().isEmpty() ||
                !editTextText3.getText().toString().trim().isEmpty() ||
                !editTextText4.getText().toString().trim().isEmpty() ||
                !editTextTextEmailAddress2.getText().toString().trim().isEmpty();
    }
}

