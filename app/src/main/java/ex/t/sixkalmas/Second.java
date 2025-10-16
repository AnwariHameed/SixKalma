package ex.t.sixkalmas;

import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class Second extends AppCompatActivity {
MediaPlayer player;
ImageView img;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        player=MediaPlayer.create(this, R.raw.secon);
        img=findViewById(R.id.img);

    }
    public void playPause(View view){
        if (player.isPlaying()){
            img.setImageResource(R.drawable.play);
            player.pause();
        }else{
            img.setImageResource(R.drawable.pau);
            player.start();
        }
    }
}