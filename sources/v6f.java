// default package

import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class v6f {
    public static void a(vqb vqbVar, int i, cw2 cw2Var) {
        long e = vqbVar.e(i);
        List f = vqbVar.f(e);
        if (f.isEmpty()) {
            return;
        }
        if (i == vqbVar.g() - 1) {
            cub.a();
            return;
        }
        long e2 = vqbVar.e(i + 1) - vqbVar.e(i);
        if (e2 > 0) {
            cw2Var.accept(new f73(e, e2, f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(vqb vqbVar, erb erbVar, cw2 cw2Var) {
        int a;
        boolean z;
        int i;
        long j = erbVar.a;
        if (j == -9223372036854775807L) {
            a = 0;
        } else {
            a = vqbVar.a(j);
            if (a == -1) {
                a = vqbVar.g();
            }
            if (a > 0 && vqbVar.e(a - 1) == j) {
                a--;
            }
        }
        if (j != -9223372036854775807L && a < vqbVar.g()) {
            List f = vqbVar.f(j);
            long e = vqbVar.e(a);
            if (!f.isEmpty()) {
                long j2 = erbVar.a;
                if (j2 < e) {
                    cw2Var.accept(new f73(j2, e - j2, f));
                    z = true;
                    for (i = a; i < vqbVar.g(); i++) {
                        a(vqbVar, i, cw2Var);
                    }
                    if (erbVar.b) {
                        return;
                    }
                    if (z) {
                        a--;
                    }
                    for (int i2 = 0; i2 < a; i2++) {
                        a(vqbVar, i2, cw2Var);
                    }
                    if (z) {
                        cw2Var.accept(new f73(vqbVar.e(a), j - vqbVar.e(a), vqbVar.f(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < vqbVar.g()) {
        }
        if (erbVar.b) {
        }
    }
}
