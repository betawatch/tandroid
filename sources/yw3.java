// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yw3 extends vw3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public uw3 c;
    public boolean d;

    @Override // vw3
    public final boolean a() {
        Bitmap[][] bitmapArr = zw3.f;
        uw3 uw3Var = this.c;
        return bitmapArr[uw3Var.a][uw3Var.b] != null;
    }

    @Override // vw3
    public final void b() {
        if (a()) {
            return;
        }
        uw3 uw3Var = this.c;
        zw3.i(uw3Var.a, uw3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        uw3 uw3Var = this.c;
        if (!a()) {
            zw3.i(uw3Var.a, uw3Var.b);
            Paint paint = zw3.d;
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
            int i = z2 ? zw3.c : zw3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? zw3.c : zw3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? zw3.c : zw3.b) / 2);
            bounds.bottom = ((z2 ? zw3.c : zw3.b) / 2) + centerY;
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
        canvas.drawBitmap(zw3.f[uw3Var.a][uw3Var.b], (Rect) null, bounds, e);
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
