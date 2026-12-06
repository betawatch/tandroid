// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class wfb {
    public final bd8 a;
    public final zm b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public wfb(dd8 dd8Var, bd8 bd8Var) {
        this.a = bd8Var;
        this.b = new zm(dd8Var, 0L, 360L, n63.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(ul.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(ul.M(3.0f), 0.0f, ul.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(fg6.M0(2131744076, null), textPaint, ul.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
