// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wrb {
    public final dn8 a;
    public final go b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public wrb(fn8 fn8Var, dn8 dn8Var) {
        this.a = dn8Var;
        this.b = new go(fn8Var, 0L, 360L, d93.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(an.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(an.M(3.0f), 0.0f, an.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(qo6.M0(2131743930, null), textPaint, an.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
