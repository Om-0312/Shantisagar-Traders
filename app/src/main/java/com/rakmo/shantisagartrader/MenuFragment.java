package com.rakmo.shantisagartrader;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class MenuFragment extends Fragment {

    private ImageView ivShopImage;
    private TextView tvShopName;
    private TextView tvOwnerName;
    private TextView tvShopAddress;
    private TextView tvContactNumber;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_menu, container, false);

        // Get references to the views
        ivShopImage = view.findViewById(R.id.ivShopImage);
        tvShopName = view.findViewById(R.id.tvShopName);
        tvOwnerName = view.findViewById(R.id.tvOwnerName);
        tvShopAddress = view.findViewById(R.id.tvShopAddress);
        tvContactNumber = view.findViewById(R.id.tvContactNumber);

        // Set the shop details
        setShopDetails();

        // Set click listener for the shop address
        tvShopAddress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openMap();
            }
        });



        return view;
    }

    private void setShopDetails() {
        // Load the image (using a placeholder for now)
        ivShopImage.setImageResource(R.drawable.shopimgg);

        tvShopName.setText("Shop Name: Shantisagar Traders");
        tvOwnerName.setText("Owner Name: Rajendra Dhole");
        tvShopAddress.setText("Shop Address: Bhagwati Complex,\nShastri Chowk, Georai_431127");
        tvContactNumber.setText("Contact Number: 9421349472");
    }

    private void openMap() {
        // Get the shop address
        String address = tvShopAddress.getText().toString();

        // Create a Uri from the address
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(address));

        // Create an Intent to open the map
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps"); // Use Google Maps

        // Check if there's an app to handle the intent
        if (mapIntent.resolveActivity(getActivity().getPackageManager()) != null) {
            startActivity(mapIntent);
        } else {
            Toast.makeText(getActivity(), "No map app found", Toast.LENGTH_SHORT).show();
        }
    }


}