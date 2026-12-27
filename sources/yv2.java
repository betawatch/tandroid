// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yv2 extends l24 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public zv2 c;
    public zv2 d;
    public go e;
    public go f;
    public zv2 g;
    public zv2 h;

    public static void c(Canvas canvas, zv2 zv2Var, Rect rect, float f) {
        int i2;
        Bitmap bitmap = (Bitmap) zv2.e.get(zv2Var.c);
        if (bitmap != null) {
            Paint paint = zv2Var.d ? aw2.b : i;
            if (f < 1.0f) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = e38.d4;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (f < 1.0f) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override // l24
    public final boolean a() {
        zv2 zv2Var = this.c;
        SparseArray sparseArray = zv2.e;
        return sparseArray.indexOfKey(zv2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0;
    }

    @Override // l24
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
            Paint paint = p24.d;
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
            int i2 = z ? p24.c : p24.b;
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            bounds.right = ((z ? p24.c : p24.b) / 2) + centerX;
            bounds.top = centerY - ((z ? p24.c : p24.b) / 2);
            bounds.bottom = ((z ? p24.c : p24.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        byte b = 17;
        if (this.g != null) {
            go goVar = this.e;
            if (goVar == null) {
                go goVar2 = new go(0.0f, new xc2(this, b), 0L, 320L, d93.g);
                this.e = goVar2;
                goVar = goVar2;
            }
            float f = goVar.f(false, 1.0f);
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
        go goVar3 = this.f;
        if (goVar3 == null) {
            go goVar4 = new go(0.0f, new xc2(this, b), 0L, 320L, d93.g);
            this.f = goVar4;
            goVar3 = goVar4;
        }
        float f2 = goVar3.f(false, 1.0f);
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
