// default package

import android.os.RemoteException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e47 b;

    public /* synthetic */ x37(e47 e47Var, byte b) {
        this.a = b;
        this.b = e47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e47 e47Var = this.b;
        switch (b) {
            case 0:
                e47Var.getClass();
                return;
            case 1:
                synchronized (e47Var.a) {
                    if (e47Var.v) {
                        return;
                    }
                    final jja R0 = e47Var.t.R0();
                    if (!e47Var.c.hasMessages(1)) {
                        jja jjaVar = e47Var.s.c;
                        xo8 xo8Var = R0.a;
                        int i = xo8Var.b;
                        xo8 xo8Var2 = jjaVar.a;
                        if (i == xo8Var2.b && xo8Var.e == xo8Var2.e && xo8Var.h == xo8Var2.h && xo8Var.i == xo8Var2.i) {
                            w37 w37Var = e47Var.g.b;
                            zu5 L = w37Var.L();
                            for (int i2 = 0; i2 < L.size(); i2++) {
                                final b37 b37Var = (b37) L.get(i2);
                                w37Var.y0();
                                final boolean Z = w37Var.Z(b37Var, 16);
                                final boolean Z2 = w37Var.Z(b37Var, 17);
                                e47Var.c(b37Var, new d47() { // from class: z37
                                    @Override // d47
                                    public final void d(a37 a37Var, int i3) {
                                        a37Var.i(i3, jja.this, Z, Z2, b37Var.c);
                                    }
                                });
                            }
                            try {
                                e47Var.h.l.i(0, R0, true, true, 0);
                            } catch (RemoteException e) {
                                lqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                    }
                    e47Var.r();
                    return;
                }
            default:
                e47Var.r();
                return;
        }
    }
}
