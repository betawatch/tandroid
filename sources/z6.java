// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z6 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                q7 q7Var = ((t7) obj).U;
                if (q7Var != null) {
                    q7Var.w();
                    break;
                }
                break;
            case 1:
                o oVar = (o) obj;
                View view = oVar.f;
                if (view != null) {
                    oVar.d = null;
                    view.invalidate();
                    oVar.f = null;
                    break;
                }
                break;
            case 2:
                zw1 zw1Var = (zw1) obj;
                zw1Var.m9 = null;
                zw1Var.r9 = null;
                zw1Var.q9 = null;
                zw1Var.F0.R = true;
                zw1Var.E6(false, true, 0.0f);
                ot1 ot1Var = zw1Var.d0;
                if (ot1Var != null && ot1Var.getEditField() != null) {
                    zw1Var.d0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                rs1 rs1Var = (rs1) obj;
                rs1Var.b = null;
                zw1 zw1Var2 = rs1Var.x;
                zw1Var2.m9 = null;
                zw1Var2.r9 = null;
                zw1Var2.q9 = null;
                zw1Var2.F0.R = true;
                if (zw1Var2.n9) {
                    zw1Var2.E6(false, true, 0.0f);
                } else {
                    zw1Var2.n9 = true;
                }
                ot1 ot1Var2 = zw1Var2.d0;
                if (ot1Var2 != null && ot1Var2.getEditField() != null) {
                    zw1Var2.d0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                i9 i9Var = (i9) obj;
                i9Var.k();
                i9Var.a = false;
                break;
            case 5:
                ((ra6) obj).w1.d();
                break;
            case 6:
                ((ic8) obj).m1.d();
                break;
            default:
                igd igdVar = (igd) obj;
                igdVar.getViewTreeObserver().removeOnGlobalLayoutListener(igdVar.L);
                igdVar.getViewTreeObserver().removeOnScrollChangedListener(igdVar.M);
                break;
        }
    }
}
