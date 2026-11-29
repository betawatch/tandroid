// default package

import android.os.SystemClock;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zd2 implements Runnable {
    public final /* synthetic */ be2 a;

    public zd2(be2 be2Var) {
        this.a = be2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        be2 be2Var = this.a;
        zj6 zj6Var = be2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < zj6Var.m()) {
            long j = zj6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) zj6Var.f(j)).lastSpeakTime >= 500) {
                zj6Var.l(j);
                k5 k5Var = be2Var.C;
                if (j > 0) {
                    TLRPC.User Y1 = ye7.t1(k5Var.a).Y1(Long.valueOf(j));
                    ht2.x(um8.o(j, "remove from speaking ", " "), Y1 != null ? Y1.first_name : null, "GroupCall");
                    i = i2;
                } else {
                    ye7 t1 = ye7.t1(k5Var.a);
                    i = i2;
                    TLRPC.Chat N0 = t1.N0(Long.valueOf(-j));
                    ht2.x(um8.o(j, "remove from speaking ", " "), N0 != null ? N0.title : null, "GroupCall");
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (zj6Var.m() > 0) {
            hm.d3(be2Var.Q, 550L);
        }
        if (z) {
            op7.f(be2Var.C.a).k(op7.x2, Long.valueOf(be2Var.c), Long.valueOf(be2Var.b.id), Boolean.FALSE);
        }
    }
}
