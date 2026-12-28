// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ x40(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o4f o4fVar;
        byte b = this.a;
        long j = this.c;
        long j2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                j50 j50Var = (j50) obj;
                if (j50Var.G == 7) {
                    long j3 = ((j2 - j) * 48000) / 1000;
                    j50Var.p = j3;
                    j50Var.r = 0L;
                    j50Var.s = j50.t(j3);
                    j50Var.j();
                    break;
                }
                break;
            case 1:
                j50 j50Var2 = (j50) ((n40) obj).c;
                if (j2 == j50Var2.o) {
                    j50Var2.n = null;
                    j50Var2.p += j;
                    j50Var2.q = 0L;
                    j50Var2.i.removeCallbacks(j50Var2.D);
                    int i = j50Var2.G;
                    if (i != 10) {
                        if (i != 9) {
                            if (!j50Var2.v) {
                                if (i == 4) {
                                    j50Var2.p();
                                    break;
                                }
                            } else {
                                j50Var2.v = false;
                                j50Var2.j();
                                break;
                            }
                        } else {
                            j50Var2.c();
                            j50Var2.v();
                            break;
                        }
                    } else {
                        j50Var2.c();
                        j50Var2.v();
                        j50Var2.m("cancelled");
                        break;
                    }
                }
                break;
            case 2:
                ((ab2) obj).r0(j2, j);
                break;
            case 3:
                ((mq3) obj).f(j2, Math.max(120L, j - j2));
                break;
            case 4:
                gj7 gj7Var = (gj7) obj;
                xo6 xo6Var = gj7Var.O1;
                HashMap hashMap = gj7Var.Q1;
                if (j2 == 0) {
                    zi7 zi7Var = (zi7) xo6Var.f(j);
                    if (zi7Var != null) {
                        gj7Var.P(zi7Var);
                        gj7Var.N1.remove(zi7Var);
                        xo6Var.l(j);
                        break;
                    }
                } else {
                    String str = j + "_" + j2;
                    zi7 zi7Var2 = (zi7) hashMap.get(str);
                    if (zi7Var2 != null) {
                        gj7Var.P(zi7Var2);
                        gj7Var.P1.remove(zi7Var2);
                        hashMap.remove(str);
                        break;
                    }
                }
                break;
            default:
                yuf yufVar = (yuf) obj;
                yufVar.h = j2;
                yufVar.n = j;
                xa xaVar = yufVar.a;
                if (xaVar != null && (o4fVar = xaVar.j3) != null && xaVar.K) {
                    o4fVar.O(true);
                    break;
                }
                break;
        }
    }
}
