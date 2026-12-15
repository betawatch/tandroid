// default package

import android.os.RemoteException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class z37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g47 b;

    public /* synthetic */ z37(g47 g47Var, byte b) {
        this.a = b;
        this.b = g47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g47 g47Var = this.b;
        switch (b) {
            case 0:
                g47Var.getClass();
                return;
            case 1:
                synchronized (g47Var.a) {
                    if (g47Var.v) {
                        return;
                    }
                    final lja R0 = g47Var.t.R0();
                    if (!g47Var.c.hasMessages(1)) {
                        lja ljaVar = g47Var.s.c;
                        zo8 zo8Var = R0.a;
                        int i = zo8Var.b;
                        zo8 zo8Var2 = ljaVar.a;
                        if (i == zo8Var2.b && zo8Var.e == zo8Var2.e && zo8Var.h == zo8Var2.h && zo8Var.i == zo8Var2.i) {
                            y37 y37Var = g47Var.g.b;
                            bv5 L = y37Var.L();
                            for (int i2 = 0; i2 < L.size(); i2++) {
                                final d37 d37Var = (d37) L.get(i2);
                                y37Var.y0();
                                final boolean Z = y37Var.Z(d37Var, 16);
                                final boolean Z2 = y37Var.Z(d37Var, 17);
                                g47Var.c(d37Var, new f47() { // from class: b47
                                    @Override // f47
                                    public final void d(c37 c37Var, int i3) {
                                        c37Var.i(i3, lja.this, Z, Z2, d37Var.c);
                                    }
                                });
                            }
                            try {
                                g47Var.h.l.i(0, R0, true, true, 0);
                            } catch (RemoteException e) {
                                nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                    }
                    g47Var.r();
                    return;
                }
            default:
                g47Var.r();
                return;
        }
    }
}
