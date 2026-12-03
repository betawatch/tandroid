// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zc5 extends Drawable {
    public final Paint a;
    public final Paint b;
    public long c;
    public float d;
    public boolean e;
    public boolean f;
    public ImageView g;

    public zc5() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = 1.0f;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.M(1.5f));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float centerX = getBounds().centerX();
        float centerY = getBounds().centerY();
        canvas.drawCircle(centerX, centerY, ol.M(10.0f), this.a);
        int i = this.f ? -1147527 : -1;
        Paint paint = this.b;
        paint.setColor(i);
        paint.setAlpha((int) (this.d * 255.0f));
        canvas.drawCircle(centerX, centerY, ol.M(5.0f), paint);
        if (this.f) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.c;
            if (j > 17) {
                j = 17;
            }
            this.c = elapsedRealtime;
            boolean z = this.e;
            if (!z) {
                float f = (j / 2000.0f) + this.d;
                this.d = f;
                if (f >= 1.0f) {
                    this.d = 1.0f;
                    this.e = true;
                }
            } else if (z) {
                float f2 = this.d - (j / 2000.0f);
                this.d = f2;
                if (f2 < 0.5f) {
                    this.d = 0.5f;
                    this.e = false;
                }
            }
            this.g.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ol.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ol.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
