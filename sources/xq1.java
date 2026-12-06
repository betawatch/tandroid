// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xq1 implements td9 {
    public final /* synthetic */ gw1 a;

    public xq1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // td9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        gw1 gw1Var = this.a;
        vu1 vu1Var = gw1Var.w9;
        if ((vu1Var == null || !vu1Var.z) && !gw1Var.A7()) {
            z = ((e) gw1Var).inPreviewMode;
            if (!z && !gw1Var.ob) {
                gw1Var.R4 = true;
                if (view instanceof km1) {
                    km1 km1Var = (km1) view;
                    k97 messageObject = km1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && km1Var.getMessageObject().D != 21 && !km1Var.getMessageObject().X4() && km1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) gw1Var).actionBar;
                            if (!aVar.C() || (gw1Var.b8() && !z2)) {
                                view2 = view;
                                gw1Var.Ra(view2, f, f2, view2 instanceof qd2 ? !((qd2) view2).C2(f) : false);
                                z3 = true;
                            } else {
                                z3 = gw1Var.Y5(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof qd2) {
                                qd2 qd2Var = (qd2) view2;
                                if (qd2Var.getMessageObject() != null && qd2Var.getMessageObject().D != 27) {
                                    gw1Var.Gc(i);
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
                gw1Var.Ra(view2, f, f2, view2 instanceof qd2 ? !((qd2) view2).C2(f) : false);
                z3 = true;
                if (view2 instanceof qd2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // td9
    public final void j() {
    }

    @Override // td9
    public final void o(float f) {
    }
}
