// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class v89 {
    public final bn2 a;
    public boolean b;
    public u89 c;
    public final sn d;
    public final sn e;
    public final sn f;
    public final sn[] g;
    public final sn[] h;
    public final Paint i;
    private final Path j;

    public v89(bn2 bn2Var) {
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-8697);
        paint.setStrokeWidth(nm.M(6.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(1.0804527E9f, 0.0f, nm.M(3.0f), nm.M(6.0f));
        this.j = new Path();
        this.a = bn2Var;
        i63 i63Var = i63.g;
        this.d = new sn(0.0f, bn2Var, 0L, 320L, i63Var);
        this.e = new sn(0.0f, bn2Var, 0L, 160L, i63Var);
        this.f = new sn(0.0f, bn2Var, 0L, 160L, i63Var);
        this.g = new sn[]{new sn(0.0f, bn2Var, 0L, 160L, i63Var), new sn(0.0f, bn2Var, 0L, 160L, i63Var), new sn(0.0f, bn2Var, 0L, 160L, i63Var), new sn(0.0f, bn2Var, 0L, 160L, i63Var)};
        this.h = new sn[]{new sn(0.0f, bn2Var, 0L, 160L, i63Var), new sn(0.0f, bn2Var, 0L, 160L, i63Var), new sn(0.0f, bn2Var, 0L, 160L, i63Var), new sn(0.0f, bn2Var, 0L, 160L, i63Var)};
    }

    public final void a(Canvas canvas, RectF rectF) {
        u89 u89Var = this.c;
        if (u89Var == null || u89Var.b.length <= 0) {
            return;
        }
        float e = this.d.e(this.b);
        int i = 0;
        float f = this.e.f(false, this.c.c);
        float width = (rectF.width() * f) + rectF.left;
        float f2 = this.f.f(false, this.c.d);
        float height = (rectF.height() * f2) + rectF.top;
        float V1 = nm.V1(0.5f, 1.1f, e);
        canvas.save();
        canvas.scale(V1, V1, width, height);
        if (e > 0.0f) {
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
                u89 u89Var2 = this.c;
                PointF[] pointFArr = u89Var2.b;
                PointF pointF = pointFArr[i3];
                PointF pointF2 = pointFArr[i2];
                PointF pointF3 = pointFArr[i5];
                float f3 = rectF.left;
                float f4 = e;
                sn[] snVarArr = this.g;
                float f5 = f;
                float width2 = (rectF.width() * (snVarArr[i3].f(false, pointF.x - u89Var2.c) + f5)) + f3;
                float f6 = rectF.top;
                sn[] snVarArr2 = this.h;
                float height2 = (rectF.height() * (snVarArr2[i3].f(false, pointF.y - this.c.d) + f2)) + f6;
                float width3 = (rectF.width() * (snVarArr[i2].f(false, pointF2.x - this.c.c) + f5)) + rectF.left;
                float height3 = (rectF.height() * (snVarArr2[i2].f(false, pointF2.y - this.c.d) + f2)) + rectF.top;
                float width4 = (rectF.width() * (snVarArr[i5].f(false, pointF3.x - this.c.c) + f5)) + rectF.left;
                float height4 = (rectF.height() * (snVarArr2[i5].f(false, pointF3.y - this.c.d) + f2)) + rectF.top;
                this.j.moveTo(((width2 - width3) * 0.18f) + width3, ((height2 - height3) * 0.18f) + height3);
                this.j.lineTo(width3, height3);
                this.j.lineTo(((width4 - width3) * 0.18f) + width3, ((height4 - height3) * 0.18f) + height3);
                i = 0;
                i2 = i4;
                e = f4;
                f = f5;
            }
            int i6 = (int) (e * 255.0f);
            Paint paint = this.i;
            paint.setAlpha(i6);
            canvas.drawPath(this.j, paint);
        }
        canvas.restore();
    }

    public final void b(u89 u89Var) {
        if (u89Var != null) {
            this.c = u89Var;
            float f = u89Var.d;
            float f2 = u89Var.c;
            PointF[] pointFArr = u89Var.b;
            if (!this.b) {
                this.e.f(true, f2);
                this.f.f(true, f);
                for (int i = 0; i < Math.min(4, pointFArr.length); i++) {
                    this.g[i].f(true, pointFArr[i].x - f2);
                    this.h[i].f(true, pointFArr[i].y - f);
                }
            }
        }
        this.b = u89Var != null;
        this.a.run();
    }
}
