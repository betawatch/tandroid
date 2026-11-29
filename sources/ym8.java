// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ym8 extends jo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ an8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ym8(an8 an8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = an8Var;
    }

    @Override // jo, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        an8 an8Var = this.w;
        switch (b) {
            case 0:
                if (an8Var.P > 0.0f) {
                    if (an8Var.O == null) {
                        an8Var.O = new kj2(an8Var.f.getTextColor());
                    }
                    int L = (int) ((1.0f - an8Var.P) * hm.L(24.0f));
                    an8Var.O.setBounds(0, L, getWidth(), getHeight() + L);
                    an8Var.O.setAlpha((int) (an8Var.P * 255.0f));
                    an8Var.O.draw(canvas);
                    invalidate();
                }
                float f = an8Var.P;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (an8Var.P * hm.L(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (an8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (an8Var.P > 0.0f) {
                    if (an8Var.O == null) {
                        an8Var.O = new kj2(an8Var.f.getTextColor());
                    }
                    int L2 = (int) ((1.0f - an8Var.P) * hm.L(24.0f));
                    an8Var.O.setBounds(0, L2, getWidth(), getHeight() + L2);
                    an8Var.O.setAlpha((int) (an8Var.P * 255.0f));
                    an8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = an8Var.P;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (an8Var.P * hm.L(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (an8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
