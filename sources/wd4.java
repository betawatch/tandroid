// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd4 b;

    public /* synthetic */ wd4(xd4 xd4Var, byte b) {
        this.a = b;
        this.b = xd4Var;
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
        fd4 fd4Var;
        int i;
        int i2;
        byte b = this.a;
        xd4 xd4Var = this.b;
        switch (b) {
            case 0:
                xd4Var.b(false);
                break;
            default:
                boolean z = xd4Var.b;
                int i3 = xd4Var.a;
                int f = (z ? fg7.s1(i3).l4.o3 : fg7.s1(i3).l4.p3).f();
                ((ArrayList) xd4Var.e).clear();
                if (xd4Var.b && !((ArrayList) xd4Var.d).isEmpty()) {
                    fd4Var = (fd4) ((ArrayList) xd4Var.d).get(0);
                    if (fd4Var.j && fd4Var.W0 >= 1048576 && !fd4Var.a && fd4Var.Y != 3) {
                        if (fd4Var.k) {
                            long j = fd4Var.a0;
                            int i4 = fd4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((aq3) xd4Var.f).a((wd4) xd4Var.g);
                        ((aq3) xd4Var.f).d((wd4) xd4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) xd4Var.d).size()) {
                            fd4 fd4Var2 = i > 0 ? (fd4) ((ArrayList) xd4Var.d).get(i - 1) : null;
                            fd4 fd4Var3 = (fd4) ((ArrayList) xd4Var.d).get(i);
                            if (fd4Var == null || fd4Var3 == fd4Var || (fd4Var3.p0 == fd4Var.p0 && xr3.d())) {
                                if (i > 0 && !z2) {
                                    if (xd4Var.b && fd4Var2 != null && fd4Var2.j && fd4Var2.W0 >= 1048576 && fd4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && fd4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (fd4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) xd4Var.e).add(fd4Var3);
                                    } else if (fd4Var3.S && !fd4Var3.Z) {
                                        fd4Var3.j();
                                    }
                                    i5 = fd4Var3.W0;
                                }
                            } else if (fd4Var3.S && !fd4Var3.Z) {
                                fd4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) xd4Var.e).size(); i2++) {
                            ((fd4) ((ArrayList) xd4Var.e).get(i2)).p();
                        }
                        xd4Var.c = false;
                        break;
                    }
                }
                fd4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) xd4Var.d).size()) {
                }
                while (i2 < ((ArrayList) xd4Var.e).size()) {
                }
                xd4Var.c = false;
                break;
        }
    }
}
