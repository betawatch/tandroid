// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yq1 implements vf9 {
    public final /* synthetic */ gw1 a;

    public yq1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // vf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        gw1 gw1Var = this.a;
        vu1 vu1Var = gw1Var.w9;
        if ((vu1Var == null || !vu1Var.z) && !gw1Var.x7()) {
            z = ((e) gw1Var).inPreviewMode;
            if (!z && !gw1Var.rb) {
                gw1Var.R4 = true;
                if (view instanceof lm1) {
                    lm1 lm1Var = (lm1) view;
                    bb7 messageObject = lm1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && lm1Var.getMessageObject().D != 21 && !lm1Var.getMessageObject().Z4() && lm1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) gw1Var).actionBar;
                            if (!aVar.C() || (gw1Var.Y7() && !z2)) {
                                view2 = view;
                                gw1Var.Oa(view2, f, f2, view2 instanceof yd2 ? !((yd2) view2).E2(f) : false);
                                z3 = true;
                            } else {
                                z3 = gw1Var.X5(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof yd2) {
                                yd2 yd2Var = (yd2) view2;
                                if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().D != 27) {
                                    gw1Var.Ec(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) gw1Var).actionBar;
                if (aVar.C()) {
                }
                view2 = view;
                gw1Var.Oa(view2, f, f2, view2 instanceof yd2 ? !((yd2) view2).E2(f) : false);
                z3 = true;
                if (view2 instanceof yd2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // vf9
    public final void e() {
    }

    @Override // vf9
    public final void h(float f) {
    }
}
