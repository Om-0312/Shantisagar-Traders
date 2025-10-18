package com.rakmo.shantisagartrader;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {
    private Context context;
    private List<Product> cartItems;
    private CartUpdateListener cartUpdateListener;

    // ✅ Track quantity for each product
    private HashMap<Integer, Integer> productQuantities = new HashMap<>();

    public interface CartUpdateListener {
        void onCartUpdated();
    }

    public CartAdapter(Context context, List<Product> cartItems, CartUpdateListener listener) {
        this.context = context;
        this.cartItems = cartItems;
        this.cartUpdateListener = listener;

        // ✅ Initialize product quantities
        for (Product product : cartItems) {
            productQuantities.put(product.getId(), 1); // Default quantity = 1
        }
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.cart_item, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        Product product = cartItems.get(position);
        int quantity = productQuantities.get(product.getId()); // ✅ Get the current quantity

        holder.productName.setText(product.getName());
        holder.productPrice.setText("₹" + (product.getPrice() * quantity)); // ✅ Update price based on quantity
        holder.productImage.setImageResource(product.getImageResourceId());
        holder.productQuantity.setText(String.valueOf(quantity)); // ✅ Update quantity text

        // ✅ Increase Quantity
        holder.btnIncrease.setOnClickListener(v -> {
            int newQuantity = productQuantities.get(product.getId()) + 1;
            productQuantities.put(product.getId(), newQuantity);
            notifyDataSetChanged();
            if (cartUpdateListener != null) {
                cartUpdateListener.onCartUpdated();
            }
        });

        // ✅ Decrease Quantity (ensure it doesn't go below 1)
        holder.btnDecrease.setOnClickListener(v -> {
            int newQuantity = productQuantities.get(product.getId()) - 1;
            if (newQuantity >= 1) {
                productQuantities.put(product.getId(), newQuantity);
                notifyDataSetChanged();
                if (cartUpdateListener != null) {
                    cartUpdateListener.onCartUpdated();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    // ✅ New method to get quantity of a product
    public int getProductQuantity(int productId) {
        return productQuantities.getOrDefault(productId, 1); // Default to 1 if not found
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder {
        TextView productName, productPrice, productQuantity;
        ImageView productImage;
        Button btnIncrease, btnDecrease;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            productName = itemView.findViewById(R.id.cartProductName);
            productPrice = itemView.findViewById(R.id.cartProductPrice);
            productImage = itemView.findViewById(R.id.cartProductImage);
            productQuantity = itemView.findViewById(R.id.cartProductQuantity); // ✅ Quantity TextView
            btnIncrease = itemView.findViewById(R.id.btnIncreaseQuantity);
            btnDecrease = itemView.findViewById(R.id.btnDecreaseQuantity);
        }
    }
}
