// default package

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                bw1 bw1Var = (bw1) obj;
                bw1Var.i9 = null;
                bw1Var.n9 = null;
                bw1Var.m9 = null;
                bw1Var.C0.R = true;
                bw1Var.y6(false, true, 0.0f);
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null && ns1Var.getEditField() != null) {
                    bw1Var.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 3:
                qr1 qr1Var = (qr1) obj;
                qr1Var.b = null;
                bw1 bw1Var2 = qr1Var.x;
                bw1Var2.i9 = null;
                bw1Var2.n9 = null;
                bw1Var2.m9 = null;
                bw1Var2.C0.R = true;
                if (bw1Var2.j9) {
                    bw1Var2.y6(false, true, 0.0f);
                } else {
                    bw1Var2.j9 = true;
                }
                ns1 ns1Var2 = bw1Var2.a0;
                if (ns1Var2 != null && ns1Var2.getEditField() != null) {
                    bw1Var2.a0.getEditField().setAllowDrawCursor(true);
                    break;
                }
                break;
            case 4:
                f9 f9Var = (f9) obj;
                f9Var.k();
                f9Var.a = false;
                break;
            case 5:
                ((s26) obj).M1.d();
                break;
            case 6:
                ((b28) obj).C1.d();
                break;
            default:
                k1d k1dVar = (k1d) obj;
                k1dVar.getViewTreeObserver().removeOnGlobalLayoutListener(k1dVar.I);
                k1dVar.getViewTreeObserver().removeOnScrollChangedListener(k1dVar.J);
                break;
        }
    }
}
