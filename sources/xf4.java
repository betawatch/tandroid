// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf4 b;

    public /* synthetic */ xf4(yf4 yf4Var, byte b) {
        this.a = b;
        this.b = yf4Var;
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
        gf4 gf4Var;
        int i;
        int i2;
        byte b = this.a;
        yf4 yf4Var = this.b;
        switch (b) {
            case 0:
                yf4Var.b(false);
                break;
            default:
                boolean z = yf4Var.b;
                int i3 = yf4Var.a;
                int f = (z ? lj7.s1(i3).n4.o3 : lj7.s1(i3).n4.p3).f();
                ((ArrayList) yf4Var.e).clear();
                if (yf4Var.b && !((ArrayList) yf4Var.d).isEmpty()) {
                    gf4Var = (gf4) ((ArrayList) yf4Var.d).get(0);
                    if (gf4Var.j && gf4Var.W0 >= 1048576 && !gf4Var.a && gf4Var.Y != 3) {
                        if (gf4Var.k) {
                            long j = gf4Var.a0;
                            int i4 = gf4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((sr3) yf4Var.f).a((xf4) yf4Var.g);
                        ((sr3) yf4Var.f).c((xf4) yf4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) yf4Var.d).size()) {
                            gf4 gf4Var2 = i > 0 ? (gf4) ((ArrayList) yf4Var.d).get(i - 1) : null;
                            gf4 gf4Var3 = (gf4) ((ArrayList) yf4Var.d).get(i);
                            if (gf4Var == null || gf4Var3 == gf4Var || (gf4Var3.p0 == gf4Var.p0 && ot3.d())) {
                                if (i > 0 && !z2) {
                                    if (yf4Var.b && gf4Var2 != null && gf4Var2.j && gf4Var2.W0 >= 1048576 && gf4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && gf4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (gf4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) yf4Var.e).add(gf4Var3);
                                    } else if (gf4Var3.S && !gf4Var3.Z) {
                                        gf4Var3.j();
                                    }
                                    i5 = gf4Var3.W0;
                                }
                            } else if (gf4Var3.S && !gf4Var3.Z) {
                                gf4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) yf4Var.e).size(); i2++) {
                            ((gf4) ((ArrayList) yf4Var.e).get(i2)).p();
                        }
                        yf4Var.c = false;
                        break;
                    }
                }
                gf4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) yf4Var.d).size()) {
                }
                while (i2 < ((ArrayList) yf4Var.e).size()) {
                }
                yf4Var.c = false;
                break;
        }
    }
}
