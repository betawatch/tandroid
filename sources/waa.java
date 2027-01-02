// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class waa extends LinearLayout implements xue {
    public final ave a;
    public final x76 b;
    public final x76 c;
    public final e61 d;
    public final e61 e;

    public waa(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        setOrientation(1);
        int i = eve.A6;
        x76 a = wdi.a(context, 15.0f, i, true, aveVar);
        this.b = a;
        a.setGravity(17);
        addView(a, f2i.t(-1, -2, 55, 32, 20, 32, 0));
        x76 a2 = wdi.a(context, 13.0f, i, false, aveVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, f2i.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        e61 g = dja.g(24, aveVar, context, true);
        this.d = g;
        e61 g2 = dja.g(24, aveVar, context, true);
        this.e = g2;
        linearLayout.addView(g, f2i.q(0, 42, 1.0f, jq7.w1, 0, 0, 12, 0));
        linearLayout.addView(g2, f2i.q(0, 42, 1.0f, jq7.w1, 0, 0, 0, 0));
        addView(linearLayout, f2i.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.A6;
        ave aveVar = this.a;
        this.b.setTextColor(eve.u0(i, aveVar));
        this.c.setTextColor(eve.u0(i, aveVar));
    }
}
