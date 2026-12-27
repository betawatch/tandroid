// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xqb {
    public final dm8 a;
    public final go b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public xqb(fm8 fm8Var, dm8 dm8Var) {
        this.a = dm8Var;
        this.b = new go(fm8Var, 0L, 360L, c93.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(an.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(an.M(3.0f), 0.0f, an.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(oo6.M0(2131743930, null), textPaint, an.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
