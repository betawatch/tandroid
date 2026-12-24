// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vf0 extends tb6 {
    public final k0c q;
    public final Paint r;
    public int s;

    public vf0(wl1 wl1Var, k0c k0cVar) {
        super(wl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = k0cVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // tb6
    public final void a() {
        super.a();
        this.s = fp2.f(0.3f, p0c.u0(p0c.X5, this.q), this.m);
    }
}
