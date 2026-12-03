// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class xq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ xq5(yq5 yq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = yq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yq5 yq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = yq5Var.h.u;
                String str = yq5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pl.e3(new xq5(yq5Var, j, j2, (byte) 1));
                break;
            default:
                rq5 rq5Var = this.b.a;
                es7.f(rq5Var.o).k(es7.X1, rq5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
