// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class yf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf4 b;

    public /* synthetic */ yf4(zf4 zf4Var, byte b) {
        this.a = b;
        this.b = zf4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if (r6 < r8) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0111 A[LOOP:1: B:81:0x0107->B:83:0x0111, LOOP_END] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        hf4 hf4Var;
        int i;
        int i2;
        byte b = this.a;
        zf4 zf4Var = this.b;
        switch (b) {
            case 0:
                zf4Var.b(false);
                break;
            default:
                boolean z = zf4Var.b;
                int i3 = zf4Var.a;
                int f = (z ? oj7.s1(i3).n4.o3 : oj7.s1(i3).n4.p3).f();
                ((ArrayList) zf4Var.e).clear();
                if (zf4Var.b && !((ArrayList) zf4Var.d).isEmpty()) {
                    hf4Var = (hf4) ((ArrayList) zf4Var.d).get(0);
                    if (hf4Var.j && hf4Var.W0 >= 1048576 && !hf4Var.a && hf4Var.Y != 3) {
                        if (hf4Var.k) {
                            long j = hf4Var.a0;
                            int i4 = hf4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((tr3) zf4Var.f).a((yf4) zf4Var.g);
                        ((tr3) zf4Var.f).c((yf4) zf4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) zf4Var.d).size()) {
                            hf4 hf4Var2 = i > 0 ? (hf4) ((ArrayList) zf4Var.d).get(i - 1) : null;
                            hf4 hf4Var3 = (hf4) ((ArrayList) zf4Var.d).get(i);
                            if (hf4Var == null || hf4Var3 == hf4Var || (hf4Var3.p0 == hf4Var.p0 && pt3.d())) {
                                if (i > 0 && !z2) {
                                    if (zf4Var.b && hf4Var2 != null && hf4Var2.j && hf4Var2.W0 >= 1048576 && hf4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && hf4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (hf4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) zf4Var.e).add(hf4Var3);
                                    } else if (hf4Var3.S && !hf4Var3.Z) {
                                        hf4Var3.j();
                                    }
                                    i5 = hf4Var3.W0;
                                }
                            } else if (hf4Var3.S && !hf4Var3.Z) {
                                hf4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) zf4Var.e).size(); i2++) {
                            ((hf4) ((ArrayList) zf4Var.e).get(i2)).p();
                        }
                        zf4Var.c = false;
                        break;
                    }
                }
                hf4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) zf4Var.d).size()) {
                }
                while (i2 < ((ArrayList) zf4Var.e).size()) {
                }
                zf4Var.c = false;
                break;
        }
    }
}
