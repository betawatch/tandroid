// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yja extends LinearLayout implements tie {
    public final wie a;
    public final kd6 b;
    public final kd6 c;
    public final v61 d;
    public final v61 e;

    public yja(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        setOrientation(1);
        int i = aje.A6;
        kd6 a = c0i.a(context, 15.0f, i, true, wieVar);
        this.b = a;
        a.setGravity(17);
        addView(a, nqh.t(-1, -2, 55, 32, 20, 32, 0));
        kd6 a2 = c0i.a(context, 13.0f, i, false, wieVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, nqh.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        v61 h = emb.h(24, wieVar, context, true);
        this.d = h;
        v61 h2 = emb.h(24, wieVar, context, true);
        this.e = h2;
        linearLayout.addView(h, nqh.q(0, 42, 1.0f, yv7.w1, 0, 0, 12, 0));
        linearLayout.addView(h2, nqh.q(0, 42, 1.0f, yv7.w1, 0, 0, 0, 0));
        addView(linearLayout, nqh.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
    }

    @Override // tie
    public final void updateColors() {
        int i = aje.A6;
        wie wieVar = this.a;
        this.b.setTextColor(aje.u0(i, wieVar));
        this.c.setTextColor(aje.u0(i, wieVar));
    }
}
