// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class xdb {
    public final lb8 a;
    public final tm b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public xdb(nb8 nb8Var, lb8 lb8Var) {
        this.a = lb8Var;
        this.b = new tm(nb8Var, 0L, 360L, j63.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(ol.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(ol.M(3.0f), 0.0f, ol.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(of6.M0(2131744120, null), textPaint, ol.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
