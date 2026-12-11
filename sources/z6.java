// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                    q7Var.u();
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
                hw1 hw1Var = (hw1) obj;
                hw1Var.i9 = null;
                hw1Var.n9 = null;
                hw1Var.m9 = null;
                hw1Var.C0.R = true;
                hw1Var.z6(false, true, 0.0f);
                ws1 ws1Var = hw1Var.a0;
                if (ws1Var != null && ws1Var.getEditField() != null) {
                    hw1Var.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                zr1 zr1Var = (zr1) obj;
                zr1Var.b = null;
                hw1 hw1Var2 = zr1Var.x;
                hw1Var2.i9 = null;
                hw1Var2.n9 = null;
                hw1Var2.m9 = null;
                hw1Var2.C0.R = true;
                if (hw1Var2.j9) {
                    hw1Var2.z6(false, true, 0.0f);
                } else {
                    hw1Var2.j9 = true;
                }
                ws1 ws1Var2 = hw1Var2.a0;
                if (ws1Var2 != null && ws1Var2.getEditField() != null) {
                    hw1Var2.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                h9 h9Var = (h9) obj;
                h9Var.k();
                h9Var.a = false;
                break;
            case 5:
                ((l46) obj).s1.d();
                break;
            case 6:
                ((m48) obj).i1.d();
                break;
            default:
                t3d t3dVar = (t3d) obj;
                t3dVar.getViewTreeObserver().removeOnGlobalLayoutListener(t3dVar.I);
                t3dVar.getViewTreeObserver().removeOnScrollChangedListener(t3dVar.J);
                break;
        }
    }
}
