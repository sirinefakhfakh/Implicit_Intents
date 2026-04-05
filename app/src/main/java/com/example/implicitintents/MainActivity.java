package com.example.implicitintents;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText mWebsiteEditText;
    private EditText mLocationEditText;
    private EditText mShareTextEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        mWebsiteEditText = findViewById(R.id.edit_website);
        mLocationEditText = findViewById(R.id.edit_location);
        mShareTextEditText = findViewById(R.id.edit_share);

        findViewById(R.id.btn_open_website).setOnClickListener(this::openWebsite);
        findViewById(R.id.btn_open_location).setOnClickListener(this::openLocation);
        findViewById(R.id.btn_share_text).setOnClickListener(this::shareText);
        findViewById(R.id.btn_open_camera).setOnClickListener(this::openCamera);
    }

    public void openWebsite(View view) {
        String url = mWebsiteEditText.getText().toString();
        if (url.isEmpty()) {
            mWebsiteEditText.setError(getString(R.string.error_empty_field));
            return;
        }
        Uri webpage = Uri.parse(url);
        Intent intent = new Intent(Intent.ACTION_VIEW, webpage);

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, R.string.uri_not_found, Toast.LENGTH_SHORT).show();
        }
    }

    public void openLocation(View view) {
        String loc = mLocationEditText.getText().toString();
        if (loc.isEmpty()) {
            mLocationEditText.setError(getString(R.string.error_empty_field));
            return;
        }
        Uri addressUri = Uri.parse("geo:0,0?q=" + loc);
        Intent intent = new Intent(Intent.ACTION_VIEW, addressUri);

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, R.string.uri_not_found, Toast.LENGTH_SHORT).show();
        }
    }

    public void shareText(View view) {
        String txt = mShareTextEditText.getText().toString();
        if (txt.isEmpty()) {
            mShareTextEditText.setError(getString(R.string.error_empty_field));
            return;
        }
        ShareCompat.IntentBuilder
                .from(this)
                .setType("text/plain")
                .setChooserTitle("Share this text with: ")
                .setText(txt)
                .startChooser();
    }

    public void openCamera(View view) {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, R.string.uri_not_found, Toast.LENGTH_SHORT).show();
        }
    }
}