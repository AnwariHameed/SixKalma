package ex.t.sixkalmas;

import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class Last_page extends AppCompatActivity {
    MediaPlayer player;
    ImageView im;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_last_page);
        player = MediaPlayer.create(this, R.raw.six);
        im = findViewById(R.id.im);
    }

    public void pl(View view) {
        if (player.isPlaying()) {
            im.setImageResource(R.drawable.play);
            player.pause();

        } else {
            im.setImageResource(R.drawable.pau);
            player.start();

        }
    }
}