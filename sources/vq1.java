// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vq1 implements sh9 {
    public final /* synthetic */ zv1 a;

    public vq1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // sh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        zv1 zv1Var = this.a;
        ou1 ou1Var = zv1Var.y9;
        if ((ou1Var == null || !ou1Var.z) && !zv1Var.y7()) {
            z = ((e) zv1Var).inPreviewMode;
            if (!z && !zv1Var.tb) {
                zv1Var.S4 = true;
                if (view instanceof im1) {
                    im1 im1Var = (im1) view;
                    fc7 messageObject = im1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && im1Var.getMessageObject().D != 21 && !im1Var.getMessageObject().h5() && im1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) zv1Var).actionBar;
                            if (!aVar.C() || (zv1Var.a8() && !z2)) {
                                view2 = view;
                                zv1Var.Qa(view2, f, f2, view2 instanceof yd2 ? !((yd2) view2).N2(f) : false);
                                z3 = true;
                            } else {
                                z3 = zv1Var.X5(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof yd2) {
                                yd2 yd2Var = (yd2) view2;
                                if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().D != 27) {
                                    zv1Var.Ic(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) zv1Var).actionBar;
                if (aVar.C()) {
                }
                view2 = view;
                zv1Var.Qa(view2, f, f2, view2 instanceof yd2 ? !((yd2) view2).N2(f) : false);
                z3 = true;
                if (view2 instanceof yd2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // sh9
    public final void g() {
    }

    @Override // sh9
    public final void m(float f) {
    }
}
