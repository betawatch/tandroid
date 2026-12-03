// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class w39 {
    public final xm2 a;
    public boolean b;
    public v39 c;
    public final tm d;
    public final tm e;
    public final tm f;
    public final tm[] g;
    public final tm[] h;
    public final Paint i;
    private final Path j;

    public w39(xm2 xm2Var) {
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-8697);
        paint.setStrokeWidth(ol.M(6.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(1.0804527E9f, 0.0f, ol.M(3.0f), ol.M(6.0f));
        this.j = new Path();
        this.a = xm2Var;
        j63 j63Var = j63.g;
        this.d = new tm(0.0f, xm2Var, 0L, 320L, j63Var);
        this.e = new tm(0.0f, xm2Var, 0L, 160L, j63Var);
        this.f = new tm(0.0f, xm2Var, 0L, 160L, j63Var);
        this.g = new tm[]{new tm(0.0f, xm2Var, 0L, 160L, j63Var), new tm(0.0f, xm2Var, 0L, 160L, j63Var), new tm(0.0f, xm2Var, 0L, 160L, j63Var), new tm(0.0f, xm2Var, 0L, 160L, j63Var)};
        this.h = new tm[]{new tm(0.0f, xm2Var, 0L, 160L, j63Var), new tm(0.0f, xm2Var, 0L, 160L, j63Var), new tm(0.0f, xm2Var, 0L, 160L, j63Var), new tm(0.0f, xm2Var, 0L, 160L, j63Var)};
    }

    public final void a(Canvas canvas, RectF rectF) {
        v39 v39Var = this.c;
        if (v39Var == null || v39Var.b.length <= 0) {
            return;
        }
        float d = this.d.d(this.b);
        int i = 0;
        float e = this.e.e(false, this.c.c);
        float width = (rectF.width() * e) + rectF.left;
        float e2 = this.f.e(false, this.c.d);
        float height = (rectF.height() * e2) + rectF.top;
        float S1 = ol.S1(0.5f, 1.1f, d);
        canvas.save();
        canvas.scale(S1, S1, width, height);
        if (d > 0.0f) {
            this.j.rewind();
            int min = Math.min(4, this.c.b.length);
            int i2 = 0;
            while (i2 < min) {
                int i3 = i2 - 1;
                if (i3 < 0) {
                    i3 = min - 1;
                }
                int i4 = i2 + 1;
                int i5 = i4 >= min ? i : i4;
                v39 v39Var2 = this.c;
                PointF[] pointFArr = v39Var2.b;
                PointF pointF = pointFArr[i3];
                PointF pointF2 = pointFArr[i2];
                PointF pointF3 = pointFArr[i5];
                float f = rectF.left;
                float f2 = d;
                tm[] tmVarArr = this.g;
                float f3 = e;
                float width2 = (rectF.width() * (tmVarArr[i3].e(false, pointF.x - v39Var2.c) + f3)) + f;
                float f4 = rectF.top;
                tm[] tmVarArr2 = this.h;
                float height2 = (rectF.height() * (tmVarArr2[i3].e(false, pointF.y - this.c.d) + e2)) + f4;
                float width3 = (rectF.width() * (tmVarArr[i2].e(false, pointF2.x - this.c.c) + f3)) + rectF.left;
                float height3 = (rectF.height() * (tmVarArr2[i2].e(false, pointF2.y - this.c.d) + e2)) + rectF.top;
                float width4 = (rectF.width() * (tmVarArr[i5].e(false, pointF3.x - this.c.c) + f3)) + rectF.left;
                float height4 = (rectF.height() * (tmVarArr2[i5].e(false, pointF3.y - this.c.d) + e2)) + rectF.top;
                this.j.moveTo(((width2 - width3) * 0.18f) + width3, ((height2 - height3) * 0.18f) + height3);
                this.j.lineTo(width3, height3);
                this.j.lineTo(((width4 - width3) * 0.18f) + width3, ((height4 - height3) * 0.18f) + height3);
                i = 0;
                i2 = i4;
                d = f2;
                e = f3;
            }
            int i6 = (int) (d * 255.0f);
            Paint paint = this.i;
            paint.setAlpha(i6);
            canvas.drawPath(this.j, paint);
        }
        canvas.restore();
    }

    public final void b(v39 v39Var) {
        if (v39Var != null) {
            this.c = v39Var;
            float f = v39Var.d;
            float f2 = v39Var.c;
            PointF[] pointFArr = v39Var.b;
            if (!this.b) {
                this.e.e(true, f2);
                this.f.e(true, f);
                for (int i = 0; i < Math.min(4, pointFArr.length); i++) {
                    this.g[i].e(true, pointFArr[i].x - f2);
                    this.h[i].e(true, pointFArr[i].y - f);
                }
            }
        }
        this.b = v39Var != null;
        this.a.run();
    }
}
