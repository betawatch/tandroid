// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xn8 extends in {
    public final /* synthetic */ byte s;
    public final /* synthetic */ zn8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xn8(zn8 zn8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = zn8Var;
    }

    @Override // in, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        zn8 zn8Var = this.w;
        switch (b) {
            case 0:
                if (zn8Var.P > 0.0f) {
                    if (zn8Var.O == null) {
                        zn8Var.O = new mi2(zn8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - zn8Var.P) * hl.M(24.0f));
                    zn8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    zn8Var.O.setAlpha((int) (zn8Var.P * 255.0f));
                    zn8Var.O.draw(canvas);
                    invalidate();
                }
                float f = zn8Var.P;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (zn8Var.P * hl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (zn8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (zn8Var.P > 0.0f) {
                    if (zn8Var.O == null) {
                        zn8Var.O = new mi2(zn8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - zn8Var.P) * hl.M(24.0f));
                    zn8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    zn8Var.O.setAlpha((int) (zn8Var.P * 255.0f));
                    zn8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = zn8Var.P;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (zn8Var.P * hl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (zn8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
