// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class vq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ vq5(wq5 wq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = wq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wq5 wq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = wq5Var.h.u;
                String str = wq5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                ol.d3(new vq5(wq5Var, j, j2, (byte) 1));
                break;
            default:
                pq5 pq5Var = this.b.a;
                ds7.f(pq5Var.o).k(ds7.X1, pq5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
