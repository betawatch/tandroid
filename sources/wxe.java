// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wxe extends Drawable {
    public final pa9 a;
    public int b;
    public final TextPaint c;

    public wxe(TextPaint textPaint) {
        wo woVar = new wo(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        pa9 pa9Var = new pa9(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = pa9Var;
        pa9Var.setCallback(woVar);
        pa9Var.G(1);
        pa9Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        pa9Var.F(true);
        pa9Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        pa9 pa9Var = this.a;
        if (color != i) {
            pa9Var.d0 = true;
            pa9Var.M(color, "Comp 1");
            pa9Var.j();
            pa9Var.F(true);
            pa9Var.R(0L);
            this.b = color;
        }
        pa9Var.draw(canvas);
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
