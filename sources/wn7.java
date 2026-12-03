// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wn7 extends Drawable {
    public final Drawable a;
    public final Paint b;
    public final Paint c;
    public final um d;
    public boolean e;

    public wn7(Context context) {
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = new um(new pf7(this, (byte) 6), 200L, k63.g, 0);
        this.a = a10.e(context, R.drawable.filled_sound_on);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(pl.O(1.566f));
        paint.setColor(-1);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint2.setStyle(style);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setStrokeWidth(pl.O(4.5f));
        paint2.setColor(-65536);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, es7.d4, 31);
        Drawable drawable = this.a;
        drawable.setBounds(bounds);
        drawable.draw(canvas);
        float d = this.d.d(this.e);
        if (d > 0.0f) {
            float O = pl.O(0.783f);
            float centerX = (bounds.centerX() - pl.M(9.0f)) + O;
            float centerY = (bounds.centerY() - pl.M(9.0f)) + O;
            float M = (pl.M(9.0f) + bounds.centerX()) - O;
            float M2 = (pl.M(9.0f) + bounds.centerY()) - O;
            if (this.e) {
                centerX = pl.T1(M, centerX, d);
                centerY = pl.T1(M2, centerY, d);
            } else {
                M = pl.T1(centerX, M, d);
                M2 = pl.T1(centerY, M2, d);
            }
            float f = M2;
            float f2 = centerX;
            float f3 = centerY;
            float f4 = M;
            canvas.drawLine(f2, f3, f4, f, this.c);
            int min = (int) (Math.min(1.0f, d * 10.0f) * 255.0f);
            Paint paint = this.b;
            paint.setAlpha(min);
            canvas.drawLine(f2, f3, f4, f, paint);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return pl.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return pl.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
