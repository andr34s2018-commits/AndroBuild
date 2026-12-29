package com.androbuild.app;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private static final int PICK_ZIP = 41;
    private TextView fileStatus;
    private EditText zipUrl;
    private int dp(float n) { return (int)(n * getResources().getDisplayMetrics().density + 0.5f); }
    private TextView label(String s, int size, int color) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); return t;
    }
    private Button button(String s) { Button b = new Button(this); b.setText(s); b.setAllCaps(false); return b; }
    private void gap(LinearLayout p, int h) { View v = new View(this); p.addView(v, new LinearLayout.LayoutParams(1, dp(h))); }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(12,18,34));
        getWindow().setNavigationBarColor(Color.rgb(12,18,34));
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.rgb(12,18,34));
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(24),dp(32),dp(24),dp(28));
        scroll.addView(page); setContentView(scroll);

        TextView brand = label("AndroBuild",30,Color.WHITE); brand.setTypeface(null,1); page.addView(brand);
        page.addView(label("Build Android projects from ZIP files",15,Color.LTGRAY));
        gap(page,26);
        TextView auth = label("ACCOUNT",12,0xff74adff); auth.setTypeface(null,1); page.addView(auth);
        gap(page,8);
        page.addView(label("OAuth is not connected yet. Configure a secure backend before enabling real sign-in.",14,Color.LTGRAY));
        gap(page,10);
        Button g=button("Continue with Google · Setup required"); g.setEnabled(false); page.addView(g);
        Button a=button("Continue with Apple · Setup required"); a.setEnabled(false); page.addView(a);
        Button m=button("Continue with Microsoft · Setup required"); m.setEnabled(false); page.addView(m);
        gap(page,26);
        TextView build=label("NEW BUILD",12,0xff74adff); build.setTypeface(null,1); page.addView(build);
        gap(page,8);
        page.addView(label("Choose an Android Gradle project ZIP. Use the GitHub Actions workflow to run the build.",14,Color.LTGRAY));
        gap(page,10);
        Button choose=button("Choose project ZIP"); page.addView(choose);
        fileStatus=label("No ZIP selected",13,Color.LTGRAY); page.addView(fileStatus);
        choose.setOnClickListener(v -> {
            Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT); i.setType("application/zip");
            i.addCategory(Intent.CATEGORY_OPENABLE); startActivityForResult(i,PICK_ZIP);
        });
        gap(page,16);
        page.addView(label("Public HTTPS ZIP URL (manual workflow)",13,Color.LTGRAY));
        zipUrl=new EditText(this); zipUrl.setSingleLine(true); zipUrl.setHint("https://example.com/project.zip");
        zipUrl.setHintTextColor(Color.GRAY); zipUrl.setTextColor(Color.WHITE); page.addView(zipUrl,new LinearLayout.LayoutParams(-1,dp(54)));
        gap(page,10);
        Button open=button("Open GitHub Actions"); page.addView(open);
        open.setOnClickListener(v -> {
            String u=zipUrl.getText().toString().trim();
            if (!u.isEmpty() && !u.startsWith("https://")) {
                Toast.makeText(this,"Please enter a valid HTTPS URL.",Toast.LENGTH_LONG).show(); return;
            }
            startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://github.com/andr34s2018-commits/AndroBuild/actions/workflows/build-apk.yml")));
        });
        gap(page,18);
        page.addView(label("APK output is provided by GitHub Actions as an artifact or GitHub Release. Direct ZIP upload, live build tracking, OAuth, and automatic Downloads saving require the secure backend and are not active in this MVP.",12,Color.LTGRAY));
    }
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data) {
        super.onActivityResult(requestCode,resultCode,data);
        if(requestCode==PICK_ZIP && resultCode==RESULT_OK && data!=null && data.getData()!=null) {
            Uri uri=data.getData();
            try { getContentResolver().takePersistableUriPermission(uri,Intent.FLAG_GRANT_READ_URI_PERMISSION); } catch(Exception ignored) {}
            fileStatus.setText("Selected: "+uri.getLastPathSegment());
        }
    }
}
