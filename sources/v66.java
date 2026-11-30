// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class v66 {
    public final pk1 a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Path e;
    public final Path f;
    public final Path g;
    public ValueAnimator h;
    public ValueAnimator i;
    public int j;
    public final float[] k;
    public final float[] l;
    public int m;
    public boolean n;
    public float o;
    public final trb p;

    public v66(pk1 pk1Var, boolean z, trb trbVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        this.d = paint3;
        this.e = new Path();
        this.f = new Path();
        this.g = new Path();
        this.n = true;
        this.o = 1.0f;
        this.p = trbVar;
        this.a = pk1Var;
        paint2.setStrokeWidth(hl.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!pf0.B1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(pk1Var.h);
        paint.setStrokeWidth(hl.O(1.0f));
        paint.setStyle(style);
        paint.setColor(pk1Var.h);
        paint3.setStrokeWidth(hl.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(pk1Var.h);
        long[] jArr = pk1Var.a;
        int length = jArr.length;
        this.k = new float[z ? length << 3 : length << 2];
        int length2 = jArr.length;
        this.l = new float[z ? length2 << 3 : length2 << 2];
    }

    public void a() {
        int i;
        pk1 pk1Var = this.a;
        int i2 = pk1Var.g;
        trb trbVar = this.p;
        if (i2 < 0 || !xrb.d1(i2)) {
            i = fn2.h(xrb.v0(xrb.d6, trbVar)) < 0.5d ? pk1Var.i : pk1Var.h;
            this.m = i;
        } else {
            i = xrb.v0(pk1Var.g, trbVar);
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
