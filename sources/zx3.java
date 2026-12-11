// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zx3 extends wx3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public vx3 c;
    public boolean d;

    @Override // wx3
    public final boolean a() {
        Bitmap[][] bitmapArr = ay3.f;
        vx3 vx3Var = this.c;
        return bitmapArr[vx3Var.a][vx3Var.b] != null;
    }

    @Override // wx3
    public final void b() {
        if (a()) {
            return;
        }
        vx3 vx3Var = this.c;
        ay3.i(vx3Var.a, vx3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        vx3 vx3Var = this.c;
        if (!a()) {
            ay3.i(vx3Var.a, vx3Var.b);
            Paint paint = ay3.d;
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
            int i = z2 ? ay3.c : ay3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? ay3.c : ay3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? ay3.c : ay3.b) / 2);
            bounds.bottom = ((z2 ? ay3.c : ay3.b) / 2) + centerY;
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
        canvas.drawBitmap(ay3.f[vx3Var.a][vx3Var.b], (Rect) null, bounds, e);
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
