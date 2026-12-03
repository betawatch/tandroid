// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class vsb extends TextView {
    public boolean a;
    public final um b;
    public final tj2 c;

    public vsb(Context context) {
        super(context);
        this.a = false;
        this.b = new um(320L, this, k63.h);
        this.c = new tj2(-1);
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
            canvas2.translate(0.0f, pl.M(6.0f) * d);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (d > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = width - ((int) ((1.0f - d) * pl.M(6.0f)));
            tj2 tj2Var = this.c;
            tj2Var.setAlpha((int) (d * 255.0f));
            tj2Var.setBounds(M - (tj2Var.getIntrinsicWidth() / 2), height - (tj2Var.getIntrinsicWidth() / 2), (tj2Var.getIntrinsicWidth() / 2) + M, (tj2Var.getIntrinsicHeight() / 2) + height);
            tj2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
