// default package

import android.os.RemoteException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class x37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d47 b;

    public /* synthetic */ x37(d47 d47Var, byte b) {
        this.a = b;
        this.b = d47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                d47Var.getClass();
                return;
            case 1:
                synchronized (d47Var.a) {
                    if (d47Var.v) {
                        return;
                    }
                    final jia R0 = d47Var.t.R0();
                    if (!d47Var.c.hasMessages(1)) {
                        jia jiaVar = d47Var.s.c;
                        oo8 oo8Var = R0.a;
                        int i = oo8Var.b;
                        oo8 oo8Var2 = jiaVar.a;
                        if (i == oo8Var2.b && oo8Var.e == oo8Var2.e && oo8Var.h == oo8Var2.h && oo8Var.i == oo8Var2.i) {
                            bl2 bl2Var = d47Var.g.b;
                            dv5 t = bl2Var.t();
                            for (int i2 = 0; i2 < t.size(); i2++) {
                                final c37 c37Var = (c37) t.get(i2);
                                bl2Var.K();
                                final boolean C = bl2Var.C(c37Var, 16);
                                final boolean C2 = bl2Var.C(c37Var, 17);
                                d47Var.c(c37Var, new c47() { // from class: y37
                                    @Override // c47
                                    public final void c(b37 b37Var, int i3) {
                                        b37Var.o(i3, jia.this, C, C2, c37Var.c);
                                    }
                                });
                            }
                            try {
                                d47Var.h.l.o(0, R0, true, true, 0);
                            } catch (RemoteException e) {
                                cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                    }
                    d47Var.r();
                    return;
                }
            default:
                d47Var.r();
                return;
        }
    }
}
