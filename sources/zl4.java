// default package

import java.io.IOException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class zl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am4 b;

    public /* synthetic */ zl4(am4 am4Var, byte b) {
        this.a = b;
        this.b = am4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        qb0 A;
        qb0 j;
        int i;
        byte b = this.a;
        am4 am4Var = this.b;
        switch (b) {
            case 0:
                am4Var.c();
                return;
            case 1:
                am4Var.c();
                return;
            default:
                synchronized (am4.l) {
                    sl4 sl4Var = am4Var.a;
                    sl4Var.a();
                    i37 c = i37.c(sl4Var.a);
                    try {
                        A = am4Var.c.A();
                    } finally {
                        if (c != null) {
                            c.O();
                        }
                    }
                }
                try {
                    int i2 = A.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (am4Var.d.a(A)) {
                                j = am4Var.d(A);
                                am4Var.g(j);
                                am4Var.b(A, j);
                                if (j.b == 4) {
                                    am4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    am4Var.k(new cm4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    am4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    am4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = am4Var.j(A);
                    am4Var.g(j);
                    am4Var.b(A, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (cm4 e) {
                    am4Var.k(e);
                    return;
                }
        }
    }
}
