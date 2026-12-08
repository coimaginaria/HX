package com.humanslatam.panel;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/** Abre el Panel del equipo en la app de Claude del teléfono (ya con sesión); si no puede, en el navegador. */
public class MainActivity extends Activity {
    private static final String PANEL_URL = "https://claude.ai/artifact/K5G3Dv62f5M3akbQrBbpNx";

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(PANEL_URL));
        i.addCategory(Intent.CATEGORY_BROWSABLE);
        i.setPackage("com.anthropic.claude");
        try {
            startActivity(i);
        } catch (ActivityNotFoundException e) {
            i.setPackage(null);
            startActivity(i);
        }
        finish();
    }
}
