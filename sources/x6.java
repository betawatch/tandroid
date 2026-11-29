// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x6 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o7 o7Var = ((r7) obj).R;
                if (o7Var != null) {
                    o7Var.z();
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
                zv1 zv1Var = (zv1) obj;
                zv1Var.h9 = null;
                zv1Var.m9 = null;
                zv1Var.l9 = null;
                zv1Var.C0.R = true;
                zv1Var.y6(false, true, 0.0f);
                ns1 ns1Var = zv1Var.a0;
                if (ns1Var != null && ns1Var.getEditField() != null) {
                    zv1Var.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                pr1 pr1Var = (pr1) obj;
                pr1Var.b = null;
                zv1 zv1Var2 = pr1Var.x;
                zv1Var2.h9 = null;
                zv1Var2.m9 = null;
                zv1Var2.l9 = null;
                zv1Var2.C0.R = true;
                if (zv1Var2.i9) {
                    zv1Var2.y6(false, true, 0.0f);
                } else {
                    zv1Var2.i9 = true;
                }
                ns1 ns1Var2 = zv1Var2.a0;
                if (ns1Var2 != null && ns1Var2.getEditField() != null) {
                    zv1Var2.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                f9 f9Var = (f9) obj;
                f9Var.k();
                f9Var.a = false;
                break;
            case 5:
                ((t06) obj).I1.d();
                break;
            case 6:
                ((mz7) obj).y1.d();
                break;
            default:
                eyc eycVar = (eyc) obj;
                eycVar.getViewTreeObserver().removeOnGlobalLayoutListener(eycVar.I);
                eycVar.getViewTreeObserver().removeOnScrollChangedListener(eycVar.J);
                break;
        }
    }
}
