// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class vd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd4 b;

    public /* synthetic */ vd4(wd4 wd4Var, byte b) {
        this.a = b;
        this.b = wd4Var;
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
        ed4 ed4Var;
        int i;
        int i2;
        byte b = this.a;
        wd4 wd4Var = this.b;
        switch (b) {
            case 0:
                wd4Var.b(false);
                break;
            default:
                boolean z = wd4Var.b;
                int i3 = wd4Var.a;
                int f = (z ? fg7.s1(i3).l4.o3 : fg7.s1(i3).l4.p3).f();
                ((ArrayList) wd4Var.e).clear();
                if (wd4Var.b && !((ArrayList) wd4Var.d).isEmpty()) {
                    ed4Var = (ed4) ((ArrayList) wd4Var.d).get(0);
                    if (ed4Var.j && ed4Var.W0 >= 1048576 && !ed4Var.a && ed4Var.Y != 3) {
                        if (ed4Var.k) {
                            long j = ed4Var.a0;
                            int i4 = ed4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((zp3) wd4Var.f).a((vd4) wd4Var.g);
                        ((zp3) wd4Var.f).d((vd4) wd4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) wd4Var.d).size()) {
                            ed4 ed4Var2 = i > 0 ? (ed4) ((ArrayList) wd4Var.d).get(i - 1) : null;
                            ed4 ed4Var3 = (ed4) ((ArrayList) wd4Var.d).get(i);
                            if (ed4Var == null || ed4Var3 == ed4Var || (ed4Var3.p0 == ed4Var.p0 && wr3.d())) {
                                if (i > 0 && !z2) {
                                    if (wd4Var.b && ed4Var2 != null && ed4Var2.j && ed4Var2.W0 >= 1048576 && ed4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && ed4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (ed4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) wd4Var.e).add(ed4Var3);
                                    } else if (ed4Var3.S && !ed4Var3.Z) {
                                        ed4Var3.j();
                                    }
                                    i5 = ed4Var3.W0;
                                }
                            } else if (ed4Var3.S && !ed4Var3.Z) {
                                ed4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) wd4Var.e).size(); i2++) {
                            ((ed4) ((ArrayList) wd4Var.e).get(i2)).p();
                        }
                        wd4Var.c = false;
                        break;
                    }
                }
                ed4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) wd4Var.d).size()) {
                }
                while (i2 < ((ArrayList) wd4Var.e).size()) {
                }
                wd4Var.c = false;
                break;
        }
    }
}
