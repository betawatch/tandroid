// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y6 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o7 o7Var = ((r7) obj).U;
                if (o7Var != null) {
                    o7Var.m();
                    break;
                }
                break;
            case 1:
                l lVar = (l) obj;
                View view = lVar.f;
                if (view != null) {
                    lVar.d = null;
                    view.invalidate();
                    lVar.f = null;
                    break;
                }
                break;
            case 2:
                yv1 yv1Var = (yv1) obj;
                yv1Var.p9 = null;
                yv1Var.u9 = null;
                yv1Var.t9 = null;
                yv1Var.G0.R = true;
                yv1Var.F6(false, true, 0.0f);
                rs1 rs1Var = yv1Var.e0;
                if (rs1Var != null && rs1Var.getEditField() != null) {
                    yv1Var.e0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                wr1 wr1Var = (wr1) obj;
                wr1Var.b = null;
                yv1 yv1Var2 = wr1Var.x;
                yv1Var2.p9 = null;
                yv1Var2.u9 = null;
                yv1Var2.t9 = null;
                yv1Var2.G0.R = true;
                if (yv1Var2.q9) {
                    yv1Var2.F6(false, true, 0.0f);
                } else {
                    yv1Var2.q9 = true;
                }
                rs1 rs1Var2 = yv1Var2.e0;
                if (rs1Var2 != null && rs1Var2.getEditField() != null) {
                    yv1Var2.e0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                g9 g9Var = (g9) obj;
                g9Var.l();
                g9Var.a = false;
                break;
            case 5:
                ((t56) obj).x1.d();
                break;
            case 6:
                ((y58) obj).o1.d();
                break;
            default:
                psf psfVar = (psf) obj;
                psfVar.getViewTreeObserver().removeOnGlobalLayoutListener(psfVar.L);
                psfVar.getViewTreeObserver().removeOnScrollChangedListener(psfVar.M);
                break;
        }
    }
}
