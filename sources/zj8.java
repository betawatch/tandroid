// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zj8 extends x5b {
    public boolean a = false;
    public final Paint b = new Paint(1);
    public final int c = wec.t0;
    public long d = 0;
    public boolean e = false;
    public final RectF f = new RectF();
    public float g;
    public final boolean h;
    public final trb i;

    public zj8(trb trbVar, boolean z) {
        this.h = z;
        this.i = trbVar;
    }

    @Override // x5b
    public final void c(boolean z) {
        this.a = z;
    }

    @Override // x5b
    public final void d() {
        this.d = System.currentTimeMillis();
        this.e = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int M = hl.M(10.0f);
        int M2 = ((hl.M(18.0f) - M) / 2) + getBounds().top;
        if (!this.a) {
            M2 += hl.M(1.0f);
        }
        int i = M2;
        boolean z = this.h;
        int v0 = xrb.v0(z ? xrb.p9 : xrb.pa, this.i);
        Paint paint = this.b;
        paint.setColor(v0);
        RectF rectF = this.f;
        rectF.set(0.0f, i, M, i + M);
        float f = this.g;
        float f2 = 0.5f;
        int e = (int) (f < 0.5f ? jl9.e(f, 0.5f, 1.0f, 35.0f) : ((f - 0.5f) * 35.0f) / 0.5f);
        int i2 = 0;
        while (i2 < 3) {
            float M3 = hl.M(9.2f) + (hl.M(5.0f) * i2);
            float M4 = hl.M(5.0f);
            float f3 = f2;
            float f4 = this.g;
            float f5 = M3 - (M4 * f4);
            if (i2 == 2) {
                paint.setAlpha(Math.min(lq7.d4, (int) ((f4 * 255.0f) / f3)));
            } else if (i2 != 0) {
                paint.setAlpha(lq7.d4);
            } else if (f4 > f3) {
                paint.setAlpha((int) ((1.0f - ((f4 - f3) / f3)) * 255.0f));
            } else {
                paint.setAlpha(lq7.d4);
            }
            canvas.drawCircle(f5, (M / 2) + i, hl.M(1.2f), paint);
            i2++;
            f2 = f3;
        }
        paint.setAlpha(lq7.d4);
        canvas.drawArc(rectF, e, 360 - (e << 1), true, paint);
        paint.setColor(xrb.w0(null, z ? xrb.d6 : xrb.s8, false));
        canvas.drawCircle(hl.M(4.0f), ((M / 2) + i) - hl.M(2.0f), hl.M(1.0f), paint);
        f();
    }

    @Override // x5b
    public final void e() {
        this.g = 0.0f;
        this.e = false;
    }

    public final void f() {
        if (this.e) {
            if (lq7.f(this.c).g()) {
                hl.e3(new a68(this, (byte) 29), 100L);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            long j = currentTimeMillis - this.d;
            this.d = currentTimeMillis;
            if (j > 50) {
                j = 50;
            }
            float f = this.g;
            if (f >= 1.0f) {
                f = 0.0f;
                this.g = 0.0f;
            }
            float f2 = (j / 300.0f) + f;
            this.g = f2;
            if (f2 > 1.0f) {
                this.g = 1.0f;
            }
            a();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return hl.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return hl.M(20.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
