// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yc4 extends mf0 {
    public boolean H;
    public float I;
    public final Paint J;
    public final qs6 K;

    public yc4(Context context) {
        super(context);
        this.I = 1.0f;
        Paint paint = new Paint(1);
        this.J = paint;
        qs6 qs6Var = new qs6();
        this.K = qs6Var;
        paint.setColor(1711276032);
        qs6Var.d(0, false);
        qs6Var.c(-1);
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.H || this.I <= 0.0f) {
            return;
        }
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int M = bm.M(22.0f);
        float U1 = bm.U1(0.5f, 1.0f, this.I);
        canvas.save();
        float f = width;
        float f2 = height;
        canvas.scale(U1, U1, f, f2);
        int i = (int) (this.I * 102.0f);
        Paint paint = this.J;
        paint.setAlpha(i);
        canvas.drawCircle(f, f2, M, paint);
        float f3 = this.I;
        qs6 qs6Var = this.K;
        qs6Var.o = f3;
        qs6Var.setBounds(width - M, height - M, width + M, height + M);
        qs6Var.draw(canvas);
        canvas.restore();
    }
}
