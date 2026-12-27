// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xv2 extends k24 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public yv2 c;
    public yv2 d;
    public go e;
    public go f;
    public yv2 g;
    public yv2 h;

    public static void c(Canvas canvas, yv2 yv2Var, Rect rect, float f) {
        int i2;
        Bitmap bitmap = (Bitmap) yv2.e.get(yv2Var.c);
        if (bitmap != null) {
            Paint paint = yv2Var.d ? zv2.b : i;
            if (f < 1.0f) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = q28.d4;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (f < 1.0f) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override // k24
    public final boolean a() {
        yv2 yv2Var = this.c;
        SparseArray sparseArray = yv2.e;
        return sparseArray.indexOfKey(yv2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0;
    }

    @Override // k24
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
            Paint paint = o24.d;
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
            int i2 = z ? o24.c : o24.b;
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            bounds.right = ((z ? o24.c : o24.b) / 2) + centerX;
            bounds.top = centerY - ((z ? o24.c : o24.b) / 2);
            bounds.bottom = ((z ? o24.c : o24.b) / 2) + centerY;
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
                go goVar2 = new go(0.0f, new wc2(this, b), 0L, 320L, c93.g);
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
            go goVar4 = new go(0.0f, new wc2(this, b), 0L, 320L, c93.g);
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
