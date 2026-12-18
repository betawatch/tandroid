// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zf2 implements Runnable {
    public final /* synthetic */ bg2 a;

    public zf2(bg2 bg2Var) {
        this.a = bg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        bg2 bg2Var = this.a;
        cu6 cu6Var = bg2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < cu6Var.m()) {
            long j = cu6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) cu6Var.f(j)).lastSpeakTime >= 500) {
                cu6Var.l(j);
                k5 k5Var = bg2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = ep7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = wz8.o(j, "remove from speaking ", " ");
                    o.append(X1 != null ? X1.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    ep7 s1 = ep7.s1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    StringBuilder o2 = wz8.o(j, "remove from speaking ", " ");
                    o2.append(M0 != null ? M0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (cu6Var.m() > 0) {
            cm.g3(bg2Var.Q, 550L);
        }
        if (z) {
            v18.f(bg2Var.C.a).k(v18.z2, Long.valueOf(bg2Var.c), Long.valueOf(bg2Var.b.id), Boolean.FALSE);
        }
    }
}
