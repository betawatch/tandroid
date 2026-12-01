// default package

import android.os.SystemClock;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        gl6 gl6Var = yd2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < gl6Var.m()) {
            long j = gl6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) gl6Var.f(j)).lastSpeakTime >= 500) {
                gl6Var.l(j);
                k5 k5Var = yd2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = fg7.s1(k5Var.a).X1(Long.valueOf(j));
                    et2.w(yo8.o(j, "remove from speaking ", " "), X1 != null ? X1.first_name : null, "GroupCall");
                    i = i2;
                } else {
                    fg7 s1 = fg7.s1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    et2.w(yo8.o(j, "remove from speaking ", " "), M0 != null ? M0.title : null, "GroupCall");
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (gl6Var.m() > 0) {
            gl.e3(yd2Var.Q, 550L);
        }
        if (z) {
            nr7.f(yd2Var.C.a).k(nr7.x2, Long.valueOf(yd2Var.c), Long.valueOf(yd2Var.b.id), Boolean.FALSE);
        }
    }
}
