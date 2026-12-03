// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yx8 implements v25, hm0, e25 {
    public final xx8 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ zx8 h;

    public yx8(zx8 zx8Var, xx8 xx8Var) {
        this.h = zx8Var;
        this.a = xx8Var;
    }

    @Override // e25
    public final int a() {
        return j().a();
    }

    @Override // hm0
    public final gm0 b() {
        return new gm0(this, this, this);
    }

    @Override // e25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        zx8 zx8Var = this.h;
        xx8 xx8Var = this.a;
        float f4 = xx8Var != null ? zx8Var.l : 0.0f;
        if (f4 < 1.0f) {
            q15 q15Var = zx8Var.b;
            if (q15Var == null) {
                q15Var = null;
            }
            q15Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - zx8Var.k;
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
            (np8.A(xx8Var) ? xx8Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // v25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        xx8 xx8Var = this.a;
        zx8 zx8Var = this.h;
        float f5 = xx8Var != null ? zx8Var.l : 0.0f;
        if (f5 < 1.0f) {
            if (zx8Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = zx8Var.k;
                if (f6 > 0.0f) {
                    int p1 = wtb.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                zx8Var.b.e(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - zx8Var.k;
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

    @Override // e25
    public final int f() {
        return j().f();
    }

    @Override // e25
    public final int g() {
        return j().g();
    }

    @Override // e25
    public final boolean h() {
        q15 q15Var = this.h.b;
        if (q15Var == null) {
            q15Var = null;
        }
        xx8 xx8Var = this.a;
        xx8 xx8Var2 = np8.A(xx8Var) ? xx8Var : null;
        if (q15Var == null || q15Var.f() <= 1) {
            return false;
        }
        return xx8Var == null || (xx8Var2 != null && xx8Var2.h());
    }

    public final void i(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        zx8 zx8Var = this.h;
        boolean z = zx8Var.j;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(wtb.p1(f5, zx8Var.i));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != zx8Var.i || this.f != max) {
            this.e = zx8Var.i;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, wtb.p1(0.8f, zx8Var.i), zx8Var.i, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, cq1.z(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final e25 j() {
        q15 q15Var = this.h.b;
        if (q15Var == null) {
            q15Var = null;
        }
        xx8 xx8Var = this.a;
        xx8 xx8Var2 = np8.A(xx8Var) ? xx8Var : null;
        return (xx8Var2 == null || q15Var.f() < xx8Var2.f()) ? q15Var : xx8Var2;
    }

    @Override // hm0
    public final void c(gm0 gm0Var) {
    }
}
