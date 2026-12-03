// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vl8 extends w7b {
    public boolean a = false;
    public final Paint b = new Paint(1);
    public final int c = ygc.t0;
    public long d = 0;
    public boolean e = false;
    public final RectF f = new RectF();
    public float g;
    public final boolean h;
    public final stb i;

    public vl8(stb stbVar, boolean z) {
        this.h = z;
        this.i = stbVar;
    }

    @Override // w7b
    public final void c(boolean z) {
        this.a = z;
    }

    @Override // w7b
    public final void d() {
        this.d = System.currentTimeMillis();
        this.e = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int M = pl.M(10.0f);
        int M2 = ((pl.M(18.0f) - M) / 2) + getBounds().top;
        if (!this.a) {
            M2 += pl.M(1.0f);
        }
        int i = M2;
        boolean z = this.h;
        int v0 = wtb.v0(z ? wtb.p9 : wtb.pa, this.i);
        Paint paint = this.b;
        paint.setColor(v0);
        RectF rectF = this.f;
        rectF.set(0.0f, i, M, i + M);
        float f = this.g;
        float f2 = 0.5f;
        int e = (int) (f < 0.5f ? ep9.e(f, 0.5f, 1.0f, 35.0f) : ((f - 0.5f) * 35.0f) / 0.5f);
        int i2 = 0;
        while (i2 < 3) {
            float M3 = pl.M(9.2f) + (pl.M(5.0f) * i2);
            float M4 = pl.M(5.0f);
            float f3 = f2;
            float f4 = this.g;
            float f5 = M3 - (M4 * f4);
            if (i2 == 2) {
                paint.setAlpha(Math.min(es7.d4, (int) ((f4 * 255.0f) / f3)));
            } else if (i2 != 0) {
                paint.setAlpha(es7.d4);
            } else if (f4 > f3) {
                paint.setAlpha((int) ((1.0f - ((f4 - f3) / f3)) * 255.0f));
            } else {
                paint.setAlpha(es7.d4);
            }
            canvas.drawCircle(f5, (M / 2) + i, pl.M(1.2f), paint);
            i2++;
            f2 = f3;
        }
        paint.setAlpha(es7.d4);
        canvas.drawArc(rectF, e, 360 - (e << 1), true, paint);
        paint.setColor(wtb.w0(null, z ? wtb.d6 : wtb.s8, false));
        canvas.drawCircle(pl.M(4.0f), ((M / 2) + i) - pl.M(2.0f), pl.M(1.0f), paint);
        f();
    }

    @Override // w7b
    public final void e() {
        this.g = 0.0f;
        this.e = false;
    }

    public final void f() {
        if (this.e) {
            if (es7.f(this.c).g()) {
                pl.f3(new rj8(this, (byte) 2), 100L);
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
        return pl.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return pl.M(20.0f);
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
