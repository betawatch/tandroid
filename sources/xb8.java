// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class xb8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb8(wc8 wc8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wc8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                if (wc8Var.z2.getVisibility() == 0 && wc8Var.z2.getLayoutParams().width != (x = (int) (((wc8Var.u2.getX() + wc8Var.u2.getMeasuredWidth()) - wc8Var.z2.getX()) + pl.M(10.0f)))) {
                    wc8Var.z2.getLayoutParams().width = x;
                    wc8Var.z2.invalidate();
                    wc8Var.z2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (wc8Var.x1 && wc8Var.L0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - wc8Var.L0.c()) - pl.M(6.0f), 0.0f);
                    float e = wc8Var.N0.e(false, wc8Var.P0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, wc8Var.L0.c() / 2.0f, pl.M(20.0f));
                    un unVar = wc8Var.L0;
                    unVar.C = rt7.d4;
                    unVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (wc8Var.x1 && wc8Var.K0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - wc8Var.K0.c()) - pl.M(6.0f), 0.0f);
                    float e2 = wc8Var.M0.e(false, wc8Var.O0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, wc8Var.K0.c() / 2.0f, pl.M(20.0f));
                    un unVar2 = wc8Var.K0;
                    unVar2.C = rt7.d4;
                    unVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 1:
                return drawable == wc8Var.L0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == wc8Var.K0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
