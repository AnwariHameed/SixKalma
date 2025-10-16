package ex.t.sixkalmas;

import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class Fourth extends AppCompatActivity {
ImageView imagFourth;
MediaPlayer player;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fourth);
        player=MediaPlayer.create(this, R.raw.four);
        imagFourth=findViewById(R.id.imagFourth);

    }
    public void fourthPlay(View view){
        if (player.isPlaying()){
            imagFourth.setImageResource(R.drawable.play);
            player.pause();
        }else{
            imagFourth.setImageResource(R.drawable.pau);
            player.start();
        }
    }
}