// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class wq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ wq5(xq5 xq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = xq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                xq5 xq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = xq5Var.h.u;
                String str = xq5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                ol.d3(new wq5(xq5Var, j, j2, (byte) 1));
                break;
            default:
                qq5 qq5Var = this.b.a;
                es7.f(qq5Var.o).k(es7.X1, qq5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
