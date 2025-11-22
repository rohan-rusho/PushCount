package in.grounddevelopers.rtpsbihar;

import android.os.Bundle;
import android.view.View;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private AppCompatButton btnTapCount, btnCopyCount, btnShareCount, btnResetCount;
    private CardView resultCardPush;
    private TextView textPushResult;
    private int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnTapCount = findViewById(R.id.btnTapCount);
        btnCopyCount = findViewById(R.id.btnCopyCount);
        btnShareCount = findViewById(R.id.btnShareCount);
        btnResetCount = findViewById(R.id.btnResetCount);
        resultCardPush = findViewById(R.id.resultCardPush);
        textPushResult = findViewById(R.id.textPushResult);

        btnTapCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count++;
                btnTapCount.setText(String.valueOf(count));
                textPushResult.setText("Total Pushups: " + count);
                resultCardPush.setVisibility(View.VISIBLE);
            }
        });

        btnCopyCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyCountResult();
            }
        });

        btnShareCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareCountResult();
            }
        });

        btnResetCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetCountResult();
            }
        });
    }

    private void copyCountResult() {
        if (count == 0) {
            Toast.makeText(this, "Nothing to copy", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("PushCount Result", "Total Pushups: " + count);
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareCountResult() {
        if (count == 0) {
            Toast.makeText(this, "Nothing to share", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, "I did " + count + " pushups using PushCount!");
        startActivity(Intent.createChooser(shareIntent, "Share PushCount Result"));
    }

    private void resetCountResult() {
        count = 0;
        btnTapCount.setText("0");
        textPushResult.setText("Total Pushups: 0");
        resultCardPush.setVisibility(View.GONE);
    }
}