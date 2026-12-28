// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yxf implements pyf {
    public final qy2 a;
    public final String b;
    public final lyf c;
    public final wie d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public qyf h;
    public int n;
    public boolean r;

    public yxf(qy2 qy2Var, int i, frb frbVar, wie wieVar) {
        this.a = qy2Var;
        this.d = wieVar;
        String w = fyf.w(i, frbVar);
        this.b = w;
        this.c = fyf.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        lyf lyfVar = this.c;
        if (lyfVar == null || (i = this.n) <= 0) {
            return;
        }
        int min = Math.min(fyf.c(this.b, lyfVar, i), nm.M(320.0f));
        float M = nm.M(fna.U0);
        canvas.save();
        canvas.translate(f, f2);
        this.f.rewind();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, this.n, min);
        this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.f);
        int u0 = aje.u0(aje.lb, this.d) | (-16777216);
        Paint paint = this.e;
        paint.setColor(u0);
        canvas.drawRect(rectF, paint);
        qyf qyfVar = this.h;
        if (qyfVar != null && qyfVar.c(canvas, this.n)) {
            this.a.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // pyf
    public final void d() {
        this.a.invalidate();
    }

    public final void e(int i) {
        lyf lyfVar = this.c;
        if (lyfVar == null || i <= 0) {
            return;
        }
        this.n = i;
        lyfVar.m(i);
        if (this.r) {
            return;
        }
        this.r = true;
        lyfVar.k(wyf.a(this.d, true));
        qyf qyfVar = this.h;
        if (qyfVar == null) {
            qyfVar = new qyf(this, nm.p);
            this.h = qyfVar;
        }
        qyfVar.b(lyfVar);
        this.h.q(true);
        fyf.u(lyfVar);
    }

    @Override // pyf
    public final void h() {
        qy2 qy2Var = this.a;
        qy2Var.requestLayout();
        qy2Var.invalidate();
    }

    @Override // pyf
    public final void c() {
    }

    @Override // pyf
    public final void b(boolean z) {
    }

    @Override // pyf
    public final void setCursor(String str) {
    }
}
