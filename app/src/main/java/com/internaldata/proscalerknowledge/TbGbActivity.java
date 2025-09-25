package com.internaldata.proscalerknowledge;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class TbGbActivity extends AppCompatActivity {
    private EditText inputValue;
    private Spinner spinnerDirection;
    private Button btnConvert, btnCopyResult, btnShareResult;
    private TextView tvResult;
    private LinearLayout layoutCopyShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tb_gb);

        inputValue = findViewById(R.id.inputValue);
        spinnerDirection = findViewById(R.id.spinnerDirection);
        btnConvert = findViewById(R.id.btnConvert);
        btnCopyResult = findViewById(R.id.btnCopyResult);
        btnShareResult = findViewById(R.id.btnShareResult);
        tvResult = findViewById(R.id.tvResult);
        layoutCopyShare = findViewById(R.id.layoutCopyShare);

        // Spinner setup with custom white text
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.spinner_item_white,
                new String[]{"TB → GB", "GB → TB"}
        );
        adapter.setDropDownViewResource(R.layout.spinner_item_white);
        spinnerDirection.setAdapter(adapter);

        // Hide Copy/Share initially
        layoutCopyShare.setVisibility(LinearLayout.GONE);

        btnConvert.setOnClickListener(v -> {
            String input = inputValue.getText().toString().trim();
            if (TextUtils.isEmpty(input)) {
                tvResult.setText("Enter a value");
                layoutCopyShare.setVisibility(LinearLayout.GONE);
                return;
            }
            try {
                double val = Double.parseDouble(input);
                int dir = spinnerDirection.getSelectedItemPosition();
                String result;
                if (dir == 0) {
                    result = val + " TB = " + (val * 1024) + " GB";
                } else {
                    result = val + " GB = " + (val / 1024) + " TB";
                }
                tvResult.setText(result);
                layoutCopyShare.setVisibility(LinearLayout.VISIBLE);
            } catch (NumberFormatException e) {
                tvResult.setText("Invalid number");
                layoutCopyShare.setVisibility(LinearLayout.GONE);
            }
        });

        btnCopyResult.setOnClickListener(v -> {
            String text = tvResult.getText().toString();
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Conversion Result", text);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied to clipboard", Toast.LENGTH_SHORT).show();
        });

        btnShareResult.setOnClickListener(v -> {
            String text = tvResult.getText().toString();
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, text);
            startActivity(Intent.createChooser(shareIntent, "Share result via"));
        });
    }
}