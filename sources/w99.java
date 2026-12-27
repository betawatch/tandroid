// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w99 implements wa5, fo0, fa5 {
    public final v99 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ x99 h;

    public w99(x99 x99Var, v99 v99Var) {
        this.h = x99Var;
        this.a = v99Var;
    }

    @Override // fa5
    public final int a() {
        return k().a();
    }

    @Override // fo0
    public final eo0 b() {
        return new eo0(this, this, this);
    }

    @Override // fa5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        x99 x99Var = this.h;
        v99 v99Var = this.a;
        float f4 = v99Var != null ? x99Var.m : 0.0f;
        if (f4 < 1.0f) {
            s95 s95Var = x99Var.b;
            if (s95Var == null) {
                s95Var = null;
            }
            s95Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - x99Var.l;
            if (f5 > 0.0f) {
                canvas2.save();
                float f6 = 1.0f / i2;
                canvas2.scale(f6, f6);
                f3 = f;
                canvas2.translate(-f3, -f2);
                j(canvas2, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, f5, i2 << 1);
                canvas2.restore();
            } else {
                f3 = f;
            }
        } else {
            f3 = f;
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        if (f4 > 0.0f) {
            if (f4 < 1.0f) {
                canvas2.saveLayerAlpha(null, (int) (f4 * 255.0f));
            }
            (g19.B(v99Var) ? v99Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // fa5
    public final int f() {
        return k().f();
    }

    @Override // fa5
    public final int g() {
        return k().g();
    }

    @Override // wa5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        v99 v99Var = this.a;
        x99 x99Var = this.h;
        float f5 = v99Var != null ? x99Var.m : 0.0f;
        if (f5 < 1.0f) {
            if (x99Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = x99Var.l;
                if (f6 > 0.0f) {
                    int q1 = ord.q1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(q1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                x99Var.b.h(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - x99Var.l;
            if (f7 > 0.0f) {
                j(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.h(f, f2, f3, f4, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // fa5
    public final boolean i() {
        s95 s95Var = this.h.b;
        if (s95Var == null) {
            s95Var = null;
        }
        v99 v99Var = this.a;
        v99 v99Var2 = g19.B(v99Var) ? v99Var : null;
        if (s95Var == null || s95Var.f() <= 1) {
            return false;
        }
        return v99Var == null || (v99Var2 != null && v99Var2.i());
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        x99 x99Var = this.h;
        boolean z = x99Var.k;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(ord.q1(f5, x99Var.j));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != x99Var.j || this.f != max) {
            this.e = x99Var.j;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, ord.q1(0.8f, x99Var.j), x99Var.j, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, xr1.x(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final fa5 k() {
        s95 s95Var = this.h.b;
        if (s95Var == null) {
            s95Var = null;
        }
        v99 v99Var = this.a;
        v99 v99Var2 = g19.B(v99Var) ? v99Var : null;
        return (v99Var2 == null || s95Var.f() < v99Var2.f()) ? s95Var : v99Var2;
    }

    @Override // fo0
    public final void c(eo0 eo0Var) {
    }
}
