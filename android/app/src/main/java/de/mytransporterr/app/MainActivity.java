package de.mytransporterr.app;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Android 15/16 enforces edge-to-edge. Keep remote pages and the
        // offline screen outside system bars, display cutouts and the keyboard.
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        View content = findViewById(android.R.id.content);
        content.setBackgroundColor(Color.rgb(48, 48, 48));
        ViewCompat.setOnApplyWindowInsetsListener(content, (view, windowInsets) -> {
            Insets safe = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars()
                | WindowInsetsCompat.Type.displayCutout()
                | WindowInsetsCompat.Type.ime());
            view.setPadding(safe.left, safe.top, safe.right, safe.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
        // The native shell owns the dark system-bar backdrop. Remote pages
        // may request dark icons via StatusBar; keep their contrast consistent.
        WindowInsetsControllerCompat bars =
            WindowCompat.getInsetsController(getWindow(), content);
        content.getViewTreeObserver().addOnPreDrawListener(() -> {
            if (bars.isAppearanceLightStatusBars()) {
                bars.setAppearanceLightStatusBars(false);
            }
            if (bars.isAppearanceLightNavigationBars()) {
                bars.setAppearanceLightNavigationBars(false);
            }
            return true;
        });
        bars.setAppearanceLightStatusBars(false);
        bars.setAppearanceLightNavigationBars(false);
        ViewCompat.requestApplyInsets(content);
    }
}
