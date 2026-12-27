// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                    q7Var.d();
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
                qx1 qx1Var = (qx1) obj;
                qx1Var.p9 = null;
                qx1Var.u9 = null;
                qx1Var.t9 = null;
                qx1Var.G0.R = true;
                qx1Var.F6(false, true, 0.0f);
                du1 du1Var = qx1Var.e0;
                if (du1Var != null && du1Var.getEditField() != null) {
                    qx1Var.e0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                it1 it1Var = (it1) obj;
                it1Var.b = null;
                qx1 qx1Var2 = it1Var.x;
                qx1Var2.p9 = null;
                qx1Var2.u9 = null;
                qx1Var2.t9 = null;
                qx1Var2.G0.R = true;
                if (qx1Var2.q9) {
                    qx1Var2.F6(false, true, 0.0f);
                } else {
                    qx1Var2.q9 = true;
                }
                du1 du1Var2 = qx1Var2.e0;
                if (du1Var2 != null && du1Var2.getEditField() != null) {
                    qx1Var2.e0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                i9 i9Var = (i9) obj;
                i9Var.k();
                i9Var.a = false;
                break;
            case 5:
                ((pb6) obj).x1.d();
                break;
            case 6:
                ((sc8) obj).o1.d();
                break;
            default:
                p0f p0fVar = (p0f) obj;
                p0fVar.getViewTreeObserver().removeOnGlobalLayoutListener(p0fVar.L);
                p0fVar.getViewTreeObserver().removeOnScrollChangedListener(p0fVar.M);
                break;
        }
    }
}
