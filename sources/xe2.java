// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xe2 implements Runnable {
    public final /* synthetic */ ze2 a;

    public xe2(ze2 ze2Var) {
        this.a = ze2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ze2 ze2Var = this.a;
        kp6 kp6Var = ze2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < kp6Var.m()) {
            long j = kp6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) kp6Var.f(j)).lastSpeakTime >= 500) {
                kp6Var.l(j);
                k5 k5Var = ze2Var.C;
                if (j > 0) {
                    TLRPC.User Z1 = pk7.u1(k5Var.a).Z1(Long.valueOf(j));
                    StringBuilder o = vu8.o(j, "remove from speaking ", " ");
                    o.append(Z1 != null ? Z1.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    pk7 u1 = pk7.u1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = u1.M0(Long.valueOf(-j));
                    StringBuilder o2 = vu8.o(j, "remove from speaking ", " ");
                    o2.append(M0 != null ? M0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (kp6Var.m() > 0) {
            bm.h3(ze2Var.Q, 550L);
        }
        if (z) {
            xw7.f(ze2Var.C.a).k(xw7.z2, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
        }
    }
}
