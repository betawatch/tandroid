// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class x56 {
    public final dl1 a;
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
    public final ave p;

    public x56(dl1 dl1Var, boolean z, ave aveVar) {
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
        this.p = aveVar;
        this.a = dl1Var;
        paint2.setStrokeWidth(pm.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!gh0.E1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(dl1Var.h);
        paint.setStrokeWidth(pm.O(1.0f));
        paint.setStyle(style);
        paint.setColor(dl1Var.h);
        paint3.setStrokeWidth(pm.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(dl1Var.h);
        long[] jArr = dl1Var.a;
        int length = jArr.length;
        this.k = new float[z ? length << 3 : length << 2];
        int length2 = jArr.length;
        this.l = new float[z ? length2 << 3 : length2 << 2];
    }

    public void a() {
        int i;
        dl1 dl1Var = this.a;
        int i2 = dl1Var.g;
        ave aveVar = this.p;
        if (i2 < 0 || !eve.e1(i2)) {
            i = im2.h(eve.u0(eve.X5, aveVar)) < 0.5d ? dl1Var.i : dl1Var.h;
            this.m = i;
        } else {
            i = eve.u0(dl1Var.g, aveVar);
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
