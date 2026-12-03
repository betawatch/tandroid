// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class vsb extends TextView {
    public boolean a;
    public final tm b;
    public final sj2 c;

    public vsb(Context context) {
        super(context);
        this.a = false;
        this.b = new tm(320L, this, j63.h);
        this.c = new sj2(-1);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(this.a);
        if (d < 1.0f) {
            if (d <= 0.0f) {
                canvas.save();
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - d) * 255.0f), 31);
            }
            canvas2.translate(0.0f, ol.M(6.0f) * d);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (d > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = width - ((int) ((1.0f - d) * ol.M(6.0f)));
            sj2 sj2Var = this.c;
            sj2Var.setAlpha((int) (d * 255.0f));
            sj2Var.setBounds(M - (sj2Var.getIntrinsicWidth() / 2), height - (sj2Var.getIntrinsicWidth() / 2), (sj2Var.getIntrinsicWidth() / 2) + M, (sj2Var.getIntrinsicHeight() / 2) + height);
            sj2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
