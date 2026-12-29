// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class wke extends TextView {
    public boolean a;
    public final sn b;
    public final yj2 c;

    public wke(Context context) {
        super(context);
        this.a = false;
        this.b = new sn(320L, this, i63.h);
        this.c = new yj2(-1);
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
            canvas2.translate(0.0f, nm.M(6.0f) * e);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (e > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = width - ((int) ((1.0f - e) * nm.M(6.0f)));
            yj2 yj2Var = this.c;
            yj2Var.setAlpha((int) (e * 255.0f));
            yj2Var.setBounds(M - (yj2Var.getIntrinsicWidth() / 2), height - (yj2Var.getIntrinsicWidth() / 2), (yj2Var.getIntrinsicWidth() / 2) + M, (yj2Var.getIntrinsicHeight() / 2) + height);
            yj2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
