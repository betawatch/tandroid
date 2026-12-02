// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class we0 extends r76 {
    public final atb q;
    public final Paint r;
    public int s;

    public we0(bl1 bl1Var, atb atbVar) {
        super(bl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = atbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // r76
    public final void a() {
        super.a();
        this.s = yn2.f(0.3f, etb.v0(etb.d6, this.q), this.m);
    }
}
