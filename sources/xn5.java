// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class xn5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ xn5(yn5 yn5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = yn5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yn5 yn5Var = this.b;
                ConcurrentHashMap concurrentHashMap = yn5Var.i.u;
                String str = yn5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                gl.d3(new xn5(yn5Var, j, j2, (byte) 1));
                break;
            default:
                yn5 yn5Var2 = this.b;
                ep7.f(yn5Var2.h).k(ep7.X1, yn5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
