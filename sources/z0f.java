// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z0f extends Drawable {
    public final ic9 a;
    public int b;
    public final TextPaint c;

    public z0f(TextPaint textPaint) {
        wo woVar = new wo(this, (byte) 13);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        ic9 ic9Var = new ic9(R.raw.dots_loading, (int) textSize, (int) (textSize * 1.25f));
        this.a = ic9Var;
        ic9Var.setCallback(woVar);
        ic9Var.G(1);
        ic9Var.I((int) ((SystemClock.elapsedRealtime() / 16.0f) % 60.0f));
        ic9Var.F(true);
        ic9Var.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        ic9 ic9Var = this.a;
        if (color != i) {
            ic9Var.d0 = true;
            ic9Var.M(color, "Comp 1");
            ic9Var.j();
            ic9Var.F(true);
            ic9Var.R(0L);
            this.b = color;
        }
        ic9Var.draw(canvas);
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
