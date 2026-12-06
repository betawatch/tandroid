// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xx3 extends ux3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public tx3 c;
    public boolean d;

    @Override // ux3
    public final boolean a() {
        Bitmap[][] bitmapArr = yx3.f;
        tx3 tx3Var = this.c;
        return bitmapArr[tx3Var.a][tx3Var.b] != null;
    }

    @Override // ux3
    public final void b() {
        if (a()) {
            return;
        }
        tx3 tx3Var = this.c;
        yx3.i(tx3Var.a, tx3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        tx3 tx3Var = this.c;
        if (!a()) {
            yx3.i(tx3Var.a, tx3Var.b);
            Paint paint = yx3.d;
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
            int i = z2 ? yx3.c : yx3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? yx3.c : yx3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? yx3.c : yx3.b) / 2);
            bounds.bottom = ((z2 ? yx3.c : yx3.b) / 2) + centerY;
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
        canvas.drawBitmap(yx3.f[tx3Var.a][tx3Var.b], (Rect) null, bounds, e);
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
