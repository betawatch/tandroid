// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class yva extends m86 {
    public final Paint q;
    public int r;
    public final stb s;

    public yva(ol1 ol1Var, stb stbVar) {
        super(ol1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = stbVar;
        this.c.setStrokeWidth(ol.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override // m86
    public final void a() {
        super.a();
        this.r = lo2.f(0.3f, xtb.v0(xtb.d6, this.s), this.m);
    }
}
