// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zx8 implements w25, hm0, f25 {
    public final yx8 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ ay8 h;

    public zx8(ay8 ay8Var, yx8 yx8Var) {
        this.h = ay8Var;
        this.a = yx8Var;
    }

    @Override // f25
    public final int a() {
        return j().a();
    }

    @Override // hm0
    public final gm0 b() {
        return new gm0(this, this, this);
    }

    @Override // f25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        ay8 ay8Var = this.h;
        yx8 yx8Var = this.a;
        float f4 = yx8Var != null ? ay8Var.l : 0.0f;
        if (f4 < 1.0f) {
            r15 r15Var = ay8Var.b;
            if (r15Var == null) {
                r15Var = null;
            }
            r15Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - ay8Var.k;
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
            (op8.A(yx8Var) ? yx8Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // w25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        yx8 yx8Var = this.a;
        ay8 ay8Var = this.h;
        float f5 = yx8Var != null ? ay8Var.l : 0.0f;
        if (f5 < 1.0f) {
            if (ay8Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = ay8Var.k;
                if (f6 > 0.0f) {
                    int p1 = xtb.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                ay8Var.b.e(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - ay8Var.k;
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

    @Override // f25
    public final int f() {
        return j().f();
    }

    @Override // f25
    public final int g() {
        return j().g();
    }

    @Override // f25
    public final boolean h() {
        r15 r15Var = this.h.b;
        if (r15Var == null) {
            r15Var = null;
        }
        yx8 yx8Var = this.a;
        yx8 yx8Var2 = op8.A(yx8Var) ? yx8Var : null;
        if (r15Var == null || r15Var.f() <= 1) {
            return false;
        }
        return yx8Var == null || (yx8Var2 != null && yx8Var2.h());
    }

    public final void i(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        ay8 ay8Var = this.h;
        boolean z = ay8Var.j;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(xtb.p1(f5, ay8Var.i));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != ay8Var.i || this.f != max) {
            this.e = ay8Var.i;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, xtb.p1(0.8f, ay8Var.i), ay8Var.i, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, cq1.z(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final f25 j() {
        r15 r15Var = this.h.b;
        if (r15Var == null) {
            r15Var = null;
        }
        yx8 yx8Var = this.a;
        yx8 yx8Var2 = op8.A(yx8Var) ? yx8Var : null;
        return (yx8Var2 == null || r15Var.f() < yx8Var2.f()) ? r15Var : yx8Var2;
    }

    @Override // hm0
    public final void c(gm0 gm0Var) {
    }
}
