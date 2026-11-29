// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq9 b;
    public final /* synthetic */ ur9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ yp9(iq9 iq9Var, ur9 ur9Var, long j, byte b) {
        this.a = b;
        this.b = iq9Var;
        this.c = ur9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                iq9 iq9Var = this.b;
                iq9Var.c.post(new yp9(iq9Var, this.c, this.d, (byte) 1));
                break;
            default:
                iq9 iq9Var2 = this.b;
                ur9 ur9Var = this.c;
                long j = this.d;
                if (iq9Var2.U && iq9Var2.F == ur9Var) {
                    iq9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + iq9.x(j));
                    bs9 bs9Var = (bs9) iq9Var2.k.b;
                    Handler handler = bs9Var.i;
                    dj4 dj4Var = bs9Var.d;
                    Objects.requireNonNull(dj4Var);
                    handler.post(new j89(dj4Var, (byte) 19));
                    break;
                }
                break;
        }
    }
}
