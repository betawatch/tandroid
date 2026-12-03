// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                    o7Var.J();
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
                cw1 cw1Var = (cw1) obj;
                cw1Var.i9 = null;
                cw1Var.n9 = null;
                cw1Var.m9 = null;
                cw1Var.C0.R = true;
                cw1Var.y6(false, true, 0.0f);
                os1 os1Var = cw1Var.a0;
                if (os1Var != null && os1Var.getEditField() != null) {
                    cw1Var.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                rr1 rr1Var = (rr1) obj;
                rr1Var.b = null;
                cw1 cw1Var2 = rr1Var.x;
                cw1Var2.i9 = null;
                cw1Var2.n9 = null;
                cw1Var2.m9 = null;
                cw1Var2.C0.R = true;
                if (cw1Var2.j9) {
                    cw1Var2.y6(false, true, 0.0f);
                } else {
                    cw1Var2.j9 = true;
                }
                os1 os1Var2 = cw1Var2.a0;
                if (os1Var2 != null && os1Var2.getEditField() != null) {
                    cw1Var2.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                f9 f9Var = (f9) obj;
                f9Var.k();
                f9Var.a = false;
                break;
            case 5:
                ((u26) obj).M1.d();
                break;
            case 6:
                ((c28) obj).C1.d();
                break;
            default:
                l1d l1dVar = (l1d) obj;
                l1dVar.getViewTreeObserver().removeOnGlobalLayoutListener(l1dVar.I);
                l1dVar.getViewTreeObserver().removeOnScrollChangedListener(l1dVar.J);
                break;
        }
    }
}
