package ex.t.sixkalmas;

import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class awalkalma extends AppCompatActivity {
MediaPlayer player;
ImageView image;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_awalkalma);
        player=MediaPlayer.create(this,R.raw.first);
        image=findViewById(R.id.image);
    }

    public void pause(View view){
        if (player.isPlaying()){
            player.pause();
            image.setImageResource(R.drawable.pl);
        }else {
            image.setImageResource(R.drawable.pau);

            player.start();
        }

    }
}