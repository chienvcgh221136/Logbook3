package comp1786.lab1.logbook3;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    private EditText editTextName, editTextBirthDate, editTextEmail;
    private ImageView imageViewAvatar;
    private DatabaseHelper databaseHelper;
    private int selectedAvatarResId = R.drawable.ic_launcher_background;


    private final int[] avatarOptions = {
            R.drawable.avatar1,
            R.drawable.avatar2,
            R.drawable.avatar3,
            R.drawable.avatar4,
            R.drawable.avatar5
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        databaseHelper = new DatabaseHelper(this);
        editTextName = findViewById(R.id.editTextName);
        editTextBirthDate = findViewById(R.id.editTextBirthDate);
        editTextEmail = findViewById(R.id.editTextEmail);
        imageViewAvatar = findViewById(R.id.imageViewAvatar);
        Button buttonAddContact = findViewById(R.id.buttonAddContact);
        Button buttonViewContacts = findViewById(R.id.buttonViewContacts);
        Button buttonChooseAvatar = findViewById(R.id.buttonChooseAvatar);

        imageViewAvatar.setImageResource(selectedAvatarResId);

        // DatePicker cho Birth Date
        editTextBirthDate.setOnClickListener(v -> showDatePicker());

        // Choose Avatar button click listener
        buttonChooseAvatar.setOnClickListener(v -> showAvatarDialog());

        // Add Contact button click listener
        buttonAddContact.setOnClickListener(v -> addContact());

        // View Contacts button click listener
        buttonViewContacts.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ContactListActivity.class);
            startActivity(intent);
        });
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    String date = String.format("%02d/%02d/%d", selectedDay, selectedMonth + 1, selectedYear);
                    editTextBirthDate.setText(date);
                },
                year, month, day
        );
        datePickerDialog.show();
    }

    private void showAvatarDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Choose Avatar");

        final ImageView[] imageViews = new ImageView[avatarOptions.length];
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 40);

        for (int i = 0; i < avatarOptions.length; i++) {
            final int avatarResId = avatarOptions[i];
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(avatarResId);
            imageView.setPadding(10, 10, 10, 10);

            android.widget.LinearLayout.LayoutParams params =
                    new android.widget.LinearLayout.LayoutParams(300, 300);
            params.setMargins(0, 10, 0, 10);
            imageView.setLayoutParams(params);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);

            imageView.setOnClickListener(v -> {
                selectedAvatarResId = avatarResId;
                imageViewAvatar.setImageResource(selectedAvatarResId);
                Toast.makeText(this, "Avatar selected", Toast.LENGTH_SHORT).show();
            });

            layout.addView(imageView);
            imageViews[i] = imageView;
        }

        builder.setView(layout);
        builder.setPositiveButton("Done", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void addContact() {
        String name = editTextName.getText().toString().trim();
        String birthDate = editTextBirthDate.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();

        if (name.isEmpty() || birthDate.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Contact contact = new Contact(name, birthDate, email, selectedAvatarResId);
        long result = databaseHelper.addContact(contact);

        if (result != -1) {
            Toast.makeText(this, "Contact added successfully", Toast.LENGTH_SHORT).show();
            editTextName.setText("");
            editTextBirthDate.setText("");
            editTextEmail.setText("");
            selectedAvatarResId = R.drawable.ic_launcher_background;
            imageViewAvatar.setImageResource(selectedAvatarResId);
        } else {
            Toast.makeText(this, "Failed to add contact", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}