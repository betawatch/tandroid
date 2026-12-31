// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vx3 extends sx3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public rx3 c;
    public boolean d;

    @Override // sx3
    public final boolean a() {
        Bitmap[][] bitmapArr = wx3.f;
        rx3 rx3Var = this.c;
        return bitmapArr[rx3Var.a][rx3Var.b] != null;
    }

    @Override // sx3
    public final void b() {
        if (a()) {
            return;
        }
        rx3 rx3Var = this.c;
        wx3.i(rx3Var.a, rx3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        rx3 rx3Var = this.c;
        if (!a()) {
            wx3.i(rx3Var.a, rx3Var.b);
            Paint paint = wx3.d;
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
            int i = z2 ? wx3.c : wx3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? wx3.c : wx3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? wx3.c : wx3.b) / 2);
            bounds.bottom = ((z2 ? wx3.c : wx3.b) / 2) + centerY;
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
        canvas.drawBitmap(wx3.f[rx3Var.a][rx3Var.b], (Rect) null, bounds, e);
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
