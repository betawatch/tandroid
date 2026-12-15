// default package

import android.os.SystemClock;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r b;

    public /* synthetic */ yw5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        by9 by9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                by9 by9Var2 = rVar.S;
                if (by9Var2 != null && by9Var2.a == 3) {
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    long j = rVar.I0;
                    if (j == 0 || elapsedRealtimeNanos - j >= 70000000) {
                        rVar.B();
                        break;
                    }
                }
                break;
            case 1:
                int i = r.N0;
                rVar.k();
                break;
            default:
                int i2 = r.N0;
                cy9 cy9Var = rVar.Q;
                if (cy9Var != null && (by9Var = rVar.S) != null) {
                    if (by9Var.a != 3) {
                        if (by9Var.e) {
                            cy9Var.p();
                            break;
                        }
                    } else {
                        rVar.r();
                        break;
                    }
                }
                break;
        }
    }
}
