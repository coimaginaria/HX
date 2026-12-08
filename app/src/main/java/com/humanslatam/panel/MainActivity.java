package com.humanslatam.panel;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsIntent;

/** Abre el Panel del equipo en el Chrome del teléfono (Custom Tab), donde el PM ya entra con su enlace. */
public class MainActivity extends Activity {
    private static final String PANEL_URL = "https://claude.ai/artifact/K5G3Dv62f5M3akbQrBbpNx";

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        CustomTabColorSchemeParams colors = new CustomTabColorSchemeParams.Builder()
            .setToolbarColor(0xFF231F1B).build();
        CustomTabsIntent tab = new CustomTabsIntent.Builder()
            .setDefaultColorSchemeParams(colors)
            .setShowTitle(true)
            .build();
        tab.launchUrl(this, Uri.parse(PANEL_URL));
        finish();
    }
}
