// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ydb {
    public final mb8 a;
    public final tm b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public ydb(ob8 ob8Var, mb8 mb8Var) {
        this.a = mb8Var;
        this.b = new tm(ob8Var, 0L, 360L, j63.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(ol.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(ol.M(3.0f), 0.0f, ol.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(pf6.M0(2131744120, null), textPaint, ol.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
