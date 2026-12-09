// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                q7 q7Var = ((t7) obj).R;
                if (q7Var != null) {
                    q7Var.r();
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
                kw1 kw1Var = (kw1) obj;
                kw1Var.i9 = null;
                kw1Var.n9 = null;
                kw1Var.m9 = null;
                kw1Var.C0.R = true;
                kw1Var.y6(false, true, 0.0f);
                ys1 ys1Var = kw1Var.a0;
                if (ys1Var != null && ys1Var.getEditField() != null) {
                    kw1Var.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                bs1 bs1Var = (bs1) obj;
                bs1Var.b = null;
                kw1 kw1Var2 = bs1Var.x;
                kw1Var2.i9 = null;
                kw1Var2.n9 = null;
                kw1Var2.m9 = null;
                kw1Var2.C0.R = true;
                if (kw1Var2.j9) {
                    kw1Var2.y6(false, true, 0.0f);
                } else {
                    kw1Var2.j9 = true;
                }
                ys1 ys1Var2 = kw1Var2.a0;
                if (ys1Var2 != null && ys1Var2.getEditField() != null) {
                    kw1Var2.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                h9 h9Var = (h9) obj;
                h9Var.k();
                h9Var.a = false;
                break;
            case 5:
                ((o46) obj).s1.d();
                break;
            case 6:
                ((y48) obj).i1.d();
                break;
            default:
                d4d d4dVar = (d4d) obj;
                d4dVar.getViewTreeObserver().removeOnGlobalLayoutListener(d4dVar.I);
                d4dVar.getViewTreeObserver().removeOnScrollChangedListener(d4dVar.J);
                break;
        }
    }
}
