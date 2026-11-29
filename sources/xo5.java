// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class xo5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yo5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ xo5(yo5 yo5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = yo5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yo5 yo5Var = this.b;
                ConcurrentHashMap concurrentHashMap = yo5Var.h.u;
                String str = yo5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                hm.c3(new xo5(yo5Var, j, j2, (byte) 1));
                break;
            default:
                ro5 ro5Var = this.b.a;
                op7.f(ro5Var.o).k(op7.X1, ro5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
