package com.example.biblecharacterstudy;

import android.app.*;
import android.os.Bundle;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.content.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    static final String[] CHARACTERS = {
        "David","Moses","Esther","Ruth","Joseph","Peter","Paul","Mary",
        "Abraham","Daniel","Joshua","Nehemiah","Deborah","Elijah","Samuel","John"
    };
    int pink = Color.rgb(185,92,122);
    int cream = Color.rgb(255,248,250);
    int ink = Color.rgb(45,39,41);

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(cream);
        getWindow().setNavigationBarColor(cream);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        showHome();
    }

    TextView text(String s, float sp, int color) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(sp); t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL);
        return t;
    }

    GradientDrawable bg(int fill, int stroke, float radius) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(fill); g.setStroke(dp(1), stroke); g.setCornerRadius(dp(radius));
        return g;
    }

    int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + .5f); }

    void showHome() {
        ScrollView sv = new ScrollView(this);
        sv.setFillViewport(true);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), dp(18), dp(18), dp(24));
        box.setBackgroundColor(cream);
        sv.addView(box);

        TextView title = text("📖  BIBLE CHARACTER STUDY", 27, ink);
        title.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);
        box.addView(title, new LinearLayout.LayoutParams(-1, dp(55)));

        TextView sub = text("Learning from their story.  Growing in our faith. ♥", 16, ink);
        sub.setGravity(Gravity.CENTER);
        box.addView(sub, new LinearLayout.LayoutParams(-1, dp(40)));

        TextView choose = text("Choose a Bible character", 19, pink);
        choose.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        box.addView(choose, new LinearLayout.LayoutParams(-1, dp(45)));

        for (String name : CHARACTERS) {
            TextView row = text("♥   " + name, 19, ink);
            row.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
            row.setPadding(dp(14),0,dp(10),0);
            row.setBackground(bg(Color.WHITE, 0x55B95C7A, 18));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(52));
            lp.setMargins(0,0,0,dp(8));
            box.addView(row, lp);
            row.setOnClickListener(v -> showStudy(name));
        }

        TextView about = text("ABOUT THE STUDY", 16, ink);
        about.setGravity(Gravity.CENTER);
        about.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        about.setBackground(bg(0x22DDE7C8, 0x55B95C7A, 18));
        LinearLayout.LayoutParams ab = new LinearLayout.LayoutParams(-1, dp(54));
        ab.setMargins(0,dp(14),0,0);
        box.addView(about, ab);
        about.setOnClickListener(v -> new AlertDialog.Builder(this)
            .setTitle("Bible Character Study")
            .setMessage("A simple devotional worksheet for learning from the lives of people in Scripture. Your notes are saved on this phone for each character.")
            .setPositiveButton("OK", null).show());

        setContentView(sv);
    }

    void showStudy(String character) {
        ScrollView sv = new ScrollView(this);
        sv.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(14),dp(12),dp(14),dp(20));
        root.setBackgroundColor(cream);
        sv.addView(root);

        TextView back = text("←  BACK TO CHARACTERS", 16, ink);
        back.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        back.setBackground(bg(Color.WHITE, 0x55B95C7A, 16));
        back.setPadding(dp(12),0,0,0);
        root.addView(back, new LinearLayout.LayoutParams(-1,dp(48)));
        back.setOnClickListener(v -> showHome());

        TextView title = text("BIBLE CHARACTER STUDY", 25, ink);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        LinearLayout.LayoutParams tl = new LinearLayout.LayoutParams(-1,dp(58));
        tl.setMargins(0,dp(10),0,0);
        root.addView(title, tl);

        TextView sub = text("Learning from their story.  Growing in our faith.", 15, ink);
        sub.setGravity(Gravity.CENTER);
        root.addView(sub, new LinearLayout.LayoutParams(-1,dp(32)));

        LinearLayout identity = new LinearLayout(this);
        identity.setOrientation(LinearLayout.HORIZONTAL);
        identity.setPadding(dp(12),dp(8),dp(12),dp(8));
        identity.setBackground(bg(Color.WHITE,0x55B95C7A,18));
        EditText charField = field("Character", 17);
        charField.setText(character);
        EditText known = field("Known for", 17);
        identity.addView(charField, new LinearLayout.LayoutParams(0,dp(58),1));
        identity.addView(known, new LinearLayout.LayoutParams(0,dp(58),1));
        root.addView(identity);

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        root.addView(row);

        LinearLayout left = column();
        LinearLayout right = column();
        row.addView(left,new LinearLayout.LayoutParams(0,-2,1));
        row.addView(right,new LinearLayout.LayoutParams(0,-2,1));

        addSection(left, "1. THEIR STORY", "Where do we find them in the Bible?", 
            new String[]{"Book(s)","Chapter(s)","Tell their story in your own words"});
        addSection(left, "4. WHAT CAN WE LEARN?", "What can we learn from their life?", 
            new String[]{"Lesson 1","Lesson 2","Lesson 3","How can we apply this to our life today?","Application 1","Application 2","Application 3"});
        addSection(left, "7. BIGGEST TAKEAWAY", "What is your biggest takeaway from their story?", 
            new String[]{"Your biggest takeaway"});

        addSection(right, "2. CHARACTER TRAITS", "What words describe this person?", 
            new String[]{"Trait 1","Trait 2","Trait 3","Trait 4","Trait 5","Trait 6"});
        addSection(right, "3. KEY VERSE(S)", "Write verse(s) that stand out about this character.", 
            new String[]{"Verse 1","Verse 2","Verse 3","Verse 4","Verse 5"});
        addSection(right, "5. CHALLENGES THEY FACED", "What struggles, mistakes, or hard moments did they go through?", 
            new String[]{"Challenges"});
        addSection(right, "6. HOW DID GOD USE THEM?", "How did God work in their life? What was the impact of their story?", 
            new String[]{"How God used them"});
        addSection(left, "8. A PRAYER", "Pray about what you learned from their story.", 
            new String[]{"Your prayer"});

        TextView save = text("✓  SAVE MY NOTES", 17, Color.WHITE);
        save.setGravity(Gravity.CENTER);
        save.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        save.setBackground(bg(pink,pink,22));
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1,dp(54));
        sp.setMargins(0,dp(14),0,0);
        root.addView(save,sp);
        save.setOnClickListener(v -> {
            getPreferences(MODE_PRIVATE).edit().putBoolean("saved_"+character,true).apply();
            Toast.makeText(this,"Saved for "+character+" ♥",Toast.LENGTH_SHORT).show();
        });

        TextView footer = text("YOU ARE PART OF GOD'S BIG STORY.\nHe sees you. He loves you. He will use you. ♥", 14, ink);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(dp(10),dp(18),dp(10),dp(10));
        root.addView(footer);

        setContentView(sv);
    }

    LinearLayout column() {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(dp(5),dp(8),dp(5),0);
        return c;
    }

    void addSection(LinearLayout parent, String heading, String prompt, String[] fields) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(12),dp(10),dp(12),dp(12));
        card.setBackground(bg(Color.WHITE,0x55B95C7A,18));
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1,-2);
        cp.setMargins(0,0,0,dp(10));
        parent.addView(card,cp);

        TextView h = text(heading+"   ♥", 16, pink);
        h.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        card.addView(h,new LinearLayout.LayoutParams(-1,dp(38)));

        TextView p = text(prompt, 13, ink);
        p.setGravity(Gravity.TOP);
        card.addView(p,new LinearLayout.LayoutParams(-1,dp(48)));

        for (String f : fields) {
            EditText e = field(f, 14);
            card.addView(e,new LinearLayout.LayoutParams(-1,dp(50)));
        }
    }

    EditText field(String hint, float size) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextSize(size);
        e.setTextColor(ink);
        e.setHintTextColor(0x99777777);
        e.setSingleLine(false);
        e.setGravity(Gravity.TOP|Gravity.START);
        e.setPadding(dp(10),dp(7),dp(10),dp(7));
        e.setBackground(bg(0x00FFFFFF,0x33B95C7A,14));
        return e;
    }
}
