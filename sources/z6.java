// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                rx1 rx1Var = (rx1) obj;
                rx1Var.p9 = null;
                rx1Var.u9 = null;
                rx1Var.t9 = null;
                rx1Var.G0.R = true;
                rx1Var.F6(false, true, 0.0f);
                eu1 eu1Var = rx1Var.e0;
                if (eu1Var != null && eu1Var.getEditField() != null) {
                    rx1Var.e0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                jt1 jt1Var = (jt1) obj;
                jt1Var.b = null;
                rx1 rx1Var2 = jt1Var.x;
                rx1Var2.p9 = null;
                rx1Var2.u9 = null;
                rx1Var2.t9 = null;
                rx1Var2.G0.R = true;
                if (rx1Var2.q9) {
                    rx1Var2.F6(false, true, 0.0f);
                } else {
                    rx1Var2.q9 = true;
                }
                eu1 eu1Var2 = rx1Var2.e0;
                if (eu1Var2 != null && eu1Var2.getEditField() != null) {
                    rx1Var2.e0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                i9 i9Var = (i9) obj;
                i9Var.k();
                i9Var.a = false;
                break;
            case 5:
                ((rb6) obj).x1.d();
                break;
            case 6:
                ((sd8) obj).o1.d();
                break;
            default:
                e2f e2fVar = (e2f) obj;
                e2fVar.getViewTreeObserver().removeOnGlobalLayoutListener(e2fVar.L);
                e2fVar.getViewTreeObserver().removeOnScrollChangedListener(e2fVar.M);
                break;
        }
    }
}
