// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class vf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf4 b;

    public /* synthetic */ vf4(wf4 wf4Var, byte b) {
        this.a = b;
        this.b = wf4Var;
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
        ef4 ef4Var;
        int i;
        int i2;
        byte b = this.a;
        wf4 wf4Var = this.b;
        switch (b) {
            case 0:
                wf4Var.b(false);
                break;
            default:
                boolean z = wf4Var.b;
                int i3 = wf4Var.a;
                int f = (z ? ij7.s1(i3).n4.o3 : ij7.s1(i3).n4.p3).f();
                ((ArrayList) wf4Var.e).clear();
                if (wf4Var.b && !((ArrayList) wf4Var.d).isEmpty()) {
                    ef4Var = (ef4) ((ArrayList) wf4Var.d).get(0);
                    if (ef4Var.j && ef4Var.W0 >= 1048576 && !ef4Var.a && ef4Var.Y != 3) {
                        if (ef4Var.k) {
                            long j = ef4Var.a0;
                            int i4 = ef4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((qr3) wf4Var.f).a((vf4) wf4Var.g);
                        ((qr3) wf4Var.f).c((vf4) wf4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) wf4Var.d).size()) {
                            ef4 ef4Var2 = i > 0 ? (ef4) ((ArrayList) wf4Var.d).get(i - 1) : null;
                            ef4 ef4Var3 = (ef4) ((ArrayList) wf4Var.d).get(i);
                            if (ef4Var == null || ef4Var3 == ef4Var || (ef4Var3.p0 == ef4Var.p0 && mt3.d())) {
                                if (i > 0 && !z2) {
                                    if (wf4Var.b && ef4Var2 != null && ef4Var2.j && ef4Var2.W0 >= 1048576 && ef4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && ef4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (ef4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) wf4Var.e).add(ef4Var3);
                                    } else if (ef4Var3.S && !ef4Var3.Z) {
                                        ef4Var3.j();
                                    }
                                    i5 = ef4Var3.W0;
                                }
                            } else if (ef4Var3.S && !ef4Var3.Z) {
                                ef4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) wf4Var.e).size(); i2++) {
                            ((ef4) ((ArrayList) wf4Var.e).get(i2)).p();
                        }
                        wf4Var.c = false;
                        break;
                    }
                }
                ef4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) wf4Var.d).size()) {
                }
                while (i2 < ((ArrayList) wf4Var.e).size()) {
                }
                wf4Var.c = false;
                break;
        }
    }
}
