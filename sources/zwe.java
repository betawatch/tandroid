// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class zwe {
    public static void a(fib fibVar, int i, xt2 xt2Var) {
        long i2 = fibVar.i(i);
        List m = fibVar.m(i2);
        if (m.isEmpty()) {
            return;
        }
        if (i == fibVar.q() - 1) {
            llb.c();
            return;
        }
        long i3 = fibVar.i(i + 1) - fibVar.i(i);
        if (i3 > 0) {
            xt2Var.accept(new a53(i2, i3, m));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(fib fibVar, oib oibVar, xt2 xt2Var) {
        int b;
        boolean z;
        int i;
        long j = oibVar.a;
        if (j == -9223372036854775807L) {
            b = 0;
        } else {
            b = fibVar.b(j);
            if (b == -1) {
                b = fibVar.q();
            }
            if (b > 0 && fibVar.i(b - 1) == j) {
                b--;
            }
        }
        if (j != -9223372036854775807L && b < fibVar.q()) {
            List m = fibVar.m(j);
            long i2 = fibVar.i(b);
            if (!m.isEmpty()) {
                long j2 = oibVar.a;
                if (j2 < i2) {
                    xt2Var.accept(new a53(j2, i2 - j2, m));
                    z = true;
                    for (i = b; i < fibVar.q(); i++) {
                        a(fibVar, i, xt2Var);
                    }
                    if (oibVar.b) {
                        return;
                    }
                    if (z) {
                        b--;
                    }
                    for (int i3 = 0; i3 < b; i3++) {
                        a(fibVar, i3, xt2Var);
                    }
                    if (z) {
                        xt2Var.accept(new a53(fibVar.i(b), j - fibVar.i(b), fibVar.m(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < fibVar.q()) {
        }
        if (oibVar.b) {
        }
    }
}
