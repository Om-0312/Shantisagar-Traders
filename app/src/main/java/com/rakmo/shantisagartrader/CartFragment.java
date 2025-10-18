package com.rakmo.shantisagartrader;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CartFragment extends Fragment implements CartAdapter.CartUpdateListener {
    private RecyclerView recyclerView;
    private CartAdapter cartAdapter;
    private TextView tvTotalPrice;
    private Button btnCheckout;
    private List<Product> cartList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cart, container, false);

        recyclerView = view.findViewById(R.id.recyclerCart);
        tvTotalPrice = view.findViewById(R.id.tvTotalPrice);
        btnCheckout = view.findViewById(R.id.btnCheckout);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // ✅ Get products from Cart
        cartList = Cart.getInstance().getCartItems();

        // ✅ Pass this fragment as listener
        cartAdapter = new CartAdapter(getContext(), cartList, this);
        recyclerView.setAdapter(cartAdapter);

        updateTotalPrice();

        btnCheckout.setOnClickListener(v -> {
            Cart.getInstance().clearCart();
            cartList.clear(); // Clear UI list as well
            cartAdapter.notifyDataSetChanged();
            updateTotalPrice();
        });

        return view;
    }

    @Override
    public void onCartUpdated() {
        updateTotalPrice();
    }

    private void updateTotalPrice() {
        double total = 0;
        for (Product product : cartList) {
            int quantity = cartAdapter.getProductQuantity(product.getId()); // ✅ Get correct quantity
            total += product.getPrice() * quantity;
        }
        tvTotalPrice.setText("Total: ₹" + total);
    }
}
