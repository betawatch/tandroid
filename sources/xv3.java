// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xv3 extends uv3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public tv3 c;
    public boolean d;

    @Override // uv3
    public final boolean a() {
        Bitmap[][] bitmapArr = yv3.f;
        tv3 tv3Var = this.c;
        return bitmapArr[tv3Var.a][tv3Var.b] != null;
    }

    @Override // uv3
    public final void b() {
        if (a()) {
            return;
        }
        tv3 tv3Var = this.c;
        yv3.i(tv3Var.a, tv3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        tv3 tv3Var = this.c;
        if (!a()) {
            yv3.i(tv3Var.a, tv3Var.b);
            Paint paint = yv3.d;
            paint.setColor(this.b);
            Rect bounds2 = getBounds();
            canvas.drawCircle(bounds2.centerX(), bounds2.centerY(), bounds2.width() * 0.4f, paint);
            return;
        }
        if (this.a) {
            Rect bounds3 = getBounds();
            int centerX = bounds3.centerX();
            int centerY = bounds3.centerY();
            boolean z2 = this.a;
            int i = z2 ? yv3.c : yv3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? yv3.c : yv3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? yv3.c : yv3.b) / 2);
            bounds.bottom = ((z2 ? yv3.c : yv3.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        if (canvas.quickReject(bounds.left, bounds.top, bounds.right, bounds.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        if (z) {
            canvas.save();
            canvas.scale(-1.0f, 1.0f, bounds.centerX(), bounds.centerY());
        }
        canvas.drawBitmap(yv3.f[tv3Var.a][tv3Var.b], (Rect) null, bounds, e);
        if (z) {
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        e.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
