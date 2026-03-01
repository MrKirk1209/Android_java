package com.example.lr2_1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder> {

    private List<Recipe> recipeList;
    private OnItemClickListener listener;


    public interface OnItemClickListener {
        void onItemClick(Recipe recipe);
    }


    public RecipeAdapter(List<Recipe> recipeList, OnItemClickListener listener) {
        this.recipeList = recipeList;
        this.listener = listener;
    }

    public RecipeAdapter(List<Recipe> recipeList) {
        this.recipeList = recipeList;
    }


    public void setFilteredList(List<Recipe> filteredList) {
        this.recipeList = filteredList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recipe, parent, false);
        return new RecipeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        Recipe recipe = recipeList.get(position);


        holder.tvTitle.setText(recipe.titleResId);


        holder.tvIngredients.setVisibility(View.GONE);
        holder.tvSteps.setVisibility(View.GONE);


        holder.itemView.setOnClickListener(v -> {

            android.content.Intent intent = new android.content.Intent(v.getContext(), RecipeDetailActivity.class);


            intent.putExtra("TITLE_ID", recipe.titleResId);
            intent.putExtra("INGR_ID", recipe.ingredientsResId);
            intent.putExtra("STEPS_ID", recipe.stepsResId);
            intent.putExtra("CATEGORY", recipe.category);
            intent.putExtra("CUISINE", recipe.cuisine);


            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return recipeList.size();
    }

    public static class RecipeViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvIngredients, tvSteps;

        public RecipeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvIngredients = itemView.findViewById(R.id.tvIngredients);
            tvSteps = itemView.findViewById(R.id.tvSteps);
        }
    }
}
