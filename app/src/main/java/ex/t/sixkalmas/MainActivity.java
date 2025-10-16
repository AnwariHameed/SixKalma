package ex.t.sixkalmas;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {
ImageView firstImage, secondImage, third, fourthImage, fivee, sixth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
             firstImage=findViewById(R.id.firstImage);
             secondImage=findViewById(R.id.secondImage);
             third=findViewById(R.id.third);
             fivee=findViewById(R.id.fivee);
             sixth=findViewById(R.id.sixth);
             sixth.setOnClickListener(new View.OnClickListener() {
                 @Override
                 public void onClick(View v) {
                   Intent intent=new Intent(MainActivity.this, Last_page.class);
                   startActivity(intent);
                 }
             });
             fivee.setOnClickListener(new View.OnClickListener() {
                 @Override
                 public void onClick(View v) {
                     Intent intent=new Intent(MainActivity. this, Fiffth.class);
                     startActivity(intent);
                 }
             });
             fourthImage=findViewById(R.id.fourthImage);
             fourthImage.setOnClickListener(new View.OnClickListener() {
                 @Override
                 public void onClick(View v) {
                     Intent intent=new Intent(MainActivity.this, Fourth.class);
                     startActivity(intent);
                 }
             });
             third.setOnClickListener(new View.OnClickListener() {
                 @Override
                 public void onClick(View v) {
                     Intent intent=new Intent(MainActivity.this, Third.class);
                     startActivity(intent);
                 }
             });
             secondImage.setOnClickListener(new View.OnClickListener() {
                 @Override
                 public void onClick(View v) {
                     Intent intent=new Intent(MainActivity.this, Second.class);
                     startActivity(intent);
                 }
             });
           firstImage.setOnClickListener(new View.OnClickListener() {
               @Override
               public void onClick(View v) {
                   Intent intent=new Intent(MainActivity.this, awalkalma.class);
                   startActivity(intent);
               }
           });
    }


}