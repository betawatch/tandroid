// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class yta extends Drawable implements Drawable.Callback {
    public final gn a;
    public final Paint b;

    public yta() {
        gn gnVar = new gn(false, true, true);
        this.a = gnVar;
        gnVar.setCallback(this);
        gnVar.n(0.3f, 165L, q53.h);
        gnVar.b = 1;
        gnVar.x(gl.o());
        gnVar.w(gl.M(10.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = gnVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(gl.O(0.6f));
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    public static String a(float f) {
        float round = Math.round(f * 10.0f) / 10.0f;
        long j = (long) round;
        return round == ((float) j) ? String.valueOf(j) : String.valueOf(round);
    }

    public final void b(boolean z, float f) {
        String concat = a(f).concat("X");
        gn gnVar = this.a;
        if (z && TextUtils.equals(gnVar.i, concat)) {
            return;
        }
        gnVar.a();
        gnVar.t(concat, z, true);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        gn gnVar = this.a;
        Paint paint = this.b;
        if (paint != null) {
            paint.setStrokeWidth(gl.O(1.6f));
            RectF rectF = gl.P;
            rectF.set(((gl.M(24.0f) - gnVar.c()) / 2.0f) - gl.O(3.0f), gl.O(0.2f) + ((gl.M(24.0f) - gnVar.e) / 2.0f), gl.O(3.0f) + ((gnVar.c() + gl.M(24.0f)) / 2.0f), (gl.M(24.0f) + gnVar.e) / 2.0f);
            canvas.drawRoundRect(rectF, gl.O(3.0f), gl.O(3.0f), paint);
        }
        gnVar.a.setStrokeWidth(gl.O(0.3f));
        gnVar.setBounds(0, (int) ((gl.M(24.0f) - gnVar.e) / 2.0f), gl.M(24.0f), (int) ((gl.M(24.0f) + gnVar.e) / 2.0f));
        gnVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return gl.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return gl.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.C = i;
        Paint paint = this.b;
        if (paint != null) {
            paint.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
