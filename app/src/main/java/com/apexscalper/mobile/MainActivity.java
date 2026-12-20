package com.apexscalper.mobile;
import android.app.*;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
public class MainActivity extends Activity {
 final int gold=0xffd9b76d, muted=0xff9aaabd, bg=0xff0b1019, surface=0xff151e2b;
 LinearLayout shell,body,nav; int selected=0; String[] tabs={"Home","Trades","AI Engine","History","Settings"};
 int dp(int n){return Math.round(n*getResources().getDisplayMetrics().density);}
 TextView txt(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setPadding(0,dp(4),0,dp(4));return t;}
 GradientDrawable shape(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(dp(r));return d;}
 LinearLayout vertical(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
 LinearLayout card(LinearLayout parent){LinearLayout l=vertical();l.setBackground(shape(surface,18));l.setPadding(dp(16),dp(12),dp(16),dp(12));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,0,0,dp(10));parent.addView(l,p);return l;}
 void heading(String s){TextView t=txt(s,20,Color.WHITE);t.setTypeface(null,Typeface.BOLD);body.addView(t);}
 void metric(LinearLayout p,String title,String value){LinearLayout l=vertical();l.addView(txt(title,12,muted));TextView t=txt(value,22,Color.WHITE);t.setTypeface(null,Typeface.BOLD);l.addView(t);p.addView(l,new LinearLayout.LayoutParams(0,-2,1));}
 void note(String title,String desc){LinearLayout c=card(body);c.addView(txt(title,16,Color.WHITE));c.addView(txt(desc,13,muted));}
 void action(LinearLayout p,String label,int color,Runnable run){TextView b=txt(label,14,color==gold?bg:Color.WHITE);b.setGravity(Gravity.CENTER);b.setTypeface(null,Typeface.BOLD);b.setBackground(shape(color,12));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,dp(48));lp.setMargins(0,dp(4),0,dp(6));p.addView(b,lp);b.setOnClickListener(v->run.run());}
 void offline(){new AlertDialog.Builder(this).setTitle("MT5 disconnected").setMessage("No command sent. Connect a verified trading bridge first.").setPositiveButton("OK",null).show();}
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(bg);getWindow().setNavigationBarColor(bg);shell=vertical();shell.setBackgroundColor(bg);shell.setPadding(dp(16),dp(12),dp(16),dp(12));if(android.os.Build.VERSION.SDK_INT>=30){shell.setOnApplyWindowInsetsListener((v,i)->{android.graphics.Insets x=i.getInsets(WindowInsets.Type.systemBars());v.setPadding(dp(16)+x.left,dp(12)+x.top,dp(16)+x.right,dp(12)+x.bottom);return i;});}setContentView(shell);TextView logo=txt("⚡ APEX SCALPER",24,gold);logo.setTypeface(null,Typeface.BOLD);shell.addView(logo);shell.addView(txt("TURBO  •  OFFLINE",12,muted));ScrollView sc=new ScrollView(this);body=vertical();sc.addView(body);shell.addView(sc,new LinearLayout.LayoutParams(-1,0,1));nav=new LinearLayout(this);shell.addView(nav);render();}
 void render(){body.removeAllViews();nav.removeAllViews();for(int i=0;i<tabs.length;i++){final int j=i;TextView t=txt(tabs[i],11,i==selected?gold:muted);t.setGravity(Gravity.CENTER);t.setPadding(0,dp(14),0,dp(14));nav.addView(t,new LinearLayout.LayoutParams(0,-2,1));t.setOnClickListener(v->{selected=j;render();});}
 switch(selected){case 0: heading("Overview");LinearLayout c=card(body);c.addView(txt("Account equity",13,muted));c.addView(txt("—",36,Color.WHITE));c.addView(txt("Connect MT5 to view live equity",12,muted));LinearLayout r=new LinearLayout(this);metric(r,"Net profit","—");metric(r,"Open positions","—");c.addView(r);LinearLayout r2=new LinearLayout(this);metric(r2,"Win rate","—");metric(r2,"Floating P/L","—");c.addView(r2);note("Trading configuration","XAUUSD · 0.01 lot · 4 positions\nAdaptive target: $0.30–$1.00");action(body,"Start bot",gold,()->offline());action(body,"Pause bot",surface,()->offline());action(body,"Close all positions",0xff542832,()->offline());break;
 case 1:heading("Live trades");note("No live data","Connect MT5 to retrieve positions and execution status.");break;
 case 2:heading("AI Engine");note("Strategy status","Not connected. No live signal or confidence data.");note("Planned engine","Tick momentum · Trend filters · Liquidity analysis");break;
 case 3:heading("Trade history");note("No history available","Account history will appear after bridge integration.");break;
 case 4:heading("Settings");note("Turbo configuration","Maximum positions: 4\nLot size: 0.01\nAutomatic re-entry: planned");note("MT5 connection","Bridge integration pending. No credentials collected.");action(body,"Connection status",surface,()->offline());break;}
 }
}