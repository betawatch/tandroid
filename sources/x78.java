// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class x78 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x88 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x78(x88 x88Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = x88Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                if (x88Var.v2.getVisibility() == 0 && x88Var.v2.getLayoutParams().width != (x = (int) (((x88Var.q2.getX() + x88Var.q2.getMeasuredWidth()) - x88Var.v2.getX()) + hm.L(10.0f)))) {
                    x88Var.v2.getLayoutParams().width = x;
                    x88Var.v2.invalidate();
                    x88Var.v2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (x88Var.t1 && x88Var.H0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - x88Var.H0.c()) - hm.L(6.0f), 0.0f);
                    float e = x88Var.J0.e(false, x88Var.L0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, x88Var.H0.c() / 2.0f, hm.L(20.0f));
                    io ioVar = x88Var.H0;
                    ioVar.C = op7.d4;
                    ioVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (x88Var.t1 && x88Var.G0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - x88Var.G0.c()) - hm.L(6.0f), 0.0f);
                    float e2 = x88Var.I0.e(false, x88Var.K0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, x88Var.G0.c() / 2.0f, hm.L(20.0f));
                    io ioVar2 = x88Var.G0;
                    ioVar2.C = op7.d4;
                    ioVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 1:
                return drawable == x88Var.H0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == x88Var.G0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
