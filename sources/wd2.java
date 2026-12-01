// default package

import android.os.SystemClock;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class wd2 implements Runnable {
    public final /* synthetic */ yd2 a;

    public wd2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        yd2 yd2Var = this.a;
        fl6 fl6Var = yd2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < fl6Var.m()) {
            long j = fl6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) fl6Var.f(j)).lastSpeakTime >= 500) {
                fl6Var.l(j);
                k5 k5Var = yd2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = fg7.s1(k5Var.a).X1(Long.valueOf(j));
                    et2.w(zo8.o(j, "remove from speaking ", " "), X1 != null ? X1.first_name : null, "GroupCall");
                    i = i2;
                } else {
                    fg7 s1 = fg7.s1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    et2.w(zo8.o(j, "remove from speaking ", " "), M0 != null ? M0.title : null, "GroupCall");
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (fl6Var.m() > 0) {
            gl.e3(yd2Var.Q, 550L);
        }
        if (z) {
            or7.f(yd2Var.C.a).k(or7.x2, Long.valueOf(yd2Var.c), Long.valueOf(yd2Var.b.id), Boolean.FALSE);
        }
    }
}
