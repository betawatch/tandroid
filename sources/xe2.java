// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        uo6 uo6Var = ze2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < uo6Var.m()) {
            long j = uo6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) uo6Var.f(j)).lastSpeakTime >= 500) {
                uo6Var.l(j);
                k5 k5Var = ze2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = mj7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = dt8.o(j, "remove from speaking ", " ");
                    o.append(X1 != null ? X1.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    mj7 s1 = mj7.s1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    StringBuilder o2 = dt8.o(j, "remove from speaking ", " ");
                    o2.append(M0 != null ? M0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (uo6Var.m() > 0) {
            bm.g3(ze2Var.Q, 550L);
        }
        if (z) {
            sv7.f(ze2Var.C.a).k(sv7.z2, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
        }
    }
}
