package com.apexscalper.mobile;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.*;
public class MainActivity extends Activity {
 LinearLayout root; final int gold=0xffd9b76d, muted=0xffa0adbf;
 int dp(int n){return Math.round(n*getResources().getDisplayMetrics().density);}
 TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setPadding(0,dp(6),0,dp(6));return t;}
 void panel(String title,String body){LinearLayout p=new LinearLayout(this);p.setOrientation(1);p.setPadding(dp(16),dp(12),dp(16),dp(12));GradientDrawable bg=new GradientDrawable();bg.setColor(0xff151e2b);bg.setCornerRadius(dp(16));p.setBackground(bg);p.addView(text(title,14,muted));p.addView(text(body,20,Color.WHITE));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,0,0,dp(12));root.addView(p,lp);}
 void action(String label){Button b=new Button(this);b.setText(label);b.setOnClickListener(v->new android.app.AlertDialog.Builder(this).setTitle("Not connected").setMessage("A verified MT5 bridge is required. No trading command was sent.").setPositiveButton("OK",null).show());root.addView(b);}
 @Override public void onCreate(Bundle b){super.onCreate(b);ScrollView scroll=new ScrollView(this);scroll.setFillViewport(true);root=new LinearLayout(this);root.setOrientation(1);root.setPadding(dp(20),dp(48),dp(20),dp(32));root.setBackgroundColor(0xff0b1019);scroll.addView(root);setContentView(scroll);TextView heading=text("APEX SCALPER",30,gold);heading.setTypeface(null,Typeface.BOLD);root.addView(heading);root.addView(text("TURBO MODE  •  OFFLINE PREVIEW",13,muted));panel("Account equity","—");panel("Net profit / Open positions","—  /  —");panel("Proposed trading configuration","XAUUSD\n0.01 lot · 4 positions\nAdaptive target: $0.30–$1.00");panel("Connection","MT5 bridge not configured");action("Start bot");action("Pause bot");action("Close all positions");root.addView(text("No live account data. Controls cannot execute trades in this build.",14,muted));}
}