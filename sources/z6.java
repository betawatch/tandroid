// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                    q7Var.n();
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
                gw1 gw1Var = (gw1) obj;
                gw1Var.i9 = null;
                gw1Var.n9 = null;
                gw1Var.m9 = null;
                gw1Var.C0.R = true;
                gw1Var.y6(false, true, 0.0f);
                ts1 ts1Var = gw1Var.a0;
                if (ts1Var != null && ts1Var.getEditField() != null) {
                    gw1Var.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                wr1 wr1Var = (wr1) obj;
                wr1Var.b = null;
                gw1 gw1Var2 = wr1Var.x;
                gw1Var2.i9 = null;
                gw1Var2.n9 = null;
                gw1Var2.m9 = null;
                gw1Var2.C0.R = true;
                if (gw1Var2.j9) {
                    gw1Var2.y6(false, true, 0.0f);
                } else {
                    gw1Var2.j9 = true;
                }
                ts1 ts1Var2 = gw1Var2.a0;
                if (ts1Var2 != null && ts1Var2.getEditField() != null) {
                    gw1Var2.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                h9 h9Var = (h9) obj;
                h9Var.k();
                h9Var.a = false;
                break;
            case 5:
                ((i36) obj).s1.d();
                break;
            case 6:
                ((q38) obj).i1.d();
                break;
            default:
                i3d i3dVar = (i3d) obj;
                i3dVar.getViewTreeObserver().removeOnGlobalLayoutListener(i3dVar.I);
                i3dVar.getViewTreeObserver().removeOnScrollChangedListener(i3dVar.J);
                break;
        }
    }
}
