// default package

import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class vl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl4 b;

    public /* synthetic */ vl4(wl4 wl4Var, byte b) {
        this.a = b;
        this.b = wl4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        lb0 A;
        lb0 j;
        int i;
        byte b = this.a;
        wl4 wl4Var = this.b;
        switch (b) {
            case 0:
                wl4Var.c();
                return;
            case 1:
                wl4Var.c();
                return;
            default:
                synchronized (wl4.l) {
                    ol4 ol4Var = wl4Var.a;
                    ol4Var.a();
                    e27 d = e27.d(ol4Var.a);
                    try {
                        A = wl4Var.c.A();
                    } finally {
                        if (d != null) {
                            d.O();
                        }
                    }
                }
                try {
                    int i2 = A.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (wl4Var.d.a(A)) {
                                j = wl4Var.d(A);
                                wl4Var.g(j);
                                wl4Var.b(A, j);
                                if (j.b == 4) {
                                    wl4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    wl4Var.k(new yl4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    wl4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    wl4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = wl4Var.j(A);
                    wl4Var.g(j);
                    wl4Var.b(A, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (yl4 e) {
                    wl4Var.k(e);
                    return;
                }
        }
    }
}
