// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class wgf {
    public static void a(pyb pybVar, int i, ny2 ny2Var) {
        long j = pybVar.j(i);
        List p = pybVar.p(j);
        if (p.isEmpty()) {
            return;
        }
        if (i == pybVar.q() - 1) {
            w5c.e();
            return;
        }
        long j2 = pybVar.j(i + 1) - pybVar.j(i);
        if (j2 > 0) {
            ny2Var.accept(new r93(j, j2, p));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(pyb pybVar, zyb zybVar, ny2 ny2Var) {
        int d;
        boolean z;
        int i;
        long j = zybVar.a;
        if (j == -9223372036854775807L) {
            d = 0;
        } else {
            d = pybVar.d(j);
            if (d == -1) {
                d = pybVar.q();
            }
            if (d > 0 && pybVar.j(d - 1) == j) {
                d--;
            }
        }
        if (j != -9223372036854775807L && d < pybVar.q()) {
            List p = pybVar.p(j);
            long j2 = pybVar.j(d);
            if (!p.isEmpty()) {
                long j3 = zybVar.a;
                if (j3 < j2) {
                    ny2Var.accept(new r93(j3, j2 - j3, p));
                    z = true;
                    for (i = d; i < pybVar.q(); i++) {
                        a(pybVar, i, ny2Var);
                    }
                    if (zybVar.b) {
                        return;
                    }
                    if (z) {
                        d--;
                    }
                    for (int i2 = 0; i2 < d; i2++) {
                        a(pybVar, i2, ny2Var);
                    }
                    if (z) {
                        ny2Var.accept(new r93(pybVar.j(d), j - pybVar.j(d), pybVar.p(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < pybVar.q()) {
        }
        if (zybVar.b) {
        }
    }
}
