// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class yw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix9 b;
    public final /* synthetic */ cz9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ yw9(ix9 ix9Var, cz9 cz9Var, long j, byte b) {
        this.a = b;
        this.b = ix9Var;
        this.c = cz9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ix9 ix9Var = this.b;
                ix9Var.c.post(new yw9(ix9Var, this.c, this.d, (byte) 1));
                break;
            default:
                ix9 ix9Var2 = this.b;
                cz9 cz9Var = this.c;
                long j = this.d;
                if (ix9Var2.V && ix9Var2.F == cz9Var) {
                    ix9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + ix9.y(j));
                    iz9 iz9Var = (iz9) ix9Var2.k.b;
                    Handler handler = iz9Var.i;
                    nk4 nk4Var = iz9Var.d;
                    Objects.requireNonNull(nk4Var);
                    handler.post(new zy9(nk4Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
