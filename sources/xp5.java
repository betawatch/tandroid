// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class xp5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ xp5(yp5 yp5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = yp5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yp5 yp5Var = this.b;
                ConcurrentHashMap concurrentHashMap = yp5Var.i.u;
                String str = yp5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                gl.d3(new xp5(yp5Var, j, j2, (byte) 1));
                break;
            default:
                yp5 yp5Var2 = this.b;
                or7.f(yp5Var2.h).k(or7.X1, yp5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
