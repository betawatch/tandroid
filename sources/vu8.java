// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vu8 implements j05, kl0, tz4 {
    public final uu8 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ wu8 h;

    public vu8(wu8 wu8Var, uu8 uu8Var) {
        this.h = wu8Var;
        this.a = uu8Var;
    }

    @Override // tz4
    public final int a() {
        return j().a();
    }

    @Override // kl0
    public final jl0 b() {
        return new jl0(this, this, this);
    }

    @Override // tz4
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        wu8 wu8Var = this.h;
        uu8 uu8Var = this.a;
        float f4 = uu8Var != null ? wu8Var.l : 0.0f;
        if (f4 < 1.0f) {
            fz4 fz4Var = wu8Var.b;
            if (fz4Var == null) {
                fz4Var = null;
            }
            fz4Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - wu8Var.k;
            if (f5 > 0.0f) {
                canvas2.save();
                float f6 = 1.0f / i2;
                canvas2.scale(f6, f6);
                f3 = f;
                canvas2.translate(-f3, -f2);
                i(canvas2, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, f5, i2 << 1);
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
            (km8.A(uu8Var) ? uu8Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // j05
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        uu8 uu8Var = this.a;
        wu8 wu8Var = this.h;
        float f5 = uu8Var != null ? wu8Var.l : 0.0f;
        if (f5 < 1.0f) {
            if (wu8Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = wu8Var.k;
                if (f6 > 0.0f) {
                    int p1 = pqb.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                wu8Var.b.e(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - wu8Var.k;
            if (f7 > 0.0f) {
                i(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.e(f, f2, f3, f4, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // tz4
    public final int f() {
        return j().f();
    }

    @Override // tz4
    public final int g() {
        return j().g();
    }

    @Override // tz4
    public final boolean h() {
        fz4 fz4Var = this.h.b;
        if (fz4Var == null) {
            fz4Var = null;
        }
        uu8 uu8Var = this.a;
        uu8 uu8Var2 = km8.A(uu8Var) ? uu8Var : null;
        if (fz4Var == null || fz4Var.f() <= 1) {
            return false;
        }
        return uu8Var == null || (uu8Var2 != null && uu8Var2.h());
    }

    public final void i(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        wu8 wu8Var = this.h;
        boolean z = wu8Var.j;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(pqb.p1(f5, wu8Var.i));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != wu8Var.i || this.f != max) {
            this.e = wu8Var.i;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, pqb.p1(0.8f, wu8Var.i), wu8Var.i, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, dp1.z(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final tz4 j() {
        fz4 fz4Var = this.h.b;
        if (fz4Var == null) {
            fz4Var = null;
        }
        uu8 uu8Var = this.a;
        uu8 uu8Var2 = km8.A(uu8Var) ? uu8Var : null;
        return (uu8Var2 == null || fz4Var.f() < uu8Var2.f()) ? fz4Var : uu8Var2;
    }

    @Override // kl0
    public final void c(jl0 jl0Var) {
    }
}
