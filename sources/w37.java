// default package

import android.os.RemoteException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class w37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d47 b;

    public /* synthetic */ w37(d47 d47Var, byte b) {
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
                    final ija R0 = d47Var.t.R0();
                    if (!d47Var.c.hasMessages(1)) {
                        ija ijaVar = d47Var.s.c;
                        wo8 wo8Var = R0.a;
                        int i = wo8Var.b;
                        wo8 wo8Var2 = ijaVar.a;
                        if (i == wo8Var2.b && wo8Var.e == wo8Var2.e && wo8Var.h == wo8Var2.h && wo8Var.i == wo8Var2.i) {
                            v37 v37Var = d47Var.g.b;
                            yu5 L = v37Var.L();
                            for (int i2 = 0; i2 < L.size(); i2++) {
                                final a37 a37Var = (a37) L.get(i2);
                                v37Var.y0();
                                final boolean Z = v37Var.Z(a37Var, 16);
                                final boolean Z2 = v37Var.Z(a37Var, 17);
                                d47Var.c(a37Var, new c47() { // from class: y37
                                    @Override // c47
                                    public final void d(z27 z27Var, int i3) {
                                        z27Var.i(i3, ija.this, Z, Z2, a37Var.c);
                                    }
                                });
                            }
                            try {
                                d47Var.h.l.i(0, R0, true, true, 0);
                            } catch (RemoteException e) {
                                jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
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
