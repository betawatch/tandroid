// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class vn9 extends Drawable {
    public boolean c;
    public final Paint a = new Paint(1);
    public final zm b = new zm(new u79(this, 16), 420, n63.h, 0);
    public int d = yt7.d4;

    public vn9(int i) {
        a(i);
    }

    public final void a(int i) {
        this.a.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float d = this.b.d(this.c);
        if (d <= 0.0f) {
            return;
        }
        Paint paint = this.a;
        paint.setAlpha((int) (this.d * d));
        paint.setShadowLayer(ul.M(12.0f) * d, 0.0f, ul.M(3.0f), svb.r1(d, 805306368));
        Rect bounds = getBounds();
        float M = ul.M(8.0f) * d;
        float M2 = ul.M(0.0f) * d;
        float M3 = ul.M(12.0f) * d;
        canvas.drawRoundRect(bounds.left + M, bounds.top + M2, bounds.right - M, (ul.M(6.0f) * d) + (bounds.bottom - M2), M3, M3, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
