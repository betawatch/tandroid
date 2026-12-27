// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x89 implements va5, fo0, ea5 {
    public final w89 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ y89 h;

    public x89(y89 y89Var, w89 w89Var) {
        this.h = y89Var;
        this.a = w89Var;
    }

    @Override // ea5
    public final int a() {
        return k().a();
    }

    @Override // fo0
    public final eo0 b() {
        return new eo0(this, this, this);
    }

    @Override // ea5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        y89 y89Var = this.h;
        w89 w89Var = this.a;
        float f4 = w89Var != null ? y89Var.m : 0.0f;
        if (f4 < 1.0f) {
            r95 r95Var = y89Var.b;
            if (r95Var == null) {
                r95Var = null;
            }
            r95Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - y89Var.l;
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
            (g09.B(w89Var) ? w89Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // ea5
    public final int f() {
        return k().f();
    }

    @Override // ea5
    public final int g() {
        return k().g();
    }

    @Override // va5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        w89 w89Var = this.a;
        y89 y89Var = this.h;
        float f5 = w89Var != null ? y89Var.m : 0.0f;
        if (f5 < 1.0f) {
            if (y89Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = y89Var.l;
                if (f6 > 0.0f) {
                    int q1 = fqd.q1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(q1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                y89Var.b.h(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - y89Var.l;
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

    @Override // ea5
    public final boolean i() {
        r95 r95Var = this.h.b;
        if (r95Var == null) {
            r95Var = null;
        }
        w89 w89Var = this.a;
        w89 w89Var2 = g09.B(w89Var) ? w89Var : null;
        if (r95Var == null || r95Var.f() <= 1) {
            return false;
        }
        return w89Var == null || (w89Var2 != null && w89Var2.i());
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        y89 y89Var = this.h;
        boolean z = y89Var.k;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(fqd.q1(f5, y89Var.j));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != y89Var.j || this.f != max) {
            this.e = y89Var.j;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, fqd.q1(0.8f, y89Var.j), y89Var.j, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, wr1.x(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final ea5 k() {
        r95 r95Var = this.h.b;
        if (r95Var == null) {
            r95Var = null;
        }
        w89 w89Var = this.a;
        w89 w89Var2 = g09.B(w89Var) ? w89Var : null;
        return (w89Var2 == null || r95Var.f() < w89Var2.f()) ? r95Var : w89Var2;
    }

    @Override // fo0
    public final void c(eo0 eo0Var) {
    }
}
