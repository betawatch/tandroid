// default package

import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class yk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk4 b;

    public /* synthetic */ yk4(zk4 zk4Var, byte b) {
        this.a = b;
        this.b = zk4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        fc0 a0;
        fc0 j;
        int i;
        byte b = this.a;
        zk4 zk4Var = this.b;
        switch (b) {
            case 0:
                zk4Var.c();
                return;
            case 1:
                zk4Var.c();
                return;
            default:
                synchronized (zk4.l) {
                    rk4 rk4Var = zk4Var.a;
                    rk4Var.a();
                    e17 b2 = e17.b(rk4Var.a);
                    try {
                        a0 = zk4Var.c.a0();
                    } finally {
                        if (b2 != null) {
                            b2.A();
                        }
                    }
                }
                try {
                    int i2 = a0.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (zk4Var.d.a(a0)) {
                                j = zk4Var.d(a0);
                                zk4Var.g(j);
                                zk4Var.b(a0, j);
                                if (j.b == 4) {
                                    zk4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    zk4Var.k(new bl4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    zk4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    zk4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = zk4Var.j(a0);
                    zk4Var.g(j);
                    zk4Var.b(a0, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (bl4 e) {
                    zk4Var.k(e);
                    return;
                }
        }
    }
}
