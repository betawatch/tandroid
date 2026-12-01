// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                    o7Var.z0();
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
                ov1 ov1Var = (ov1) obj;
                ov1Var.i9 = null;
                ov1Var.n9 = null;
                ov1Var.m9 = null;
                ov1Var.C0.R = true;
                ov1Var.y6(false, true, 0.0f);
                as1 as1Var = ov1Var.a0;
                if (as1Var != null && as1Var.getEditField() != null) {
                    ov1Var.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                dr1 dr1Var = (dr1) obj;
                dr1Var.b = null;
                ov1 ov1Var2 = dr1Var.x;
                ov1Var2.i9 = null;
                ov1Var2.n9 = null;
                ov1Var2.m9 = null;
                ov1Var2.C0.R = true;
                if (ov1Var2.j9) {
                    ov1Var2.y6(false, true, 0.0f);
                } else {
                    ov1Var2.j9 = true;
                }
                as1 as1Var2 = ov1Var2.a0;
                if (as1Var2 != null && as1Var2.getEditField() != null) {
                    ov1Var2.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                f9 f9Var = (f9) obj;
                f9Var.k();
                f9Var.a = false;
                break;
            case 5:
                ((y16) obj).I1.d();
                break;
            case 6:
                ((m18) obj).y1.d();
                break;
            default:
                q0d q0dVar = (q0d) obj;
                q0dVar.getViewTreeObserver().removeOnGlobalLayoutListener(q0dVar.I);
                q0dVar.getViewTreeObserver().removeOnScrollChangedListener(q0dVar.J);
                break;
        }
    }
}
