// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                    q7Var.q();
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
                wx1 wx1Var = (wx1) obj;
                wx1Var.o9 = null;
                wx1Var.t9 = null;
                wx1Var.s9 = null;
                wx1Var.G0.R = true;
                wx1Var.E6(false, true, 0.0f);
                ju1 ju1Var = wx1Var.e0;
                if (ju1Var != null && ju1Var.getEditField() != null) {
                    wx1Var.e0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                nt1 nt1Var = (nt1) obj;
                nt1Var.b = null;
                wx1 wx1Var2 = nt1Var.x;
                wx1Var2.o9 = null;
                wx1Var2.t9 = null;
                wx1Var2.s9 = null;
                wx1Var2.G0.R = true;
                if (wx1Var2.p9) {
                    wx1Var2.E6(false, true, 0.0f);
                } else {
                    wx1Var2.p9 = true;
                }
                ju1 ju1Var2 = wx1Var2.e0;
                if (ju1Var2 != null && ju1Var2.getEditField() != null) {
                    wx1Var2.e0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                i9 i9Var = (i9) obj;
                i9Var.k();
                i9Var.a = false;
                break;
            case 5:
                ((wb6) obj).x1.d();
                break;
            case 6:
                ((xc8) obj).o1.d();
                break;
            default:
                nhd nhdVar = (nhd) obj;
                nhdVar.getViewTreeObserver().removeOnGlobalLayoutListener(nhdVar.L);
                nhdVar.getViewTreeObserver().removeOnScrollChangedListener(nhdVar.M);
                break;
        }
    }
}
