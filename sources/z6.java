// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                    q7Var.e();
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
                zv1Var.k9 = null;
                zv1Var.p9 = null;
                zv1Var.o9 = null;
                zv1Var.D0.R = true;
                zv1Var.x6(false, true, 0.0f);
                ps1 ps1Var = zv1Var.b0;
                if (ps1Var != null && ps1Var.getEditField() != null) {
                    zv1Var.b0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                rr1 rr1Var = (rr1) obj;
                rr1Var.b = null;
                zv1 zv1Var2 = rr1Var.x;
                zv1Var2.k9 = null;
                zv1Var2.p9 = null;
                zv1Var2.o9 = null;
                zv1Var2.D0.R = true;
                if (zv1Var2.l9) {
                    zv1Var2.x6(false, true, 0.0f);
                } else {
                    zv1Var2.l9 = true;
                }
                ps1 ps1Var2 = zv1Var2.b0;
                if (ps1Var2 != null && ps1Var2.getEditField() != null) {
                    zv1Var2.b0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                i9 i9Var = (i9) obj;
                i9Var.k();
                i9Var.a = false;
                break;
            case 5:
                ((y56) obj).u1.d();
                break;
            case 6:
                ((l78) obj).l1.d();
                break;
            default:
                h9d h9dVar = (h9d) obj;
                h9dVar.getViewTreeObserver().removeOnGlobalLayoutListener(h9dVar.I);
                h9dVar.getViewTreeObserver().removeOnScrollChangedListener(h9dVar.J);
                break;
        }
    }
}
