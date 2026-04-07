package com.carriehero.game;

import android.os.Bundle;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Main Android entry point.
 *
 * Phase 1: Skeleton placeholder.
 * Phase 2+: Will initialize the J2ME shim layer and launch the game engine
 * (rpg.RPGHeroEx equivalent) via GameSurfaceView.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Keep screen on while game is running
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        setContentView(R.layout.activity_main);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Phase 2: resume game loop (equivalent to MIDlet.startApp)
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Phase 2: pause game loop (equivalent to MIDlet.pauseApp)
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Phase 2: destroy game resources (equivalent to MIDlet.destroyApp)
    }
}
