// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class zg9 extends Drawable {
    public boolean c;
    public final Paint a = new Paint(1);
    public final un b = new un(new vf9(this, (byte) 1), 420, q33.h, 0);
    public int d = jq7.d4;

    public zg9(int i) {
        a(i);
    }

    public final void a(int i) {
        this.a.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float e = this.b.e(this.c);
        if (e <= 0.0f) {
            return;
        }
        Paint paint = this.a;
        paint.setAlpha((int) (this.d * e));
        paint.setShadowLayer(pm.M(12.0f) * e, 0.0f, pm.M(3.0f), eve.q1(e, 805306368));
        Rect bounds = getBounds();
        float M = pm.M(8.0f) * e;
        float M2 = pm.M(0.0f) * e;
        float M3 = pm.M(12.0f) * e;
        canvas.drawRoundRect(bounds.left + M, bounds.top + M2, bounds.right - M, (pm.M(6.0f) * e) + (bounds.bottom - M2), M3, M3, paint);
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
