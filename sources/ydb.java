// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class ydb {
    public final mb8 a;
    public final um b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public ydb(ob8 ob8Var, mb8 mb8Var) {
        this.a = mb8Var;
        this.b = new um(ob8Var, 0L, 360L, k63.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(pl.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(pl.M(3.0f), 0.0f, pl.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(qf6.M0(2131744118, null), textPaint, pl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
