package com.rakmo.shantisagartrader;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class HomeFragment extends Fragment {

    private RecyclerView productsRecyclerView;
    private ProductAdapter productAdapter;
    private List<Product> productList;

    private ViewPager2 imageSlider;
    private List<Integer> imageList;
    private ImageSliderAdapter imageSliderAdapter;
    private Timer sliderTimer;

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Set up RecyclerView for products
        productsRecyclerView = view.findViewById(R.id.productsRecyclerView);
        productsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Adding sample products
        productList = new ArrayList<>();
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
        productAdapter = new ProductAdapter(getContext(), productList);
        productsRecyclerView.setAdapter(productAdapter);

        // Set up Image Slider
        imageSlider = view.findViewById(R.id.imageSlider);
        imageList = new ArrayList<>();
        imageList.add(R.drawable.cadbury);
        imageList.add(R.drawable.toffee);
        imageList.add(R.drawable.wafers);
        imageList.add(R.drawable.biscuits);
        imageList.add(R.drawable.namkeen);
        imageList.add(R.drawable.slider_image1);
        imageList.add(R.drawable.shopimgg);

        imageSliderAdapter = new ImageSliderAdapter(imageList);
        imageSlider.setAdapter(imageSliderAdapter);

        startImageSlider();

        return view;
    }

    private void startImageSlider() {
        final Handler handler = new Handler();
        sliderTimer = new Timer();
        sliderTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                handler.post(() -> {
                    int currentItem = imageSlider.getCurrentItem();
                    int nextItem = (currentItem + 1) % imageList.size();
                    imageSlider.setCurrentItem(nextItem, true);
                });
            }
        }, 3000, 3000); // Auto-slide every 3 seconds
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (sliderTimer != null) {
            sliderTimer.cancel();
        }
    }
}
