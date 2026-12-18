// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vr1 implements sm9 {
    public final /* synthetic */ zw1 a;

    public vr1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // sm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        zw1 zw1Var = this.a;
        ov1 ov1Var = zw1Var.A9;
        if ((ov1Var == null || !ov1Var.z) && !zw1Var.E7()) {
            z = ((e) zw1Var).inPreviewMode;
            if (!z && !zw1Var.vb) {
                zw1Var.U4 = true;
                if (view instanceof hn1) {
                    hn1 hn1Var = (hn1) view;
                    ug7 messageObject = hn1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && hn1Var.getMessageObject().D != 21 && !hn1Var.getMessageObject().c5() && hn1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) zw1Var).actionBar;
                            if (!aVar.B() || (zw1Var.f8() && !z2)) {
                                view2 = view;
                                zw1Var.Va(view2, f, f2, view2 instanceof bf2 ? !((bf2) view2).F2(f) : false);
                                z3 = true;
                            } else {
                                z3 = zw1Var.e6(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof bf2) {
                                bf2 bf2Var = (bf2) view2;
                                if (bf2Var.getMessageObject() != null && bf2Var.getMessageObject().D != 27) {
                                    zw1Var.Lc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) zw1Var).actionBar;
                if (aVar.B()) {
                }
                view2 = view;
                zw1Var.Va(view2, f, f2, view2 instanceof bf2 ? !((bf2) view2).F2(f) : false);
                z3 = true;
                if (view2 instanceof bf2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // sm9
    public final void e() {
    }

    @Override // sm9
    public final void j(float f) {
    }
}
