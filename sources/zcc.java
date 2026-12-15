// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zcc extends Drawable {
    public final db9 a;
    public int b;
    public final TextPaint c;

    public zcc(TextPaint textPaint) {
        ko koVar = new ko(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        db9 db9Var = new db9(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = db9Var;
        db9Var.setCallback(koVar);
        db9Var.G(1);
        db9Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        db9Var.F(true);
        db9Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        db9 db9Var = this.a;
        if (color != i) {
            db9Var.a0 = true;
            db9Var.M(color, "Comp 1");
            db9Var.j();
            db9Var.F(true);
            db9Var.R(0L);
            this.b = color;
        }
        db9Var.draw(canvas);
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
