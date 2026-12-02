// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class y98 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y98(ya8 ya8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ya8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                if (ya8Var.v2.getVisibility() == 0 && ya8Var.v2.getLayoutParams().width != (x = (int) (((ya8Var.q2.getX() + ya8Var.q2.getMeasuredWidth()) - ya8Var.v2.getX()) + gl.M(10.0f)))) {
                    ya8Var.v2.getLayoutParams().width = x;
                    ya8Var.v2.invalidate();
                    ya8Var.v2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (ya8Var.t1 && ya8Var.H0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ya8Var.H0.c()) - gl.M(6.0f), 0.0f);
                    float e = ya8Var.J0.e(false, ya8Var.L0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, ya8Var.H0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar = ya8Var.H0;
                    gnVar.C = or7.d4;
                    gnVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (ya8Var.t1 && ya8Var.G0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ya8Var.G0.c()) - gl.M(6.0f), 0.0f);
                    float e2 = ya8Var.I0.e(false, ya8Var.K0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, ya8Var.G0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar2 = ya8Var.G0;
                    gnVar2.C = or7.d4;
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
        ya8 ya8Var = this.b;
        switch (b) {
            case 1:
                return drawable == ya8Var.H0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == ya8Var.G0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
