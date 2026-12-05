// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class vq0 extends Drawable {
    public final long a;
    public final Drawable b;
    public final Paint c;
    private final Path d;
    public boolean e;
    public final um f;

    public vq0(Context context) {
        Paint paint = new Paint(1);
        this.c = paint;
        Path path = new Path();
        this.d = path;
        this.e = false;
        this.f = new um(new f00(this, (byte) 24), 420L, j63.h, 0);
        this.a = System.currentTimeMillis();
        this.b = a10.e(context, R.drawable.ic_ab_other);
        paint.setPathEffect(new CornerPathEffect(pl.M(1.0f)));
        path.rewind();
        path.moveTo(-pl.O(1.33f), pl.O(0.16f));
        path.lineTo(-pl.O(1.33f), -pl.O(3.5f));
        path.lineTo(pl.O(1.33f), -pl.O(3.5f));
        path.lineTo(pl.O(1.33f), pl.O(0.16f));
        path.lineTo(pl.O(3.5f), pl.O(0.16f));
        path.lineTo(0.0f, pl.O(3.5f));
        path.lineTo(-pl.O(3.5f), pl.O(0.16f));
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        Drawable drawable = this.b;
        drawable.setBounds(bounds);
        drawable.draw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(getBounds().centerX(), getBounds().centerY());
            canvas.translate(-pl.O(8.166f), pl.O(5.0f));
            float f = (d * 0.5f) + 0.5f;
            canvas.scale(f, f);
            int p1 = lvb.p1(0.4f, -1);
            Paint paint = this.c;
            paint.setColor(p1);
            canvas.drawPath(this.d, paint);
            float currentTimeMillis = ((System.currentTimeMillis() - this.a) % 450) / 450.0f;
            float f2 = 0.5f + currentTimeMillis;
            canvas.save();
            canvas.clipRect(-pl.M(5.0f), pl.T1(-pl.O(3.5f), pl.O(3.5f), currentTimeMillis), pl.M(5.0f), pl.T1(-pl.O(3.5f), pl.O(3.5f), f2));
            paint.setColor(lvb.p1(1.0f, -1));
            canvas.drawPath(this.d, paint);
            canvas.restore();
            if (f2 > 1.0f) {
                canvas.save();
                canvas.clipRect(-pl.M(5.0f), pl.T1(-pl.O(3.5f), pl.O(3.5f), 0.0f), pl.M(5.0f), pl.T1(-pl.O(3.5f), pl.O(3.5f), f2 - 1.0f));
                paint.setColor(lvb.p1(1.0f, -1));
                canvas.drawPath(this.d, paint);
                canvas.restore();
            }
            canvas.restore();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.setColorFilter(colorFilter);
        this.b.setColorFilter(colorFilter);
    }
}
