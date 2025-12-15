package com.example.dmcianappversion4;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

public class AboutActivity extends AppCompatActivity {

    private ImageButton menuButton;

    private Button contact;

    private Button location;

    private Button website;

    private Button instagram;

    private Button facebook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        menuButton=findViewById(R.id.menuButton);

        menuButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AboutActivity.this, NavigationActivity.class));
                finish();
            }
        });

        contact=findViewById(R.id.contact);

        contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent dailIntent = new Intent(android.content.Intent.ACTION_DIAL, Uri.parse("tel:0832-2268488"));
                startActivity(dailIntent);
            }
        });

        location=findViewById(R.id.location);

        location.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent mapIntent = new Intent();
                mapIntent.setAction(Intent.ACTION_VIEW);
                mapIntent.setData(Uri.parse("geo:HQWW+5V5, Gonguerem, Assagao, Mapusa, Goa 403507"));
                startActivity(mapIntent);
            }
        });

        website=findViewById(R.id.dmcwebsiteButton);
        website.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent browserIntent = new Intent(android.content.Intent.ACTION_VIEW,Uri.parse("http://www.dmscollege.ac.in/"));
                startActivity(browserIntent);
            }
        });

        instagram=findViewById(R.id.dmcinstabutton);
        instagram.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent browserIntent = new Intent(android.content.Intent.ACTION_VIEW,Uri.parse("https://instagram.com/being_dmcian?igshid=OGQ2MjdiOTE="));
                startActivity(browserIntent);
            }
        });

        facebook=findViewById(R.id.dmcfacebookButton);
        facebook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent browserIntent = new Intent(android.content.Intent.ACTION_VIEW,Uri.parse("https://www.facebook.com/pages/Dmc-College-Assagao/226969067469558?mibextid=RUbZ1f&ti=as"));
                startActivity(browserIntent);
            }
        });
    }
}