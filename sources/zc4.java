// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zc4 extends mf0 {
    public boolean H;
    public float I;
    public final Paint J;
    public final rs6 K;

    public zc4(Context context) {
        super(context);
        this.I = 1.0f;
        Paint paint = new Paint(1);
        this.J = paint;
        rs6 rs6Var = new rs6();
        this.K = rs6Var;
        paint.setColor(1711276032);
        rs6Var.d(0, false);
        rs6Var.c(-1);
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
        rs6 rs6Var = this.K;
        rs6Var.o = f3;
        rs6Var.setBounds(width - M, height - M, width + M, height + M);
        rs6Var.draw(canvas);
        canvas.restore();
    }
}
