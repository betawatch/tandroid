// default package

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z88 extends hl8 {
    public final /* synthetic */ u98 a;

    public z88(u98 u98Var) {
        this.a = u98Var;
    }

    @Override // hl8, nl8
    public final void A(int i) {
        u98 u98Var = this.a;
        byte b = u98Var.W0;
        r6a r6aVar = b == 1 ? u98Var.n1 : b == 4 ? (r6a) u98Var.o1.get(i) : b == 2 ? u98Var.p1 : b == 3 ? u98Var.q1 : (r6a) u98Var.m1.get(i);
        s98 s98Var = (s98) u98Var.r1.remove(r6aVar);
        if (s98Var == null) {
            return;
        }
        String o1 = u98.o1(r6aVar);
        byte b2 = u98Var.W0;
        String str = null;
        if (b2 == 1) {
            u98Var.n1 = null;
            str = h50.i("selfie", o1);
        } else if (b2 == 4) {
            str = h50.i("translation", o1);
        } else if (b2 == 2) {
            u98Var.p1 = null;
            str = h50.i("front", o1);
        } else if (b2 == 3) {
            u98Var.q1 = null;
            str = h50.i("reverse", o1);
        } else if (b2 == 0) {
            str = h50.i("files", o1);
        }
        if (str != null) {
            HashMap hashMap = u98Var.B1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = u98Var.C1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        u98Var.e2(u98Var.W0);
        u98Var.m0.removeView(s98Var);
    }

    @Override // hl8, nl8
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        u98 u98Var = this.a;
        if (i >= u98Var.m0.getChildCount()) {
            return null;
        }
        s98 s98Var = (s98) u98Var.m0.getChildAt(i);
        int[] iArr = new int[2];
        s98Var.c.getLocationInWindow(iArr);
        ol8 ol8Var = new ol8();
        ol8Var.b = iArr[0];
        ol8Var.c = iArr[1];
        ol8Var.d = u98Var.m0;
        ImageReceiver imageReceiver = s98Var.c.getImageReceiver();
        ol8Var.a = imageReceiver;
        ol8Var.e = imageReceiver.o();
        return ol8Var;
    }

    @Override // hl8, nl8
    public final String c0() {
        return this.a.W0 == 1 ? ki6.a0("PassportDeleteSelfieAlert", null, 2131747146, new Object[0]) : ki6.a0("PassportDeleteScanAlert", null, 2131747148, new Object[0]);
    }
}
