// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class vt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ vt5(wt5 wt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = wt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wt5 wt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = wt5Var.i.u;
                String str = wt5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.g3(new vt5(wt5Var, j, j2, (byte) 1));
                break;
            default:
                wt5 wt5Var2 = this.b;
                xw7.f(wt5Var2.h).k(xw7.Z1, wt5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
