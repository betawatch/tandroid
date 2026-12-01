// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class yp5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ yp5(zp5 zp5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = zp5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zp5 zp5Var = this.b;
                ConcurrentHashMap concurrentHashMap = zp5Var.i.u;
                String str = zp5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                gl.d3(new yp5(zp5Var, j, j2, (byte) 1));
                break;
            default:
                zp5 zp5Var2 = this.b;
                nr7.f(zp5Var2.h).k(nr7.X1, zp5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
