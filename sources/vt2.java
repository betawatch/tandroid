// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class vt2 extends oy3 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public wt2 c;
    public wt2 d;
    public gn e;
    public gn f;
    public wt2 g;
    public wt2 h;

    public static void c(Canvas canvas, wt2 wt2Var, Rect rect, float f) {
        int i2;
        Bitmap bitmap = (Bitmap) wt2.e.get(wt2Var.c);
        if (bitmap != null) {
            Paint paint = wt2Var.d ? xt2.b : i;
            if (f < 1.0f) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = xw7.d4;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (f < 1.0f) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override // oy3
    public final boolean a() {
        wt2 wt2Var = this.c;
        SparseArray sparseArray = wt2.e;
        return sparseArray.indexOfKey(wt2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0;
    }

    @Override // oy3
    public final void b() {
        if (a()) {
            return;
        }
        this.c.a();
        this.d.a();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        if (!a()) {
            b();
            Paint paint = sy3.d;
            paint.setColor(this.b);
            Rect bounds2 = getBounds();
            canvas.drawCircle(bounds2.centerX(), bounds2.centerY(), bounds2.width() * 0.4f, paint);
            return;
        }
        if (this.a) {
            Rect bounds3 = getBounds();
            int centerX = bounds3.centerX();
            int centerY = bounds3.centerY();
            boolean z = this.a;
            int i2 = z ? sy3.c : sy3.b;
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            bounds.right = ((z ? sy3.c : sy3.b) / 2) + centerX;
            bounds.top = centerY - ((z ? sy3.c : sy3.b) / 2);
            bounds.bottom = ((z ? sy3.c : sy3.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        byte b = 15;
        if (this.g != null) {
            gn gnVar = this.e;
            if (gnVar == null) {
                gn gnVar2 = new gn(0.0f, new pe2(this, b), 0L, 320L, a73.g);
                this.e = gnVar2;
                gnVar = gnVar2;
            }
            float f = gnVar.f(false, 1.0f);
            c(canvas, this.g, rect, Math.min(1.0f, f * 1.5f));
            c(canvas, this.c, rect, 1.0f - f);
            if (f >= 1.0f) {
                this.c = this.g;
                this.g = null;
            }
        } else {
            c(canvas, this.c, rect, 1.0f);
        }
        if (this.h == null) {
            c(canvas, this.d, rect, 1.0f);
            return;
        }
        gn gnVar3 = this.f;
        if (gnVar3 == null) {
            gn gnVar4 = new gn(0.0f, new pe2(this, b), 0L, 320L, a73.g);
            this.f = gnVar4;
            gnVar3 = gnVar4;
        }
        float f2 = gnVar3.f(false, 1.0f);
        c(canvas, this.h, rect, Math.min(1.0f, 1.5f * f2));
        c(canvas, this.d, rect, 1.0f - f2);
        if (f2 >= 1.0f) {
            this.d = this.h;
            this.h = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        i.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
