// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vf0 extends hb6 {
    public final cyb q;
    public final Paint r;
    public int s;

    public vf0(zl1 zl1Var, cyb cybVar) {
        super(zl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = cybVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // hb6
    public final void a() {
        super.a();
        this.s = hp2.f(0.3f, gyb.u0(gyb.X5, this.q), this.m);
    }
}
