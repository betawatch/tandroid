// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class yte extends TextView {
    public boolean a;
    public final un b;
    public final mi2 c;

    public yte(Context context) {
        super(context);
        this.a = false;
        this.b = new un(320L, this, t43.h);
        this.c = new mi2(-1);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.b.e(this.a);
        if (e < 1.0f) {
            if (e <= 0.0f) {
                canvas.save();
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - e) * 255.0f), 31);
            }
            canvas2.translate(0.0f, pm.M(6.0f) * e);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (e > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = width - ((int) ((1.0f - e) * pm.M(6.0f)));
            mi2 mi2Var = this.c;
            mi2Var.setAlpha((int) (e * 255.0f));
            mi2Var.setBounds(M - (mi2Var.getIntrinsicWidth() / 2), height - (mi2Var.getIntrinsicWidth() / 2), (mi2Var.getIntrinsicWidth() / 2) + M, (mi2Var.getIntrinsicHeight() / 2) + height);
            mi2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
