// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class zt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ zt5(au5 au5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = au5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                au5 au5Var = this.b;
                ConcurrentHashMap concurrentHashMap = au5Var.h.u;
                String str = au5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.g3(new zt5(au5Var, j, j2, (byte) 1));
                break;
            default:
                tt5 tt5Var = this.b.a;
                xw7.f(tt5Var.o).k(xw7.Z1, tt5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
