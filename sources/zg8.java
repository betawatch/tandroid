// default package

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zg8 extends wt8 {
    public final /* synthetic */ wh8 a;

    public zg8(wh8 wh8Var) {
        this.a = wh8Var;
    }

    @Override // wt8, cu8
    public final void A(int i) {
        wh8 wh8Var = this.a;
        byte b = wh8Var.W0;
        tga tgaVar = b == 1 ? wh8Var.n1 : b == 4 ? (tga) wh8Var.o1.get(i) : b == 2 ? wh8Var.p1 : b == 3 ? wh8Var.q1 : (tga) wh8Var.m1.get(i);
        uh8 uh8Var = (uh8) wh8Var.r1.remove(tgaVar);
        if (uh8Var == null) {
            return;
        }
        String o1 = wh8.o1(tgaVar);
        byte b2 = wh8Var.W0;
        String str = null;
        if (b2 == 1) {
            wh8Var.n1 = null;
            str = y50.i("selfie", o1);
        } else if (b2 == 4) {
            str = y50.i("translation", o1);
        } else if (b2 == 2) {
            wh8Var.p1 = null;
            str = y50.i("front", o1);
        } else if (b2 == 3) {
            wh8Var.q1 = null;
            str = y50.i("reverse", o1);
        } else if (b2 == 0) {
            str = y50.i("files", o1);
        }
        if (str != null) {
            HashMap hashMap = wh8Var.B1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = wh8Var.C1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        wh8Var.e2(wh8Var.W0);
        wh8Var.m0.removeView(uh8Var);
    }

    @Override // wt8, cu8
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        wh8 wh8Var = this.a;
        if (i >= wh8Var.m0.getChildCount()) {
            return null;
        }
        uh8 uh8Var = (uh8) wh8Var.m0.getChildAt(i);
        int[] iArr = new int[2];
        uh8Var.c.getLocationInWindow(iArr);
        du8 du8Var = new du8();
        du8Var.b = iArr[0];
        du8Var.c = iArr[1];
        du8Var.d = wh8Var.m0;
        ImageReceiver imageReceiver = uh8Var.c.getImageReceiver();
        du8Var.a = imageReceiver;
        du8Var.e = imageReceiver.o();
        return du8Var;
    }

    @Override // wt8, cu8
    public final String c0() {
        return this.a.W0 == 1 ? xo6.a0("PassportDeleteSelfieAlert", null, 2131747143, new Object[0]) : xo6.a0("PassportDeleteScanAlert", null, 2131747145, new Object[0]);
    }
}
