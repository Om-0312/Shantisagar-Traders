package com.rakmo.shantisagartrader;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class My_ProfileFragment extends Fragment {
    private ImageView profileImage;
    private Button btnUploadPicture;
    private Button btnEditProfile;
    private Button btnChangePassword;
    private Button btnLogout;
    private Button btnSave;
    private EditText etName;
    private EditText etEmail;
    private EditText etPhone;
    private Uri imageUri;
    private ActivityResultLauncher<Intent> imagePickerLauncher;
    private SharedPreferences sharedPreferences;
    private boolean isEditMode = false; // Track edit mode

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Initialize the ActivityResultLauncher
        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        imageUri = result.getData().getData();
                        profileImage.setImageURI(imageUri);
                    } else {
                        Toast.makeText(getContext(), "Image not selected", Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my__profile, container, false);

        profileImage = view.findViewById(R.id.profileImage);
        btnUploadPicture = view.findViewById(R.id.btnUploadPicture);
        btnEditProfile = view.findViewById(R.id.btnEditProfile);
        btnChangePassword = view.findViewById(R.id.btnChangePassword);
        btnLogout = view.findViewById(R.id.btnLogout);
        btnSave = view.findViewById(R.id.btnSave);
        etName = view.findViewById(R.id.etName);
        etEmail = view.findViewById(R.id.etEmail);
        etPhone = view.findViewById(R.id.etPhone);

        // Initialize SharedPreferences
        sharedPreferences = requireActivity().getSharedPreferences("MyProfile", Activity.MODE_PRIVATE);

        // Load saved data
        loadProfileData();

        // Set initial state
        setEditMode(false);

        // Click to select an image
        btnUploadPicture.setOnClickListener(v -> openGallery());

        // Set click listeners for the buttons
        btnEditProfile.setOnClickListener(v -> {
            // Handle edit profile logic
            setEditMode(true);
        });

        btnChangePassword.setOnClickListener(v -> {
            // Handle change password logic
            Toast.makeText(getContext(), "Change Password clicked", Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            // Handle logout logic
            logout();
        });

        btnSave.setOnClickListener(v -> {
            // Save the data
            saveProfileData();
            setEditMode(false);
        });

        return view;
    }

    // Open Gallery
    private void openGallery() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        imagePickerLauncher.launch(Intent.createChooser(intent, "Select Picture"));
    }

    private void saveProfileData() {
        String name = etName.getText().toString();
        String email = etEmail.getText().toString();
        String phone = etPhone.getText().toString();

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("name", name);
        editor.putString("email", email);
        editor.putString("phone", phone);
        editor.apply();

        Toast.makeText(getContext(), "Profile data saved", Toast.LENGTH_SHORT).show();
    }

    private void loadProfileData() {
        String name = sharedPreferences.getString("name", "");
        String email = sharedPreferences.getString("email", "");
        String phone = sharedPreferences.getString("phone", "");

        etName.setText(name);
        etEmail.setText(email);
        etPhone.setText(phone);
    }

    private void setEditMode(boolean editMode) {
        isEditMode = editMode;
        etName.setEnabled(editMode);
        etEmail.setEnabled(editMode);
        etPhone.setEnabled(editMode);
        btnSave.setVisibility(editMode ? View.VISIBLE : View.GONE);
        btnUploadPicture.setVisibility(editMode ? View.VISIBLE : View.GONE);
    }

    private void logout() {
        // Clear any saved login data (e.g., SharedPreferences)
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        // Navigate to the login activity
        Intent intent = new Intent(getActivity(), LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Clear the back stack
        startActivity(intent);
    }
}