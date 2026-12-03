// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xva extends l86 {
    public final Paint q;
    public int r;
    public final rtb s;

    public xva(ol1 ol1Var, rtb rtbVar) {
        super(ol1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = rtbVar;
        this.c.setStrokeWidth(ol.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // l86
    public final void a() {
        super.a();
        this.r = lo2.f(0.3f, wtb.v0(wtb.d6, this.s), this.m);
    }
}
