// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class xw3 extends uw3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public tw3 c;
    public boolean d;

    @Override // uw3
    public final boolean a() {
        Bitmap[][] bitmapArr = yw3.f;
        tw3 tw3Var = this.c;
        return bitmapArr[tw3Var.a][tw3Var.b] != null;
    }

    @Override // uw3
    public final void b() {
        if (a()) {
            return;
        }
        tw3 tw3Var = this.c;
        yw3.i(tw3Var.a, tw3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        tw3 tw3Var = this.c;
        if (!a()) {
            yw3.i(tw3Var.a, tw3Var.b);
            Paint paint = yw3.d;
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
            int i = z2 ? yw3.c : yw3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? yw3.c : yw3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? yw3.c : yw3.b) / 2);
            bounds.bottom = ((z2 ? yw3.c : yw3.b) / 2) + centerY;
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
        canvas.drawBitmap(yw3.f[tw3Var.a][tw3Var.b], (Rect) null, bounds, e);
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
