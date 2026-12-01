// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class x98 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x98(xa8 xa8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = xa8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                if (xa8Var.v2.getVisibility() == 0 && xa8Var.v2.getLayoutParams().width != (x = (int) (((xa8Var.q2.getX() + xa8Var.q2.getMeasuredWidth()) - xa8Var.v2.getX()) + gl.M(10.0f)))) {
                    xa8Var.v2.getLayoutParams().width = x;
                    xa8Var.v2.invalidate();
                    xa8Var.v2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (xa8Var.t1 && xa8Var.H0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - xa8Var.H0.c()) - gl.M(6.0f), 0.0f);
                    float e = xa8Var.J0.e(false, xa8Var.L0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, xa8Var.H0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar = xa8Var.H0;
                    gnVar.C = nr7.d4;
                    gnVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (xa8Var.t1 && xa8Var.G0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - xa8Var.G0.c()) - gl.M(6.0f), 0.0f);
                    float e2 = xa8Var.I0.e(false, xa8Var.K0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, xa8Var.G0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar2 = xa8Var.G0;
                    gnVar2.C = nr7.d4;
                    gnVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        xa8 xa8Var = this.b;
        switch (b) {
            case 1:
                return drawable == xa8Var.H0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == xa8Var.G0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
