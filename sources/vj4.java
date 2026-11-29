// default package

import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class vj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj4 b;

    public /* synthetic */ vj4(wj4 wj4Var, byte b) {
        this.a = b;
        this.b = wj4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ib0 x;
        ib0 j;
        int i;
        byte b = this.a;
        wj4 wj4Var = this.b;
        switch (b) {
            case 0:
                wj4Var.c();
                return;
            case 1:
                wj4Var.c();
                return;
            default:
                synchronized (wj4.l) {
                    oj4 oj4Var = wj4Var.a;
                    oj4Var.a();
                    nz6 e = nz6.e(oj4Var.a);
                    try {
                        x = wj4Var.c.x();
                    } finally {
                        if (e != null) {
                            e.F();
                        }
                    }
                }
                try {
                    int i2 = x.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (wj4Var.d.a(x)) {
                                j = wj4Var.d(x);
                                wj4Var.g(j);
                                wj4Var.b(x, j);
                                if (j.b == 4) {
                                    wj4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    wj4Var.k(new yj4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    wj4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    wj4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = wj4Var.j(x);
                    wj4Var.g(j);
                    wj4Var.b(x, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (yj4 e2) {
                    wj4Var.k(e2);
                    return;
                }
        }
    }
}
