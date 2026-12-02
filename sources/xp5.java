// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
