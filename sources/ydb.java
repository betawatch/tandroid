// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
