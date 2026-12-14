package com.craftplay777.winxplauncher;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.provider.Settings;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
    final int BLUE=Color.rgb(35,91,190), DARK=Color.rgb(0,35,105), LIGHT=Color.rgb(80,145,235);
    LinearLayout desktop, taskbar;
    FrameLayout root;
    boolean startOpen=false;
    String[] names={"Mi PC","Bloc de notas","Calculadora","Paint","Papelera","Acerca de"};
    String[] emojis={"🖥️","📝","🧮","🎨","🗑️","ℹ️"};

    int dp(float n){return (int)(n*getResources().getDisplayMetrics().density+.5f);}
    GradientDrawable bg(int color,int stroke){GradientDrawable d=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{LIGHT,color});d.setCornerRadius(dp(5));d.setStroke(dp(1),stroke);return d;}
    TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.CENTER_VERTICAL);return t;}
    LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
    LinearLayout row(){LinearLayout l=new LinearLayout(this);l.setOrientation(0);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
    @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(DARK);getWindow().setNavigationBarColor(Color.rgb(0,20,75));buildDesktop();}
    void buildDesktop(){
        root=new FrameLayout(this);
        GradientDrawable wallpaper=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xff0878c9,0xff13a5d8,0xff00418e,0xff001d63});
        root.setBackground(wallpaper);
        desktop=column(); desktop.setPadding(dp(10),dp(12),dp(10),dp(8));
        String[] labels={"Mi PC","Bloc de notas","Paint","Papelera"};
        String[] icons={"🖥️","📝","🎨","🗑️"};
        for(int i=0;i<labels.length;i++){final String n=labels[i];LinearLayout item=column();item.setGravity(Gravity.CENTER);TextView em=text(icons[i],30,Color.WHITE);em.setGravity(Gravity.CENTER);TextView lab=text(labels[i],12,Color.WHITE);lab.setGravity(Gravity.CENTER);lab.setShadowLayer(2,1,1,Color.BLACK);item.addView(em);item.addView(lab);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(dp(76),dp(76));p.bottomMargin=dp(8);desktop.addView(item,p);item.setOnClickListener(v->openApp(n));}
        root.addView(desktop,new FrameLayout.LayoutParams(-1,-1));
        taskbar=row();taskbar.setPadding(dp(5),dp(4),dp(5),dp(4));taskbar.setBackground(bg(0xff174bb2,0xff8bb8ff));
        TextView start=text("⊞  Inicio",16,Color.WHITE);start.setTypeface(null,1);start.setGravity(Gravity.CENTER);start.setBackground(bg(0xff16852d,0xffa7e9a5));taskbar.addView(start,new LinearLayout.LayoutParams(dp(105),dp(38)));start.setOnClickListener(v->toggleStart());
        TextView spacer=text("",12,Color.WHITE);taskbar.addView(spacer,new LinearLayout.LayoutParams(0,1,1));
        TextView clock=text(new SimpleDateFormat("HH:mm",Locale.getDefault()).format(new Date()),13,Color.WHITE);clock.setGravity(Gravity.CENTER);taskbar.addView(clock,new LinearLayout.LayoutParams(dp(55),-1));
        FrameLayout.LayoutParams tp=new FrameLayout.LayoutParams(-1,dp(48),Gravity.BOTTOM);root.addView(taskbar,tp);
        setContentView(root);
    }
    void toggleStart(){
        if(startOpen){View old=root.findViewWithTag("startmenu");if(old!=null)root.removeView(old);startOpen=false;return;}
        LinearLayout menu=column();menu.setTag("startmenu");menu.setPadding(dp(8),dp(8),dp(8),dp(8));menu.setBackground(bg(0xffe8effb,0xff174bb2));
        TextView head=text("Windows XP · Usuario",17,Color.WHITE);head.setPadding(dp(10),dp(10),dp(10),dp(10));head.setBackground(bg(0xff1b55b8,0xffb7d4ff));menu.addView(head);
        for(String n:names){TextView b=text("  "+iconFor(n)+"   "+n,16,Color.BLACK);b.setPadding(dp(8),dp(9),dp(8),dp(9));menu.addView(b);b.setOnClickListener(v->{root.removeView(menu);startOpen=false;openApp(n);});}
        TextView power=text("⏻  Opciones de Android",14,Color.WHITE);power.setGravity(Gravity.CENTER);power.setPadding(4,dp(10),4,dp(10));power.setBackground(bg(0xff174bb2,0xffa7caff));menu.addView(power);power.setOnClickListener(v->{startOpen=false;root.removeView(menu);launchSettings();});
        FrameLayout.LayoutParams p=new FrameLayout.LayoutParams(dp(255),-2,Gravity.BOTTOM|Gravity.LEFT);p.bottomMargin=dp(48);root.addView(menu,p);startOpen=true;
    }
    String iconFor(String n){for(int i=0;i<names.length;i++)if(names[i].equals(n))return emojis[i];return "📁";}
    void openApp(String name){
        if(name.equals("Mi PC"))computer();
        else if(name.equals("Bloc de notas"))notepad();
        else if(name.equals("Calculadora"))calculator();
        else if(name.equals("Paint"))paint();
        else if(name.equals("Papelera"))recycle();
        else about();
    }
    void window(String title,View content){
        LinearLayout box=column();box.setPadding(dp(3),dp(3),dp(3),dp(3));box.setBackground(bg(0xffdce8f8,0xff0a347d));
        TextView bar=text("  "+title+"                         ✕",15,Color.WHITE);bar.setTypeface(null,1);bar.setPadding(dp(8),dp(9),dp(8),dp(9));bar.setBackground(bg(0xff1857b9,0xff8bbcff));bar.setOnClickListener(v->root.removeView(box));box.addView(bar);
        box.addView(content,new LinearLayout.LayoutParams(-1,0,1));
        FrameLayout.LayoutParams p=new FrameLayout.LayoutParams(-1,(int)(getResources().getDisplayMetrics().heightPixels*.70),Gravity.CENTER);p.setMargins(dp(12),dp(12),dp(12),dp(60));root.addView(box,p);
    }
    void computer(){
        LinearLayout c=column();c.setPadding(dp(12),dp(12),dp(12),dp(12));c.setBackgroundColor(0xfff5f7fb);
        String[] rows={"📂  Almacenamiento interno","⚙️  Ajustes de Android","📱  Información del dispositivo","🌐  Abrir navegador"};
        for(String s:rows){TextView t=text(s,16,Color.BLACK);t.setPadding(dp(8),dp(14),dp(8),dp(14));c.addView(t);t.setOnClickListener(v->{if(s.contains("Almacenamiento")){try{startActivity(new Intent(Intent.ACTION_VIEW).setDataAndType(Uri.parse("content://com.android.externalstorage.documents/root/primary"),"vnd.android.document/root").addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION));}catch(Exception e){launchSettings();}}else if(s.contains("Ajustes"))launchSettings();else if(s.contains("Información")){try{startActivity(new Intent(Settings.ACTION_DEVICE_INFO_SETTINGS));}catch(Exception e){launchSettings();}}else{try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://www.google.com")));}catch(Exception e){}}});}
        window("Mi PC",c);
    }
    void notepad(){
        LinearLayout c=column();c.setPadding(dp(8),dp(8),dp(8),dp(8));c.setBackgroundColor(Color.WHITE);
        EditText edit=new EditText(this);edit.setGravity(Gravity.TOP|Gravity.LEFT);edit.setTextSize(15);edit.setHint("Escribí aquí...\n\nTu texto se guarda en este dispositivo.");edit.setText(loadNote());c.addView(edit,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout actions=row();Button save=new Button(this);save.setText("Guardar");Button clear=new Button(this);clear.setText("Limpiar");actions.addView(save,new LinearLayout.LayoutParams(0,dp(48),1));actions.addView(clear,new LinearLayout.LayoutParams(0,dp(48),1));c.addView(actions);
        save.setOnClickListener(v->{getPreferences(0).edit().putString("note",edit.getText().toString()).apply();Toast.makeText(this,"Documento guardado",Toast.LENGTH_SHORT).show();});
        clear.setOnClickListener(v->edit.setText(""));window("Bloc de notas",c);
    }
    String loadNote(){return getPreferences(0).getString("note","");}
    void calculator(){
        LinearLayout c=column();c.setPadding(dp(8),dp(8),dp(8),dp(8));c.setBackgroundColor(0xffedf2fa);
        EditText display=new EditText(this);display.setTextSize(26);display.setGravity(Gravity.RIGHT);display.setSingleLine(true);display.setInputType( android.text.InputType.TYPE_CLASS_NUMBER|android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL|android.text.InputType.TYPE_NUMBER_FLAG_SIGNED);c.addView(display);
        String[][] keys={{"7","8","9","÷"},{"4","5","6","×"},{"1","2","3","−"},{"C","0",".","+","="}};
        for(String[] line:keys){LinearLayout r=row();for(String k:line){Button b=new Button(this);b.setText(k);r.addView(b,new LinearLayout.LayoutParams(0,dp(52),1));b.setOnClickListener(v->{String x=display.getText().toString();if(k.equals("C"))display.setText("");else if(k.equals("=")){try{display.setText(""+eval(x));}catch(Exception e){display.setText("Error");}}else display.append(k);});}c.addView(r);}
        window("Calculadora",c);
    }
    double eval(String s){
        s=s.replace("×","*").replace("÷","/").replace("−","-").replace(" ","");
        // Parser sencillo con prioridad de multiplicación/división.
        ArrayList<Double> nums=new ArrayList<>();ArrayList<Character> ops=new ArrayList<>();int start=0;
        for(int i=1;i<s.length();i++)if("+-*/".indexOf(s.charAt(i))>=0){if(s.charAt(i)=='-'&&"+-*/".indexOf(s.charAt(i-1))>=0)continue;nums.add(Double.parseDouble(s.substring(start,i)));ops.add(s.charAt(i));start=i;}
        nums.add(Double.parseDouble(s.substring(start)));
        for(int i=0;i<ops.size();){char o=ops.get(i);if(o=='*'||o=='/'){double a=nums.get(i),b=nums.get(i+1);if(o=='/'&&b==0)throw new ArithmeticException();nums.set(i,o=='*'?a*b:a/b);nums.remove(i+1);ops.remove(i);}else i++;}
        double result=nums.get(0);for(int i=0;i<ops.size();i++)result=ops.get(i)=='+'?result+nums.get(i+1):result-nums.get(i+1);return result;
    }
    void paint(){
        LinearLayout c=column();c.setPadding(dp(8),dp(8),dp(8),dp(8));c.setBackgroundColor(0xffeeeeee);
        DrawView draw=new DrawView(this);c.addView(draw,new LinearLayout.LayoutParams(-1,0,1));Button clear=new Button(this);clear.setText("Borrar dibujo");c.addView(clear);clear.setOnClickListener(v->draw.clear());window("Paint",c);
    }
    class DrawView extends View{
        Bitmap bitmap;Canvas canvas;Paint paint=new Paint(3);float px,py;
        DrawView(Context ctx){super(ctx);paint.setColor(Color.BLUE);paint.setStrokeWidth(dp(5));paint.setStrokeCap(Paint.Cap.ROUND);setBackgroundColor(Color.WHITE);}
        void ensure(){if(bitmap==null||bitmap.getWidth()!=getWidth()||bitmap.getHeight()!=getHeight()){bitmap=Bitmap.createBitmap(Math.max(1,getWidth()),Math.max(1,getHeight()),Bitmap.Config.ARGB_8888);canvas=new Canvas(bitmap);}}
        protected void onDraw(Canvas c){super.onDraw(c);ensure();c.drawBitmap(bitmap,0,0,null);}
        public boolean onTouchEvent(android.view.MotionEvent e){ensure();float x=e.getX(),y=e.getY();if(e.getAction()==0){px=x;py=y;return true;}if(e.getAction()==1||e.getAction()==2){canvas.drawLine(px,py,x,y,paint);px=x;py=y;invalidate();return true;}return true;}
        void clear(){ensure();canvas.drawColor(Color.WHITE);invalidate();}
    }
    void recycle(){LinearLayout c=column();c.setPadding(dp(14),dp(14),dp(14),dp(14));c.setBackgroundColor(Color.WHITE);TextView t=text("La Papelera está vacía.",17,Color.DKGRAY);c.addView(t);TextView sub=text("Los elementos eliminados de Android no se administran desde este launcher.",13,Color.GRAY);c.addView(sub);window("Papelera de reciclaje",c);}
    void about(){LinearLayout c=column();c.setPadding(dp(16),dp(16),dp(16),dp(16));c.setBackgroundColor(Color.WHITE);TextView t=text("Windows XP Launcher",22,BLUE);c.addView(t);c.addView(text("Una experiencia de escritorio inspirada en Windows XP.",15,Color.DKGRAY));c.addView(text("Versión 1.0 · Java · Android",13,Color.GRAY));c.addView(text("Este proyecto es una simulación visual; Android sigue siendo el sistema operativo real.",13,Color.DKGRAY));window("Acerca de",c);}
    void launchSettings(){try{startActivity(new Intent(Settings.ACTION_SETTINGS));}catch(Exception e){Toast.makeText(this,"No se pudieron abrir los ajustes",Toast.LENGTH_SHORT).show();}}
    @Override public void onBackPressed(){if(startOpen){toggleStart();return;}super.onBackPressed();}
}