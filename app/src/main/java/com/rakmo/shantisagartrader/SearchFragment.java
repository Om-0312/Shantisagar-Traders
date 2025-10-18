package com.rakmo.shantisagartrader;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SearchFragment extends Fragment {
    private EditText etSearch;
    private RecyclerView recyclerSearchResults;
    private ProductAdapter productAdapter;
    private List<Product> productList;
    private List<Product> filteredList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);

        etSearch = view.findViewById(R.id.etSearch);
        recyclerSearchResults = view.findViewById(R.id.recyclerSearchResults);
        recyclerSearchResults.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize product list (This should be fetched from a database or API in a real app)
        productList = new ArrayList<>();
        populateProductList();

        // Initialize filtered list and adapter
        filteredList = new ArrayList<>(productList);
        productAdapter = new ProductAdapter(getContext(), filteredList);
        recyclerSearchResults.setAdapter(productAdapter);

        // Search functionality
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterProducts(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        return view;
    }

    private void populateProductList() {
        productList = new ArrayList<>();
        productList.add(new Product(1, "Kurkure", "Crispy and crunchy snack", 10.0, R.drawable.kurkure));
        productList.add(new Product(2, "Bourbon", "Chocolate-filled biscuits", 30.0, R.drawable.bourbon));
        productList.add(new Product(3, "Lays Chips", "Potato chips with masala flavor", 20.0, R.drawable.lays));
        productList.add(new Product(4, "5 Star", "Chewy chocolate bar", 15.0, R.drawable.fivestar));
        productList.add(new Product(1, "Cadbury Dairy Milk Silk", "The perfect Valentine's Day gift for your Love", 90.0, R.drawable.dairymilksilk));
        productList.add(new Product(2, "Cadbury Dairy Milk Silk Dessert", "Delicious Dessert", 252.0, R.drawable.silkdessert));
        productList.add(new Product(3, "KITKAT Rich Chocolate Coated Wafer", "Nestle KitKat Dessert Delight Rich Chocolate Fudge is an indulgent play of rich chocolate and signature Kitkats crispiness that brings you to delight in every bite.", 182.0, R.drawable.kit1));
        productList.add(new Product(4, "Nestle Kitkat Chocolate & Perk Home Treats Bars", "Brand Is Nestle. With Nuts Is No. Type Is Milk Chocolate", 320.0, R.drawable.kit2));
        productList.add(new Product(5, "KitKat Heartful Bear Chocolate", "Indulge in a cute treat this Valentine's Day with the Kit Kat Heartful Bear Pack", 899.0, R.drawable.kit3));
        productList.add(new Product(6, "Cadbury Perk Home Treats Bars", "Crispy and crunchy snack", 172.0, R.drawable.perk1));
        productList.add(new Product(7, "Melody Chocolaty Toffee", "Perfect blend of chocolate and caramel", 98.0, R.drawable.melody));
        productList.add(new Product(8, "Kismi Assorted Toffees", "exciting flavours of classic elaichi, kulfi, rose milk and meets Paan", 50.0, R.drawable.kis));
        productList.add(new Product(9, "Candy Saga Choco Eclairs", "Chocolaty inside yummy outside", 349.0, R.drawable.eclairs));
        productList.add(new Product(10, "Royale Truffles", "Choco Royale Truffles English Toffee", 899.0, R.drawable.truff));
        productList.add(new Product(11, "Quality Street Tin Chocolate", "A variety of your favourite iconic individually wrapped sweets", 5539.0, R.drawable.tin));
        productList.add(new Product(12, "Haldiram Panchratan 200g ", "mixed flavour of sour and sweet rice flakes, potato sticks", 100.0, R.drawable.panch));
        productList.add(new Product(13, "Haldiram's Nagpur Farali Chiwda 200g", "Discover the ultimate Indian snacking experience with Haldiram's Palhari Chiwda!", 47.0, R.drawable.farali));
        productList.add(new Product(14, "Aakash Namkeen Tikha Mixture 900g", " Tikha Mixture", 280.0, R.drawable.kash));
        productList.add(new Product(15, "Haldirams - Ratlami Sev", "A delicious and crunchy snack made with chickpea flour, spices, and herbs", 50.0, R.drawable.ratlam));
        productList.add(new Product(1, "Parle-G Royale Biscuit 360g", "Crispy and crunchy snack", 60.0, R.drawable.parle));
        productList.add(new Product(1, "Krack Jack Biscuits 400g", "Sweet and salty cracker", 85.0, R.drawable.krack));
        productList.add(new Product(1, "Happy Choco Chip Happy Cookies, 396g", "Prefect to be enjoyed whenever feeling hungry or having sweet cravings", 104.0, R.drawable.happyy));
        productList.add(new Product(2, "Bourbon", "Chocolate-filled biscuits", 30.0, R.drawable.bourbon));
        productList.add(new Product(1, "Kurkure and Lay's Hangout Pack, 304g", "Crispy and crunchy snack", 1819.0, R.drawable.k));
        productList.add(new Product(1, "Rumbles", "Balaji Wafers Rumbles Pudina Twist Flavor", 40.0, R.drawable.rumbles));
        productList.add(new Product(1, "Lay Tangy", "Frito Lay Tangy Favorites Mix Variety Pack, 1 Ounce (Pack of 40)", 5124.93, R.drawable.tangy));
        // Add more products as needed
    }

    private void filterProducts(String query) {
        filteredList.clear();
        if (query.isEmpty()) {
            filteredList.addAll(productList);
        } else {
            for (Product product : productList) {
                if (product.getName().toLowerCase().contains(query.toLowerCase())) {
                    filteredList.add(product);
                }
            }
        }
        productAdapter.notifyDataSetChanged();
    }
}