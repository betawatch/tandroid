// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z94 extends vf0 {
    public boolean K;
    public int L;
    public n57 M;
    public float N;
    public final Paint O;
    public final zn6 P;

    public z94(Context context) {
        super(context);
        this.N = 1.0f;
        Paint paint = new Paint(1);
        this.O = paint;
        zn6 zn6Var = new zn6();
        this.P = zn6Var;
        paint.setColor(1711276032);
        zn6Var.d(0, false);
        zn6Var.c(-1);
    }

    @Override // vf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p72.g(this);
    }

    @Override // vf0, android.view.View
    public final void onDraw(Canvas canvas) {
        z94 z94Var;
        Canvas canvas2;
        n57 n57Var;
        super.onDraw(canvas);
        if (this.K || (n57Var = this.M) == null || PhotoViewer.O0(n57Var)) {
            z94Var = this;
            canvas2 = canvas;
            p72.g(z94Var);
        } else {
            tn l = getImageReceiver().l();
            if (l != null) {
                z94Var = this;
                canvas2 = canvas;
                p72.b(z94Var, canvas2, this.L, this.M, l, getImageReceiver(), 34);
            } else {
                z94Var = this;
                canvas2 = canvas;
                p72.g(z94Var);
            }
        }
        if (!z94Var.K || z94Var.N <= 0.0f) {
            return;
        }
        int width = z94Var.getWidth() / 2;
        int height = z94Var.getHeight() / 2;
        int M = pm.M(22.0f);
        float V1 = pm.V1(0.5f, 1.0f, z94Var.N);
        canvas2.save();
        float f = width;
        float f2 = height;
        canvas2.scale(V1, V1, f, f2);
        int i = (int) (z94Var.N * 102.0f);
        Paint paint = z94Var.O;
        paint.setAlpha(i);
        canvas2.drawCircle(f, f2, M, paint);
        float f3 = z94Var.N;
        zn6 zn6Var = z94Var.P;
        zn6Var.o = f3;
        zn6Var.setBounds(width - M, height - M, width + M, height + M);
        zn6Var.draw(canvas2);
        canvas2.restore();
    }
}
