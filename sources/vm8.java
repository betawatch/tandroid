// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vm8 extends xo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ xm8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vm8(xm8 xm8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = xm8Var;
    }

    @Override // xo, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        xm8 xm8Var = this.w;
        switch (b) {
            case 0:
                if (xm8Var.U > 0.0f) {
                    if (xm8Var.T == null) {
                        xm8Var.T = new qh2(xm8Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - xm8Var.U) * pm.M(24.0f));
                    xm8Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    xm8Var.T.setAlpha((int) (xm8Var.U * 255.0f));
                    xm8Var.T.draw(canvas);
                    invalidate();
                }
                float f = xm8Var.U;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (xm8Var.U * pm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (xm8Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (xm8Var.U > 0.0f) {
                    if (xm8Var.T == null) {
                        xm8Var.T = new qh2(xm8Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - xm8Var.U) * pm.M(24.0f));
                    xm8Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    xm8Var.T.setAlpha((int) (xm8Var.U * 255.0f));
                    xm8Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = xm8Var.U;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (xm8Var.U * pm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (xm8Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
