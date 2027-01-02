// default package

import android.os.RemoteException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class zy6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz6 b;

    public /* synthetic */ zy6(gz6 gz6Var, byte b) {
        this.a = b;
        this.b = gz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gz6 gz6Var = this.b;
        switch (b) {
            case 0:
                gz6Var.getClass();
                return;
            case 1:
                synchronized (gz6Var.a) {
                    if (gz6Var.v) {
                        return;
                    }
                    final i9a R0 = gz6Var.t.R0();
                    if (!gz6Var.c.hasMessages(1)) {
                        i9a i9aVar = gz6Var.s.c;
                        si8 si8Var = R0.a;
                        int i = si8Var.b;
                        si8 si8Var2 = i9aVar.a;
                        if (i == si8Var2.b && si8Var.e == si8Var2.e && si8Var.h == si8Var2.h && si8Var.i == si8Var2.i) {
                            qg2 qg2Var = gz6Var.g.b;
                            xp5 s = qg2Var.s();
                            for (int i2 = 0; i2 < s.size(); i2++) {
                                final ey6 ey6Var = (ey6) s.get(i2);
                                qg2Var.P();
                                final boolean B = qg2Var.B(ey6Var, 16);
                                final boolean B2 = qg2Var.B(ey6Var, 17);
                                gz6Var.c(ey6Var, new fz6() { // from class: bz6
                                    @Override // fz6
                                    public final void c(dy6 dy6Var, int i3) {
                                        dy6Var.k(i3, i9a.this, B, B2, ey6Var.c);
                                    }
                                });
                            }
                            try {
                                gz6Var.h.l.k(0, R0, true, true, 0);
                            } catch (RemoteException e) {
                                dog.e("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                    }
                    gz6Var.r();
                    return;
                }
            default:
                gz6Var.r();
                return;
        }
    }
}
